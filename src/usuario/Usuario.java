/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuario;

/**
 *
 * @author yanier
 */
public class Usuario {
  public int id;
  public String nombre, apellido, email, username, clave, rol;

  public Usuario(int id, String nombre, String apellido,
                 String email, String username, String clave, String rol) {
    this.id = id; 
    this.nombre = nombre; 
    this.apellido = apellido;
    this.email = email; 
    this.username = username; 
    this.clave = clave; 
    this.rol = rol;
  }

  public String getNombreCompleto() { return nombre + " " + apellido; }
  
public String getEmail() {
    return email;
}

public String getRol() {
    return rol;
}
}

