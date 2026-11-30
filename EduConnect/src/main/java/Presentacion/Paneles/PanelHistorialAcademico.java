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
import Presentacion.DatosSistema;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import java.util.Optional;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Panel de historial académico para el rol Estudiante.
 * Muestra cursos, actividades, entregas y calificaciones en una sola vista.
 *
 * @author Jorge
 */
public class PanelHistorialAcademico extends JPanel implements IRefrescable {

    private static final Font TITULO = new Font("Verdana", Font.BOLD, 20);
    private static final Font SUBTITULO = new Font("Tahoma", Font.PLAIN, 13);
    private static final Color FONDO = new Color(245, 247, 250);

    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Curso", "Actividad", "Fecha límite", "Entrega", "Calificación", "Observaciones"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modelo);

    public PanelHistorialAcademico() {
        setLayout(new BorderLayout(0, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel("Historial académico");
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(new Color(35, 45, 60));

        JLabel lblSub = new JLabel("Consulta el detalle de tus cursos, entregas y calificaciones.");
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
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            CursoDAO cursoDAO = new CursoDAO();
            ActividadDAO actividadDAO = new ActividadDAO();
            EntregaDAO entregaDAO = new EntregaDAO();
            CalificacionDAO calificacionDAO = new CalificacionDAO();
            var inscripciones = inscripcionDAO.consultarPorEstudiante(correo);

            for (var inscripcion : inscripciones) {
                Optional<Curso> resultadoCurso = cursoDAO.buscarPorId(inscripcion.getCursoId());

                if (resultadoCurso.isEmpty()) {
                    continue;
                }

                Curso curso = resultadoCurso.get();
                List<Actividad> actividades = actividadDAO.consultarPorCurso(curso.getId());

                for (Actividad actividad : actividades) {
                    Optional<Entrega> resultadoEntrega = entregaDAO.buscarPorActividadYEstudiante(actividad.getId(), correo);
                    String fechaEntrega = "Sin entrega";
                    String valorCalificacion = "—";
                    String observaciones = "";

                    if (resultadoEntrega.isPresent()) {
                        Entrega entrega = resultadoEntrega.get();
                        fechaEntrega = String.valueOf(entrega.getFechaHoraEntrega());
                        Optional<Calificacion> resultadoCalificacion = calificacionDAO.buscarPorEntrega(entrega.getId());

                        if (resultadoCalificacion.isPresent()) {
                            Calificacion calificacion = resultadoCalificacion.get();
                            valorCalificacion = String.format("%.1f / %.1f", calificacion.getCalificacion(), actividad.getPuntuacionMaxima());
                            observaciones = calificacion.getObservaciones() == null ? "" : calificacion.getObservaciones();
                        }
                    }

                    modelo.addRow(new Object[]{
                        curso.getNombre(),
                        actividad.getTitulo(),
                        actividad.getFechaLimite(),
                        fechaEntrega,
                        valorCalificacion,
                        observaciones
                    });
                }
            }

            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible consultar el historial académico: " + e.getMessage(), "Error de MongoDB", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
