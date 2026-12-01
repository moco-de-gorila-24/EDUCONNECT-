/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion;

import DAO.CargaMasivaDAO;
import DAO.UsuarioDAO;
import Entidades.TipoUsuario;
import Entidades.Usuario;
import Interfaces.IUsuarioDAO;
import Utilidades.PasswordUtil;
import com.mongodb.MongoException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author Jorge
 */
public class FrmLogin extends JFrame {
    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private JComboBox<String> cmbTipoUsuario;

    public FrmLogin() {
        setTitle("EduConnect");
        setSize(920, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));

        panelIzquierdo.setBackground(new Color(31, 78, 121));
        panelIzquierdo.setPreferredSize(new Dimension(350, 550));
        panelIzquierdo.setBorder(new EmptyBorder(60, 35, 40, 35));

        JLabel lblLogo = new JLabel("EduConnect");
        lblLogo.setFont(new Font("SansSerif", Font.BOLD, 32));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitulo = new JLabel("EduConnecta");
        JLabel titulo2 = new JLabel("tu información");
        JLabel titulo3 = new JLabel("academica!");

        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        titulo2.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo2.setForeground(Color.WHITE);
        titulo2.setAlignmentX(Component.LEFT_ALIGNMENT);

        titulo3.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo3.setForeground(Color.WHITE);
        titulo3.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDescripcion = new JLabel("Consulta tus cursos, entrega");

        JLabel descripcion = new JLabel("actividades y mantén un seguimiento");

