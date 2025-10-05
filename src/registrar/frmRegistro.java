/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrar;
import javax.swing.*;
import usuario.Usuarios;
/**
 *
 * @author yanier
 */
public class frmRegistro extends JFrame {

    private JTextField txtNombre, txtApellido, txtEmail, txtUsername, txtRol;
    private JPasswordField txtClave;
    private JButton btnGuardar;

    public frmRegistro() {
        setTitle("Registro de Usuario");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // Campos de texto
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panel.add(txtNombre);

        panel.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panel.add(txtApellido);

        panel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);

        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Clave:"));
        txtClave = new JPasswordField();
        panel.add(txtClave);

        panel.add(new JLabel("Rol:"));
        txtRol = new JTextField();
        panel.add(txtRol);

        // Botón guardar
        btnGuardar = new JButton("Guardar");
        panel.add(btnGuardar);

        add(panel);

        // Acción del botón
        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String email = txtEmail.getText().trim();
            String username = txtUsername.getText().trim();
            String clave = new String(txtClave.getPassword()).trim();
            String rol = txtRol.getText().trim();

            if(nombre.isEmpty() || username.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete los campos requeridos");
                return;
            }

            boolean ok = Usuarios.registrarUsuarios(nombre, apellido, email, username, clave, rol);
            if(ok) {
                JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
                // opcional: limpiar campos
                txtNombre.setText(""); txtApellido.setText(""); txtEmail.setText("");
                txtUsername.setText(""); txtClave.setText(""); txtRol.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar (ver consola)");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmRegistro().setVisible(true));
    }
}