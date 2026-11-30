/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Dialogos;

import DAO.EntregaDAO;
import Entidades.Entrega;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import Presentacion.DatosSistema;
import java.awt.Window;
import java.io.File;
import java.nio.file.Files;
import java.util.Date;
import java.util.UUID;

/**
 * Diálogo para que el estudiante realice la entrega de una actividad
 * mediante un archivo o una URL.
 *
 * @author Jorge
 */
public class DialogEntrega extends JDialog {

    private static final Font ETIQUETA = new Font("Tahoma", Font.BOLD, 12);
    private static final Font CAMPO = new Font("Tahoma", Font.PLAIN, 13);

    private final Entidades.Actividad actividad;
    private final JRadioButton rbArchivo = new JRadioButton("Archivo");
    private final JRadioButton rbUrl = new JRadioButton("URL");
    private final JTextField txtContenido = new JTextField();
    private final JButton btnExaminar = new JButton("Examinar");
    private boolean exitoso = false;
    private File archivoSeleccionado = null;

    public DialogEntrega(Window propietario, Entidades.Actividad actividad) {
        super(propietario, ModalityType.APPLICATION_MODAL);
        this.actividad = actividad;

        setTitle("Entregar actividad");
        setSize(500, 420);
        setLocationRelativeTo(propietario);
        setResizable(false);

        inicializar();
    }

