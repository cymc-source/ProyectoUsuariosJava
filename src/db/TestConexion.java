/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;
import java.sql.Connection;
/**
 *
 * @author yanier
 */
public class TestConexion {
    public static void main(String[] args) {
        try (Connection c = Connector.getConnection()) {
            if (c != null) {
                System.out.println("✅ Conexión OK: " 
                    + c.getMetaData().getDatabaseProductName() + " " 
                    + c.getMetaData().getDatabaseProductVersion());
            } else {
                System.out.println("❌ Conexión null (revisa parámetros)");
            }
        } catch (Exception e) {
            System.out.println("❌ Fallo al conectar:");
            e.printStackTrace(); // Muestra el error completo para depuración
        }
    }
}
