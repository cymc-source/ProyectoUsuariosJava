/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuario;
import db.Connector;
import java.sql.*;

/**
 *
 * @author yanier
 */
public class Usuarios {
 // validarUsuario: busca por username y clave, devuelve Usuario o null
  public static Usuario validarUsuario(String username, String clave) {
    String sql = "SELECT * FROM usuarios WHERE username = ? AND clave = ?";
    try (Connection c = Connector.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {
      p.setString(1, username); p.setString(2, clave);
      try (ResultSet r = p.executeQuery()) {
        if (r.next()) {
          return new Usuario(
            r.getInt("id"),
            r.getString("nombre"),
            r.getString("apellido"),
            r.getString("email"),
            r.getString("username"),
            r.getString("clave"),
            r.getString("rol")
          );
        }
      }
    } catch (SQLException e) { System.out.println("Error validar: " + e.getMessage()); }
    return null;
  }

  // registrarUsuarios: inserta un usuario
  public static boolean registrarUsuarios(String nombre, String apellido, String email,
                                          String username, String clave, String rol) {
    String sql = "INSERT INTO usuarios(nombre, apellido, email, username, clave, rol) VALUES(?,?,?,?,?,?)";
    try { return Connector.ejecutarUpdate(sql, nombre, apellido, email, username, clave, rol) > 0; }
    catch (SQLException e) { System.out.println("Error registrar: " + e.getMessage()); return false; }
  }
}   

