/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Paneles;

import DAO.CursoDAO;
import DAO.InscripcionDAO;
import Entidades.Curso;
import Interfaces.IRefrescable;
import Presentacion.DatosSistema;
import Presentacion.Dialogos.DialogBajaAlumno;
import Presentacion.Dialogos.DialogCurso;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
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
 * Panel para que el profesor administre sus cursos.
 *
 * @author Jorge
 */
public class PanelGestionCursos extends JPanel implements IRefrescable {

    private static final Font TITULO = new Font("Verdana", Font.BOLD, 20);
    private static final Font SUBTITULO = new Font("Tahoma", Font.PLAIN, 13);
    private static final Font BOTON = new Font("Tahoma", Font.BOLD, 12);
    private static final Color AZUL = new Color(31, 78, 121);
    private static final Color ROJO = new Color(160, 60, 60);
    private static final Color FONDO = new Color(245, 247, 250);

    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Nombre", "Área", "Periodo", "Inscritos"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabla = new JTable(modelo);
    private List<DatosSistema.Curso> lista;

    public PanelGestionCursos() {
        setLayout(new BorderLayout(0, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel("Gestionar cursos");
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(new Color(35, 45, 60));

        JLabel lblSub = new JLabel("Crea, edita o elimina los cursos que impartes.");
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
        add(barraAcciones(), BorderLayout.SOUTH);
        refrescar();
    }

    private JPanel barraAcciones() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        p.setBackground(FONDO);

        JButton btnNuevo = crearBoton("Nuevo curso", AZUL);
        JButton btnEditar = crearBoton("Editar", AZUL);
        JButton btnEliminar = crearBoton("Eliminar", ROJO);
        JButton btnDarBaja = crearBoton("Dar de baja alumno", ROJO);
        
        btnNuevo.addActionListener(e -> abrirDialogo(null));
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());
        btnDarBaja.addActionListener(e -> darDeBajaAlumno());

        p.add(btnNuevo);
        p.add(btnEditar);
        p.add(btnEliminar);
        p.add(btnDarBaja);
        return p;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setFont(BOTON);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return b;
    }

    @Override
    public boolean refrescar() {
        modelo.setRowCount(0);
        lista = new ArrayList<>();

        if (DatosSistema.usuarioActual == null) {
            return false;
        }

        try {
            CursoDAO dao = new CursoDAO();
            List<Curso> cursosBD = dao.consultarPorProfesor(DatosSistema.usuarioActual.correo);
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            
            for (Curso cursoBD : cursosBD) {
                DatosSistema.Curso curso = new DatosSistema.Curso(cursoBD.getNombre(), cursoBD.getDescripcion(), cursoBD.getAreaAcademica(), cursoBD.getPeriodoEscolar(), cursoBD.getProfesorId());
                curso.id = cursoBD.getId();
                lista.add(curso);

                modelo.addRow(new Object[]{
                    curso.nombre,
                    curso.area,
                    curso.periodo,
                    inscripcionDAO.consultarPorCurso(curso.id).size()
                });
            }
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible consultar los cursos: " + e.getMessage(), "Error de MongoDB", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private void abrirDialogo(DatosSistema.Curso curso) {
        DialogCurso dlg = new DialogCurso(SwingUtilities.getWindowAncestor(this), curso);
        dlg.setVisible(true);
        if (dlg.isExitoso()) refrescar();
    }

    private void editar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un curso.", "Sin selección",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        abrirDialogo(lista.get(fila));
    }

    private boolean eliminar() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un curso.", "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return false;
        }

        DatosSistema.Curso curso = lista.get(tabla.convertRowIndexToModel(fila));
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar el curso \"" + curso.nombre + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return false;
        }

        try {
            CursoDAO dao = new CursoDAO();

            if (!dao.eliminar(curso.id)) {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el curso.");
                return false;
            }

            refrescar();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar el curso: " + e.getMessage());
            return false;
        }
    }
    private void darDeBajaAlumno() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona primero el curso del que darás de baja al alumno.",
                    "Sin curso seleccionado",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (DatosSistema.usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "No hay un profesor con sesión iniciada.");
            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);
        DatosSistema.Curso cursoSeleccionado = lista.get(filaModelo);

        try {
            Curso curso = new CursoDAO()
                    .buscarPorId(cursoSeleccionado.id)
                    .orElse(null);

            if (curso == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "No se encontró el curso seleccionado.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            DialogBajaAlumno dialogo = new DialogBajaAlumno(
                    SwingUtilities.getWindowAncestor(this),
                    curso,
                    DatosSistema.usuarioActual.correo
            );

            dialogo.setVisible(true);

            if (dialogo.isCambioRealizado()) {
                refrescar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible consultar el curso: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
