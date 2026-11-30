/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion.Dialogos;

import DAO.CalificacionDAO;
import DAO.UsuarioDAO;
import Entidades.Actividad;
import Entidades.Calificacion;
import Entidades.Usuario;
import Presentacion.DatosSistema;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.nio.file.Files;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Diálogo para que el profesor califique una entrega.
 *
 * @author Jorge
 */
public class DialogCalificacion extends JDialog {

    private static final Font ETIQUETA = new Font("Tahoma", Font.BOLD, 12);
    private static final Font CAMPO = new Font("Tahoma", Font.PLAIN, 13);

    private final Entidades.Entrega entrega;
    private final Actividad actividad;
    private final JTextField txtCalificacion = new JTextField();
    private final JTextArea txtObservaciones = new JTextArea(4, 20);
    private boolean exitoso = false;

    public DialogCalificacion(Window propietario, Entidades.Entrega entrega, Actividad actividad) {
        super(propietario, ModalityType.APPLICATION_MODAL);
        this.entrega = entrega;
        this.actividad = actividad;

        setTitle("Calificar entrega");
        setSize(500, 500);
        setLocationRelativeTo(propietario);
        setResizable(false);

        inicializar();
        precargar();
    }
    
    private void inicializar() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        panel.add(info("Actividad", actividad.getTitulo()));
        panel.add(info("Estudiante", nombreEstudiante()));
        panel.add(info("Tipo de entrega", entrega.getTipo()));
        String contenidoEntrega;

        if ("Archivo".equalsIgnoreCase(entrega.getTipo())) {
            contenidoEntrega = entrega.getNombreArchivo();
        } else {
            contenidoEntrega = entrega.getContenido();
        }
        
        if ("Archivo".equalsIgnoreCase(entrega.getTipo())) {
            JButton btnDescargar = new JButton("Descargar archivo");
            btnDescargar.addActionListener(e -> descargarArchivo());
            panel.add(btnDescargar);
        }

        panel.add(info("Contenido", contenidoEntrega));
        panel.add(info("Fecha y hora de entrega",
        String.valueOf(entrega.getFechaHoraEntrega())));
        panel.add(info("Puntaje máximo", String.valueOf(actividad.getPuntuacionMaxima())));
        panel.add(Box.createVerticalStrut(10));

        JLabel lblCal = new JLabel("Calificación");
        lblCal.setFont(ETIQUETA);
        lblCal.setForeground(new Color(60, 70, 85));
        lblCal.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCalificacion.setFont(CAMPO);
        txtCalificacion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        txtCalificacion.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(210, 215, 225)), new EmptyBorder(6, 10, 6, 10)));

        JLabel lblObs = new JLabel("Observaciones");
        lblObs.setFont(ETIQUETA);
        lblObs.setForeground(new Color(60, 70, 85));
        lblObs.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtObservaciones.setFont(CAMPO);
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);

        panel.add(lblCal);
        panel.add(Box.createVerticalStrut(4));
        panel.add(txtCalificacion);
        panel.add(Box.createVerticalStrut(12));
        panel.add(lblObs);
        panel.add(Box.createVerticalStrut(4));
        panel.add(new JScrollPane(txtObservaciones));
        panel.add(Box.createVerticalStrut(15));

        JButton btnGuardar = new JButton("Guardar calificación");
        JButton btnCancelar = new JButton("Cancelar");
        estilizar(btnGuardar, new Color(31, 78, 121));
        estilizar(btnCancelar, new Color(120, 130, 145));
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acciones.setBackground(Color.WHITE);
        acciones.add(btnCancelar);
        acciones.add(btnGuardar);
        panel.add(acciones);

        setContentPane(new JScrollPane(panel));
    }

    private JLabel info(String etiqueta, String valor) {
        JLabel lbl = new JLabel(etiqueta + ": " + valor);
        lbl.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lbl.setForeground(new Color(60, 70, 85));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(new EmptyBorder(2, 0, 2, 0));
        return lbl;
    }

    private String nombreEstudiante() {
        try {
            Optional<Usuario> resultado = new UsuarioDAO().buscarPorCorreo(entrega.getCorreoEstudiante());
            return resultado.isPresent() ? resultado.get().getNombre() : entrega.getCorreoEstudiante();
        } catch (Exception e) {
            return entrega.getCorreoEstudiante();
        }
    }
    
    private void estilizar(JButton b, Color color) {
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Tahoma", Font.BOLD, 12));
        b.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
    }

    private boolean precargar() {
        try {
            CalificacionDAO dao = new CalificacionDAO();
            Optional<Calificacion> resultado = dao.buscarPorEntrega(entrega.getId());

            if (resultado.isPresent()) {
                Calificacion existente = resultado.get();

                txtCalificacion.setText(String.valueOf(existente.getCalificacion()));
                txtObservaciones.setText(existente.getObservaciones() != null ? existente.getObservaciones() : "");
            }

            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No fue posible consultar la calificación: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private boolean guardar() {
        String texto = txtCalificacion.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa una calificación.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        double valor;

        try {
            valor = Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La calificación debe ser numérica.");
            return false;
        }

        if (valor < 0 || valor > actividad.getPuntuacionMaxima()) {
            JOptionPane.showMessageDialog(this, "La calificación debe estar entre 0 y " + actividad.getPuntuacionMaxima() + ".");
            return false;
        }

        String observaciones = txtObservaciones.getText().trim();

        try {
            CalificacionDAO dao = new CalificacionDAO();
            Optional<Calificacion> resultado = dao.buscarPorEntrega(entrega.getId());

            boolean guardado;

            if (resultado.isPresent()) {
                Calificacion existente = resultado.get();
                Calificacion actualizada = new Calificacion(existente.getId(), entrega.getId(), actividad.getId(), entrega.getCorreoEstudiante(), valor, observaciones, new Date(), true);
                guardado = dao.actualizar(actualizada);

            } else {
                Calificacion nueva = new Calificacion(UUID.randomUUID().toString(), entrega.getId(), actividad.getId(), entrega.getCorreoEstudiante(), valor, observaciones, new Date(), true);
                guardado = dao.registrar(nueva);
            }

            if (!guardado) {
                JOptionPane.showMessageDialog(this, "No fue posible guardar la calificación.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            JOptionPane.showMessageDialog(this, "La calificación se guardó correctamente en MongoDB.", "Calificación registrada", JOptionPane.INFORMATION_MESSAGE);

            exitoso = true;
            dispose();
            return true;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la calificación: " + e.getMessage(), "Error de persistencia", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean isExitoso() { 
        return exitoso; 
    }
    
    private void descargarArchivo() {
        byte[] datos = entrega.getArchivo();

        if (datos == null || datos.length == 0) {
            JOptionPane.showMessageDialog(this, "No se encontraron datos del archivo.", "Archivo no disponible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar archivo de entrega");
        chooser.setSelectedFile(new java.io.File(entrega.getNombreArchivo()));
        int opcion = chooser.showSaveDialog(this);

        if (opcion == JFileChooser.APPROVE_OPTION) {
            java.io.File destino = chooser.getSelectedFile();

            if (destino.exists()) {
                int confirmar = JOptionPane.showConfirmDialog(this, "El archivo ya existe. ¿Deseas reemplazarlo?", "Confirmar reemplazo", JOptionPane.YES_NO_OPTION);

                if (confirmar != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            try {
                Files.write(destino.toPath(), datos);
                JOptionPane.showMessageDialog(this, "El archivo se descargó correctamente.", "Descarga completada", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "No fue posible guardar el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
