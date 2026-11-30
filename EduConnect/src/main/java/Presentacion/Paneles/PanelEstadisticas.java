/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Paneles;

import DAO.ActividadDAO;
import DAO.CalificacionDAO;
import DAO.CursoDAO;
import DAO.EntregaDAO;
import DAO.InscripcionDAO;
import Entidades.Actividad;
import Entidades.Calificacion;
import Entidades.Curso;
import Entidades.Entrega;
import Interfaces.IRefrescable;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Presentacion.DatosSistema;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;

/**
 * Panel de estadísticas generales por curso para el rol Profesor.
 *
 * @author Jorge
 */
public class PanelEstadisticas extends JPanel implements IRefrescable {

    private static final Font TITULO = new Font("Verdana", Font.BOLD, 20);
    private static final Font SUBTITULO = new Font("Tahoma", Font.PLAIN, 13);
    private static final Color FONDO = new Color(245, 247, 250);

    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Curso", "Periodo", "Inscritos", "Actividades", "Entregas", "Promedio"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) { 
            return false; 
        }
    };
    
    private final JTable tabla = new JTable(modelo);

    public PanelEstadisticas() {
        setLayout(new BorderLayout(0, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel("Estadísticas");
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(new Color(35, 45, 60));

        JLabel lblSub = new JLabel("Resumen general de tus cursos.");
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

        refrescar();
    }

    @Override
    public boolean refrescar() {
        modelo.setRowCount(0);

        if (DatosSistema.usuarioActual == null) {
            return false;
        }

        String correo = DatosSistema.usuarioActual.correo;

        try {
            CursoDAO cursoDAO = new CursoDAO();
            ActividadDAO actividadDAO = new ActividadDAO();
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            EntregaDAO entregaDAO = new EntregaDAO();
            CalificacionDAO calificacionDAO = new CalificacionDAO();
            List<Curso> cursos = cursoDAO.consultarPorProfesor(correo);

            for (Curso curso : cursos) {
                int inscritos = inscripcionDAO.consultarPorCurso(curso.getId()).size();
                List<Actividad> actividades = actividadDAO.consultarPorCurso(curso.getId());
                int numActividades = actividades.size();
                int numEntregas = 0;
                double sumaCalificaciones = 0;
                int cantidadCalificaciones = 0;

                for (Actividad actividad : actividades) {
                    List<Entrega> entregas = entregaDAO.consultarPorActividad(actividad.getId());
                    numEntregas += entregas.size();

                    for (Entrega entrega : entregas) {
                        Optional<Calificacion> resultado = calificacionDAO.buscarPorEntrega(entrega.getId());

                        if (resultado.isPresent()) {
                            sumaCalificaciones += resultado.get().getCalificacion();
                            cantidadCalificaciones++;
                        }
                    }
                }

                String promedio = cantidadCalificaciones == 0 ? "—" : String.format("%.2f", sumaCalificaciones / cantidadCalificaciones);

                modelo.addRow(new Object[]{
                    curso.getNombre(),
                    curso.getPeriodoEscolar(),
                    inscritos,
                    numActividades,
                    numEntregas,
                    promedio
                });
            }

            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible cargar las estadísticas: " + e.getMessage(), "Error de MongoDB", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
