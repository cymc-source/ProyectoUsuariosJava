/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;
import login.FrmLogin;
/**
 *
 * @author yanier
 */
public class MainApp {
  public static void main(String[] args) {
    // crear tabla si no existe (opcional)
    try {
      String sql = "CREATE TABLE IF NOT EXISTS usuarios ("
        + "id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100), apellido VARCHAR(100),"
        + "email VARCHAR(150), username VARCHAR(50) UNIQUE, clave VARCHAR(100), rol VARCHAR(50))";
      // Usar el nombre correcto de la clase Connector (revisa si tu archivo se llama Connector.java)
      db.Connector.ejecutarUpdate(sql);
    } catch (Exception e) {
      // mostrar mensaje mínimo en consola (no detener)
      System.out.println("Info: tabla usuarios ya existe o hubo error al crearla: " + e.getMessage());
    }

    // usuario de prueba (si quieres) - revisa que Usuarios.registrarUsuarios es static
    try {
      usuario.Usuarios.registrarUsuarios("Admin","Local","admin@local","admin","1234","ADMIN");
    } catch (Exception ex) {
      System.out.println("No se pudo crear usuario de prueba: " + ex.getMessage());
    }

    // iniciar la UI (usa el nombre exacto de la clase de tu login)
    javax.swing.SwingUtilities.invokeLater(new Runnable() {
      public void run() {
        new FrmLogin().setVisible(true); 
      }
    });
  }
}