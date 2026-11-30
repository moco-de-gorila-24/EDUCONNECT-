/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Dialogos;

import DAO.InscripcionDAO;
import DAO.UsuarioDAO;
import Entidades.Curso;
import Entidades.TipoUsuario;
import Entidades.Usuario;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * 
 * @author Andres
 */
public class DialogBajaAlumno extends JDialog {

    private final Curso curso;
    private final String profesorCorreo;
    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final List<String> correosAlumnos = new ArrayList<>();
    private boolean cambioRealizado = false;

    public DialogBajaAlumno(
            Window propietario,
            Curso curso,
            String profesorCorreo) {

        super(propietario, "Alumnos inscritos en " + curso.getNombre(),
                ModalityType.APPLICATION_MODAL);

        this.curso = curso;
        this.profesorCorreo = profesorCorreo;

        modelo = new DefaultTableModel(
                new String[]{"Nombre del alumno", "Correo electrónico"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);

        inicializar();
        cargarAlumnos();

        setSize(650, 400);
        setLocationRelativeTo(propietario);
        setMinimumSize(getSize());
    }

    private void inicializar() {
        setLayout(new BorderLayout(10, 10));

        add(new JLabel("Selecciona al alumno que deseas dar de baja:"), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnDarBaja = new JButton("Dar de baja");
        JButton btnCerrar = new JButton("Cerrar");

        btnDarBaja.addActionListener(e -> darDeBajaSeleccionado());
        btnCerrar.addActionListener(e -> dispose());

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        acciones.add(btnCerrar);
        acciones.add(btnDarBaja);

        add(acciones, BorderLayout.SOUTH);
    }

    private void cargarAlumnos() {
        modelo.setRowCount(0);
        correosAlumnos.clear();

        try {
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            for (var inscripcion : inscripcionDAO.consultarPorCurso(curso.getId())) {
                Optional<Usuario> resultado =
                        usuarioDAO.buscarPorCorreo(inscripcion.getEstudianteId());

                if (resultado.isPresent()
                        && resultado.get().getTipoUsuario() == TipoUsuario.ESTUDIANTE) {
                    Usuario alumno = resultado.get();
                    correosAlumnos.add(alumno.getCorreo());
                    modelo.addRow(new Object[]{
                        alumno.getNombre(),
                        alumno.getCorreo()
                    });
                }
            }

            if (modelo.getRowCount() == 0) {
                modelo.addRow(new Object[]{"No hay alumnos inscritos", ""});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible cargar los alumnos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void darDeBajaSeleccionado() {
        int fila = tabla.getSelectedRow();

        if (fila < 0 || fila >= correosAlumnos.size()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un alumno inscrito.",
                    "Sin selección",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);
        String correoAlumno = correosAlumnos.get(filaModelo);

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Dar de baja a " + correoAlumno
                        + " del curso \"" + curso.getNombre() + "\"?",
                "Confirmar baja",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean dadoDeBaja = new InscripcionDAO().darDeBajaAlumno(
                    correoAlumno,
                    curso.getId(),
                    profesorCorreo
            );

            if (!dadoDeBaja) {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo dar de baja al alumno. Verifica que siga inscrito "
                                + "y que el curso pertenezca a tu cuenta.",
                        "Baja no realizada",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            cambioRealizado = true;
            JOptionPane.showMessageDialog(
                    this,
                    "El alumno fue dado de baja del curso."
            );
            cargarAlumnos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al dar de baja al alumno: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public boolean isCambioRealizado() {
        return cambioRealizado;
    }
}