        JLabel descripcion2 = new JLabel("de tu progreso académico.");

        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblDescripcion.setForeground(new Color(220, 230, 240));
        lblDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        descripcion.setForeground(new Color(220, 230, 240));
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        descripcion2.setFont(new Font("SansSerif", Font.PLAIN, 15));
        descripcion2.setForeground(new Color(220, 230, 240));
        descripcion2.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelIzquierdo.add(lblLogo);
        panelIzquierdo.add(Box.createVerticalStrut(65));
        panelIzquierdo.add(lblTitulo);
        panelIzquierdo.add(titulo2);
        panelIzquierdo.add(titulo3);
        panelIzquierdo.add(Box.createVerticalStrut(20));
        panelIzquierdo.add(lblDescripcion);
        panelIzquierdo.add(descripcion);
        panelIzquierdo.add(descripcion2);

        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));

        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(new EmptyBorder(65, 65, 50, 65));

        JLabel lblBienvenida = new JLabel("Bienvenido");
        lblBienvenida.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblBienvenida.setForeground(new Color(35, 45, 60));

        JLabel lblSubtitulo = new JLabel("Inicia sesión para continuar");

        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblSubtitulo.setForeground(Color.GRAY);

        txtCorreo = new JTextField();
        txtContrasena = new JPasswordField();

        cmbTipoUsuario = new JComboBox<>(new String[]{"Estudiante", "Profesor"});

        configurarCampo(txtCorreo, "Correo electrónico");
        configurarCampo(txtContrasena, "Contraseña");
        configurarCombo(cmbTipoUsuario);

        JButton btnIniciar = crearBoton("Iniciar sesión", new Color(31, 78, 121));
        JButton btnRegistro = new JButton("Crear una cuenta");
        JButton btnCargaMasiva = crearBoton("Cargar datos de prueba", new Color(75, 120, 90));

        btnRegistro.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnRegistro.setForeground(new Color(31, 78, 121));
        btnRegistro.setBackground(Color.WHITE);
        btnRegistro.setBorderPainted(false);
        btnRegistro.setFocusPainted(false);
        btnRegistro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCargaMasiva.setText("<html><center>Cargar datos<br>de prueba</center></html>");
        btnCargaMasiva.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnCargaMasiva.setPreferredSize(new Dimension(130, 55));
        btnCargaMasiva.setMaximumSize(new Dimension(130, 55));

        panelFormulario.add(lblBienvenida);
        panelFormulario.add(Box.createVerticalStrut(10));
        panelFormulario.add(lblSubtitulo);
        panelFormulario.add(Box.createVerticalStrut(30));

        panelFormulario.add(crearEtiqueta("Correo electrónico"));
        panelFormulario.add(Box.createVerticalStrut(8));
        panelFormulario.add(txtCorreo);

        panelFormulario.add(Box.createVerticalStrut(18));
        panelFormulario.add(crearEtiqueta("Contraseña"));
        panelFormulario.add(Box.createVerticalStrut(8));
        panelFormulario.add(txtContrasena);

        panelFormulario.add(Box.createVerticalStrut(18));
        panelFormulario.add(crearEtiqueta("Tipo de usuario"));
        panelFormulario.add(Box.createVerticalStrut(8));
        panelFormulario.add(cmbTipoUsuario);

        JPanel accionesDerecha = new JPanel();
        accionesDerecha.setLayout(new BoxLayout(accionesDerecha, BoxLayout.Y_AXIS));
        accionesDerecha.setBackground(Color.WHITE);
        accionesDerecha.add(btnIniciar);
        accionesDerecha.add(Box.createVerticalStrut(12));
        accionesDerecha.add(btnRegistro);

        JPanel acciones = new JPanel(new BorderLayout(12, 0));
        acciones.setBackground(Color.WHITE);
        acciones.setAlignmentX(Component.LEFT_ALIGNMENT);
        acciones.add(btnCargaMasiva, BorderLayout.WEST);
        acciones.add(accionesDerecha, BorderLayout.CENTER);

        panelFormulario.add(Box.createVerticalStrut(28));
        panelFormulario.add(acciones);

        panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        setContentPane(panelPrincipal);

        btnIniciar.addActionListener(e -> iniciarSesion());

        btnRegistro.addActionListener(e -> {
            new FrmRegistro().setVisible(true);
            dispose();
        });

        btnCargaMasiva.addActionListener(e -> cargarDatosPrueba(btnCargaMasiva));
    }

    private void cargarDatosPrueba(JButton boton) {
        int opcion = JOptionPane.showConfirmDialog(
                this,
                "Se insertarán los datos de prueba en MongoDB. ¿Deseas continuar?",
                "Carga masiva",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        boton.setEnabled(false);
        boton.setText("Cargando...");

        new SwingWorker<Integer, Void>() {
            @Override
            protected Integer doInBackground() {
                return new CargaMasivaDAO().insertarDatosPrueba();
            }

            @Override
            protected void done() {
                boton.setEnabled(true);
                boton.setText("<html><center>Cargar datos<br>de prueba</center></html>");

                try {
                    int insertados = get();

                    if (insertados == 0) {
                        JOptionPane.showMessageDialog(
                                FrmLogin.this,
                                "Los datos de prueba ya estaban cargados."
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                                FrmLogin.this,
                                "Carga completada. Se insertaron "
                                        + insertados + " documentos."
                        );
                    }
                } catch (Exception ex) {
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;

                    JOptionPane.showMessageDialog(
                            FrmLogin.this,
                            "No fue posible realizar la carga masiva:\n"
                                    + causa.getMessage(),
                            "Error de MongoDB",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }.execute();
    }

    private void iniciarSesion() {
        String correo = txtCorreo.getText().trim().toLowerCase();
        String contrasena = new String(txtContrasena.getPassword());
        String tipoUsuario = cmbTipoUsuario.getSelectedItem().toString();

        if (correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.");

            return;
        }

        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(this, "Ingresa un correo válido.");

            return;
        }

        try {
            IUsuarioDAO usuarioDAO = new UsuarioDAO();
            Optional<Usuario> resultado = usuarioDAO.buscarPorCorreo(correo);

            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No existe una cuenta con ese correo.");

                return;
            }

            Usuario usuario = resultado.get();

            if (usuario.getTipoUsuario() != TipoUsuario.valueOf(tipoUsuario.toUpperCase())) {
                JOptionPane.showMessageDialog(this, "El tipo de usuario no coincide.");

                return;
            }

            if (!PasswordUtil.verificar(contrasena, usuario.getPasswordHash())) {
                JOptionPane.showMessageDialog(this, "Contraseña incorrecta.");

                return;
            }

            DatosSistema.usuarioActual = new DatosSistema.Usuario(
                    usuario.getNombre(),
                    usuario.getCorreo(),
                    usuario.getTelefono(),
                    usuario.getPasswordHash(),
                    usuario.getFechaNacimiento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    usuario.getTipoUsuario().name()
            );

            JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso.");
            new FrmPrincipal(usuario.getNombre(), usuario.getTipoUsuario().name()).setVisible(true);

            dispose();
        } catch (MongoException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible conectar con MongoDB.\nVerifica que el servidor esté iniciado.",
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 13));
        etiqueta.setForeground(new Color(60, 70, 85));
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        return etiqueta;
    }

    private void configurarCampo(JTextField campo, String texto) {
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        campo.setPreferredSize(new Dimension(300, 42));
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)),
                new EmptyBorder(8, 12, 8, 12)));
        campo.setToolTipText(texto);
    }

    private void configurarCombo(JComboBox<String> combo) {
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);

        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        boton.setPreferredSize(new Dimension(300, 45));
        return boton;
    }
}