    private void inicializar() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel lblTitulo = new JLabel("Actividad");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 14));
        lblTitulo.setForeground(new Color(31, 78, 121));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblNombre = new JLabel(	actividad.getTitulo());
        lblNombre.setFont(ETIQUETA);
        lblNombre.setForeground(new Color(35, 45, 60));
        lblNombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDetalle = new JLabel("Fecha límite: " + actividad.getFechaLimite()
                + "    |    Puntaje máximo: " + actividad.getPuntuacionMaxima());
        lblDetalle.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblDetalle.setForeground(Color.GRAY);
        lblDetalle.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(4));
        panel.add(lblNombre);
        panel.add(Box.createVerticalStrut(4));
        panel.add(lblDetalle);
        panel.add(Box.createVerticalStrut(20));

        JLabel lblTipo = new JLabel("Tipo de entrega");
        lblTipo.setFont(ETIQUETA);
        lblTipo.setForeground(new Color(60, 70, 85));
        lblTipo.setAlignmentX(Component.LEFT_ALIGNMENT);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbArchivo);
        grupo.add(rbUrl);
        rbArchivo.setSelected(true);
        rbArchivo.setBackground(Color.WHITE);
        rbUrl.setBackground(Color.WHITE);
        rbArchivo.setFont(new Font("Tahoma", Font.PLAIN, 12));
        rbUrl.setFont(new Font("Tahoma", Font.PLAIN, 12));

        JPanel tipos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        tipos.setBackground(Color.WHITE);
        tipos.setAlignmentX(Component.LEFT_ALIGNMENT);
        tipos.add(rbArchivo);
        tipos.add(rbUrl);

        panel.add(lblTipo);
        panel.add(Box.createVerticalStrut(4));
        panel.add(tipos);
        panel.add(Box.createVerticalStrut(12));

        JLabel lblContenido = new JLabel("Archivo o URL");
        lblContenido.setFont(ETIQUETA);
        lblContenido.setForeground(new Color(60, 70, 85));
        lblContenido.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtContenido.setFont(CAMPO);
        txtContenido.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        txtContenido.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)),
                new EmptyBorder(6, 10, 6, 10)));

        btnExaminar.setFont(new Font("Tahoma", Font.PLAIN, 12));
        btnExaminar.addActionListener(e -> elegirArchivo());
        
        rbArchivo.addActionListener(e -> cambiarModoEntrega());
        rbUrl.addActionListener(e -> cambiarModoEntrega());

        cambiarModoEntrega();

        JPanel filaContenido = new JPanel(new BorderLayout(8, 0));
        filaContenido.setBackground(Color.WHITE);
        filaContenido.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaContenido.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filaContenido.add(txtContenido, BorderLayout.CENTER);
        filaContenido.add(btnExaminar, BorderLayout.EAST);

        panel.add(lblContenido);
        panel.add(Box.createVerticalStrut(4));
        panel.add(filaContenido);
        panel.add(Box.createVerticalStrut(20));

        JButton btnEnviar = new JButton("Enviar entrega");
        JButton btnCancelar = new JButton("Cancelar");
        estilizar(btnEnviar, new Color(31, 78, 121));
        estilizar(btnCancelar, new Color(120, 130, 145));
        btnEnviar.addActionListener(e -> enviar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(Color.WHITE);
        acciones.add(btnCancelar);
        acciones.add(btnEnviar);
        panel.add(acciones);

        setContentPane(panel);
    }

    private void estilizar(JButton b, Color color) {
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Tahoma", Font.BOLD, 12));
        b.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
    }

    private boolean elegirArchivo() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivo de entrega");
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int opcion = chooser.showOpenDialog(this);

        if (opcion == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();

            if (!archivo.exists() || !archivo.isFile() || !archivo.canRead()) {
                JOptionPane.showMessageDialog(this, "El archivo seleccionado no es válido o no se puede leer.", "Archivo inválido", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            archivoSeleccionado = archivo;
            txtContenido.setText(archivo.getName());
            rbArchivo.setSelected(true);
            cambiarModoEntrega();
            return true;
        }

        return false;
    }

    private boolean enviar() {
        if (DatosSistema.usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "Debes iniciar sesión para realizar una entrega.");
            return false;
        }

        String tipo;
        String contenido = null;
        String nombreArchivo = null;
        byte[] archivoBytes = null;

        if (rbArchivo.isSelected()) {
            tipo = "Archivo";

            if (archivoSeleccionado == null || !archivoSeleccionado.exists() || !archivoSeleccionado.isFile() || !archivoSeleccionado.canRead()) {
                JOptionPane.showMessageDialog(this, "Debes seleccionar un archivo válido mediante Examinar.", "Archivo requerido", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            // Archivo limitado a 15 MB
            long limiteBytes = 15L * 1024 * 1024;

            if (archivoSeleccionado.length() > limiteBytes) {
                JOptionPane.showMessageDialog(this, "El archivo supera el límite permitido de 15 MB.", "Archivo demasiado grande", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            try {
                archivoBytes = Files.readAllBytes(archivoSeleccionado.toPath());
                nombreArchivo = archivoSeleccionado.getName();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "No fue posible leer el archivo: " + e.getMessage(), "Error al leer archivo", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } else {
            tipo = "URL";
            contenido = txtContenido.getText().trim();

            if (contenido.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribe la URL de tu entrega.", "URL requerida", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            try {
                java.net.URI uri = new java.net.URI(contenido);

                if (!("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme())) || uri.getHost() == null) {
                    JOptionPane.showMessageDialog(this, "Ingresa una URL válida que comience con http:// o https://.");
                    return false;
                }

            } catch (java.net.URISyntaxException e) {
                JOptionPane.showMessageDialog(this, "La URL ingresada no tiene un formato válido.");
                return false;
            }
        }

        String correo = DatosSistema.usuarioActual.correo;
        Entrega entrega = new Entrega(UUID.randomUUID().toString(), actividad.getId(), correo, tipo, contenido, nombreArchivo, archivoBytes, new Date(), true);

        try {
            EntregaDAO dao = new EntregaDAO();

            if (!dao.registrar(entrega)) {
                JOptionPane.showMessageDialog(this, "Ya existe una entrega para esta actividad.", "Entrega duplicada", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            JOptionPane.showMessageDialog(this, "La entrega se guardó correctamente en MongoDB.", "Entrega registrada", JOptionPane.INFORMATION_MESSAGE);
            
            exitoso = true;
            dispose();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible guardar la entrega: " + e.getMessage(), "Error de persistencia", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean isExitoso() { 
        return exitoso; 
    }
    
    private boolean cambiarModoEntrega() {
        if (rbArchivo.isSelected()) {
            txtContenido.setEditable(false);
            txtContenido.setToolTipText("Selecciona un archivo mediante el botón Examinar.");
            btnExaminar.setEnabled(true);
            return true;
        } else {
            txtContenido.setEditable(true);
            txtContenido.setToolTipText("Escribe la URL de tu entrega.");
            btnExaminar.setEnabled(false);
            archivoSeleccionado = null;
            txtContenido.setText("");
            return true;
        }
    }
}
