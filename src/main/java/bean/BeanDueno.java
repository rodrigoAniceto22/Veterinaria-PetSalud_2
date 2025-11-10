package bean;

import java.io.Serializable;

/**
 * Bean Dueño - Propietarios de mascotas
 * Veterinaria PetSalud
 */
public class BeanDueno implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idDueno;
    private String dni;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String email;
    private String direccion;
    
    // Constructores
    public BeanDueno() {
        super();
    }
    
    public BeanDueno(int idDueno, String dni, String nombres, String apellidos, 
                     String telefono, String email, String direccion) {
        this.idDueno = idDueno;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }
    
    // Constructor sin ID (para insertar)
    public BeanDueno(String dni, String nombres, String apellidos, 
                     String telefono, String email, String direccion) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }
    
    // Getters y Setters
    public int getIdDueno() {
        return idDueno;
    }
    
    public void setIdDueno(int idDueno) {
        this.idDueno = idDueno;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    // Método auxiliar
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    @Override
    public String toString() {
        return "BeanDueno [idDueno=" + idDueno + ", dni=" + dni + 
               ", nombres=" + nombres + ", apellidos=" + apellidos + 
               ", telefono=" + telefono + ", email=" + email + 
               ", direccion=" + direccion + "]";
    }
}