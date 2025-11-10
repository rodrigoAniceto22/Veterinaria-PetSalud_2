package bean;

import java.io.Serializable;

/**
 * Bean Veterinario - Médicos veterinarios
 * Veterinaria PetSalud
 */
public class BeanVeterinario implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idVeterinario;
    private String nombres;
    private String apellidos;
    private String especialidad;
    private String telefono;
    private String email;
    private String colegiatura;
    private boolean activo;
    
    // Constructores
    public BeanVeterinario() {
        super();
        this.activo = true;
    }
    
    public BeanVeterinario(int idVeterinario, String nombres, String apellidos, 
                          String especialidad, String telefono, String email, 
                          String colegiatura, boolean activo) {
        this.idVeterinario = idVeterinario;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.colegiatura = colegiatura;
        this.activo = activo;
    }
    
    // Constructor sin ID (para insertar)
    public BeanVeterinario(String nombres, String apellidos, String especialidad, 
                          String telefono, String email, String colegiatura) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.colegiatura = colegiatura;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdVeterinario() {
        return idVeterinario;
    }
    
    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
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
    
    public String getColegiatura() {
        return colegiatura;
    }
    
    public void setColegiatura(String colegiatura) {
        this.colegiatura = colegiatura;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // Método auxiliar
    public String getNombreCompleto() {
        return "Dr(a). " + nombres + " " + apellidos;
    }
    
    @Override
    public String toString() {
        return "BeanVeterinario [idVeterinario=" + idVeterinario + 
               ", nombres=" + nombres + ", apellidos=" + apellidos + 
               ", especialidad=" + especialidad + ", colegiatura=" + colegiatura + 
               ", activo=" + activo + "]";
    }
}