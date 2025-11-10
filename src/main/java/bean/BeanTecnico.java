package bean;

import java.io.Serializable;

/**
 * Bean Técnico Veterinario - Personal de laboratorio
 * Veterinaria PetSalud
 */
public class BeanTecnico implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idTecnico;
    private String nombres;
    private String apellidos;
    private String especialidad;
    private String telefono;
    private String email;
    private String certificacion;
    private boolean activo;
    
    // Constructores
    public BeanTecnico() {
        super();
        this.activo = true;
    }
    
    public BeanTecnico(int idTecnico, String nombres, String apellidos, 
                       String especialidad, String telefono, String email, 
                       String certificacion, boolean activo) {
        this.idTecnico = idTecnico;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.certificacion = certificacion;
        this.activo = activo;
    }
    
    // Constructor sin ID (para insertar)
    public BeanTecnico(String nombres, String apellidos, String especialidad, 
                       String telefono, String email, String certificacion) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.certificacion = certificacion;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdTecnico() {
        return idTecnico;
    }
    
    public void setIdTecnico(int idTecnico) {
        this.idTecnico = idTecnico;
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
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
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
    
    public String getCertificacion() {
        return certificacion;
    }
    
    public void setCertificacion(String certificacion) {
        this.certificacion = certificacion;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // Método auxiliar
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    @Override
    public String toString() {
        return "BeanTecnico [idTecnico=" + idTecnico + ", nombres=" + nombres + 
               ", apellidos=" + apellidos + ", especialidad=" + especialidad + 
               ", certificacion=" + certificacion + ", activo=" + activo + "]";
    }
}