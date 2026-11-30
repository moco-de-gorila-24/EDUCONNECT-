/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Paneles;

import DAO.ActividadDAO;
import DAO.CursoDAO;
import DAO.EntregaDAO;
import DAO.InscripcionDAO;
import Entidades.Actividad;
import Entidades.Curso;
import Entidades.Entrega;
import Interfaces.IRefrescable;
import Presentacion.DatosSistema;
import Presentacion.Dialogos.DialogEntrega;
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
 * Panel de actividades para el rol Estudiante.
 * Muestra las actividades de los cursos inscritos y permite entregarlas.
 *
 * @author Jorge
 */
public class PanelActividades extends JPanel implements IRefrescable {

    private static final Font TITULO = new Font("Verdana", Font.BOLD, 20);
    private static final Font SUBTITULO = new Font("Tahoma", Font.PLAIN, 13);
    private static final Font BOTON = new Font("Tahoma", Font.BOLD, 12);
    private static final Color AZUL = new Color(31, 78, 121);
    private static final Color FONDO = new Color(245, 247, 250);

    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Curso", "Actividad", "Fecha límite", "Puntaje máx.", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modelo);
    private final List<Actividad> lista = new ArrayList<>();

    public PanelActividades() {
        setLayout(new BorderLayout(0, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel("Actividades");
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(new Color(35, 45, 60));
        JLabel lblSub = new JLabel("Consulta y entrega las actividades de tus cursos.");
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
        JButton btnEntregar = new JButton("Entregar actividad seleccionada");
        btnEntregar.setFont(BOTON);
        btnEntregar.setBackground(AZUL);
        btnEntregar.setForeground(Color.WHITE);
        btnEntregar.setFocusPainted(false);
        btnEntregar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btnEntregar.addActionListener(e -> entregar());
        acciones.add(btnEntregar);
        add(acciones, BorderLayout.SOUTH);

        refrescar();
    }

    @Override
    public boolean refrescar() {
        modelo.setRowCount(0);
        lista.clear();

        if (DatosSistema.usuarioActual == null) {
            return false;
        }

        String correo = DatosSistema.usuarioActual.correo;

        try {
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            CursoDAO cursoDAO = new CursoDAO();
            ActividadDAO actividadDAO = new ActividadDAO();
            EntregaDAO entregaDAO = new EntregaDAO();
            var inscripciones = inscripcionDAO.consultarPorEstudiante(correo);

            for (var inscripcion : inscripciones) {
                Optional<Curso> resultadoCurso = cursoDAO.buscarPorId(inscripcion.getCursoId());

                if (resultadoCurso.isEmpty()) {
                    continue;
                }

                Curso curso = resultadoCurso.get();
                List<Actividad> actividades = actividadDAO.consultarPorCurso(curso.getId());

                for (Actividad actividad : actividades) {
                    lista.add(actividad);
                    Optional<Entrega> entrega = entregaDAO.buscarPorActividadYEstudiante(actividad.getId(), correo);

                    modelo.addRow(new Object[]{
                        curso.getNombre(),
                        actividad.getTitulo(),
                        actividad.getFechaLimite(),
                        String.format("%.1f", actividad.getPuntuacionMaxima()),
                        entrega.isPresent() ? "Entregada" : "Pendiente"
                    });
                }
            }

            return true;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible consultar las actividades: " + e.getMessage(), "Error de MongoDB", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private boolean entregar() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona una actividad.",
                    "Sin selección",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return false;
        }

        if (DatosSistema.usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "Debes iniciar sesión.");
            return false;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);
        Actividad actividad = lista.get(filaModelo);

        try {
            EntregaDAO dao = new EntregaDAO();
            Optional<Entrega> existente = dao.buscarPorActividadYEstudiante(actividad.getId(), DatosSistema.usuarioActual.correo);

            if (existente.isPresent()) {
                JOptionPane.showMessageDialog(this, "Ya registraste una entrega para esta actividad.", "Entrega existente", JOptionPane.INFORMATION_MESSAGE);
                refrescar();
                return false;
            }

            DialogEntrega dlg = new DialogEntrega(SwingUtilities.getWindowAncestor(this), actividad);
            dlg.setVisible(true);

            if (dlg.isExitoso()) {
                refrescar();
                return true;
            }

            return false;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible verificar la entrega: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}