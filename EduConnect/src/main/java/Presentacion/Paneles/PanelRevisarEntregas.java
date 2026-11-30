/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Paneles;

import DAO.ActividadDAO;
import DAO.CalificacionDAO;
import DAO.CursoDAO;
import DAO.EntregaDAO;
import DAO.UsuarioDAO;
import Entidades.Actividad;
import Entidades.Calificacion;
import Entidades.Curso;
import Entidades.Entrega;
import Entidades.Usuario;
import Interfaces.IRefrescable;
import Presentacion.DatosSistema;
import Presentacion.Dialogos.DialogCalificacion;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Panel para que el profesor consulte y califique las entregas de sus estudiantes.
 *
 * @author Jorge
 */
public class PanelRevisarEntregas extends JPanel implements IRefrescable {

    private static final Font TITULO = new Font("Verdana", Font.BOLD, 20);
    private static final Font SUBTITULO = new Font("Tahoma", Font.PLAIN, 13);
    private static final Font BOTON = new Font("Tahoma", Font.BOLD, 12);
    private static final Color AZUL = new Color(31, 78, 121);
    private static final Color FONDO = new Color(245, 247, 250);

    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Curso", "Actividad", "Estudiante", "Tipo", "Fecha y hora", "Calificación"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modelo);
    private final List<Entrega> lista = new ArrayList<>();
    private final List<Actividad> actividades = new ArrayList<>();

    public PanelRevisarEntregas() {
        setLayout(new BorderLayout(0, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel("Revisar entregas");
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(new Color(35, 45, 60));

        JLabel lblSub = new JLabel("Consulta las entregas de tus estudiantes y asígnales una calificación.");
        lblSub.setFont(SUBTITULO);
        lblSub.setForeground(Color.GRAY);

        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBackground(FONDO);
        encabezado.add(lblTitulo);
        encabezado.add(Box.createVerticalStrut(6));
        encabezado.add(lblSub);

        add(encabezado, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(FONDO);

        JButton btnCalificar = new JButton("Calificar entrega seleccionada");
        btnCalificar.setFont(BOTON);
        btnCalificar.setBackground(AZUL);
        btnCalificar.setForeground(Color.WHITE);
        btnCalificar.setFocusPainted(false);
        btnCalificar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btnCalificar.addActionListener(e -> calificar());

        acciones.add(btnCalificar);
        add(acciones, BorderLayout.SOUTH);

        refrescar();
    }

    @Override
    public boolean refrescar() {
        modelo.setRowCount(0);
        lista.clear();
        actividades.clear();

        if (DatosSistema.usuarioActual == null) {
            return false;
        }

        String correoProfesor = DatosSistema.usuarioActual.correo;

        try {
            CursoDAO cursoDAO = new CursoDAO();
            ActividadDAO actividadDAO = new ActividadDAO();
            EntregaDAO entregaDAO = new EntregaDAO();
            CalificacionDAO calificacionDAO = new CalificacionDAO();
            List<Curso> cursos = cursoDAO.consultarPorProfesor(correoProfesor);

            for (Curso curso : cursos) {
                List<Actividad> actividadesCurso = actividadDAO.consultarPorCurso(curso.getId());

                for (Actividad actividad : actividadesCurso) {
                    List<Entrega> entregas = entregaDAO.consultarPorActividad(actividad.getId());

                    for (Entrega entrega : entregas) {
                        Optional<Calificacion> resultadoCalificacion = calificacionDAO.buscarPorEntrega(entrega.getId());
                        String valor = resultadoCalificacion.isPresent() ? String.format("%.1f", resultadoCalificacion.get().getCalificacion()) : "Sin calificar";
                        lista.add(entrega);
                        actividades.add(actividad);

                        modelo.addRow(new Object[]{
                            curso.getNombre(),
                            actividad.getTitulo(),
                            nombreEstudiante(entrega.getCorreoEstudiante()),
                            entrega.getTipo(),
                            entrega.getFechaHoraEntrega(),
                            valor
                        });
                    }
                }
            }

            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible consultar las entregas: " + e.getMessage(), "Error de MongoDB", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private String nombreEstudiante(String correo) {
        try {
            Optional<Usuario> resultado = new UsuarioDAO().buscarPorCorreo(correo);
            return resultado.isPresent() ? resultado.get().getNombre() : correo;
        } catch (Exception e) {
            return correo;
        }
    }

    private boolean calificar() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una entrega.", "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return false;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);
        Entrega entrega = lista.get(filaModelo);
        Actividad actividad = actividades.get(filaModelo);
        DialogCalificacion dlg = new DialogCalificacion(SwingUtilities.getWindowAncestor(this), entrega, actividad);
        dlg.setVisible(true);

        if (dlg.isExitoso()) {
            refrescar();
            return true;
        }

        return false;
    }
}