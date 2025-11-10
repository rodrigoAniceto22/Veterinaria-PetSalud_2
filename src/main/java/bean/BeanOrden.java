package bean;

import java.io.Serializable;
import java.util.Date;

/**
 * Bean Orden Veterinaria - Órdenes de exámenes
 * Veterinaria PetSalud
 */
public class BeanOrden implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idOrden;
    private Date fechaOrden;
    private String tipoExamen;
    private String prioridad;
    private String estado;
    private String observaciones;
    private String diagnosticoPresuntivo;
    private String sintomas;
    private int idMascota;
    private int idVeterinario;
    private String veterinario; // Nombre del veterinario
    
    // Atributos adicionales (para mostrar información relacionada)
    private String nombreMascota;
    private String especieMascota;
    private String nombreVeterinario;
    private String especialidadVeterinario;
    
    // Constructores
    public BeanOrden() {
        super();
        this.fechaOrden = new Date();
        this.estado = "Pendiente";
        this.prioridad = "Media";
    }
    
    public BeanOrden(int idOrden, Date fechaOrden, String tipoExamen, 
                     String prioridad, String estado, String observaciones,
                     String diagnosticoPresuntivo, String sintomas,
                     int idMascota, int idVeterinario) {
        this.idOrden = idOrden;
        this.fechaOrden = fechaOrden;
        this.tipoExamen = tipoExamen;
        this.prioridad = prioridad;
        this.estado = estado;
        this.observaciones = observaciones;
        this.diagnosticoPresuntivo = diagnosticoPresuntivo;
        this.sintomas = sintomas;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }
    
    // Constructor sin ID (para insertar)
    public BeanOrden(Date fechaOrden, String tipoExamen, String prioridad,
                     String estado, String observaciones, String diagnosticoPresuntivo,
                     String sintomas, int idMascota, int idVeterinario) {
        this.fechaOrden = fechaOrden;
        this.tipoExamen = tipoExamen;
        this.prioridad = prioridad;
        this.estado = estado;
        this.observaciones = observaciones;
        this.diagnosticoPresuntivo = diagnosticoPresuntivo;
        this.sintomas = sintomas;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }
    
    // Getters y Setters
    public int getIdOrden() {
        return idOrden;
    }
    
    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }
    
    public Date getFechaOrden() {
        return fechaOrden;
    }
    
    public void setFechaOrden(Date fechaOrden) {
        this.fechaOrden = fechaOrden;
    }
    
    public String getTipoExamen() {
        return tipoExamen;
    }
    
    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }
    
    public String getPrioridad() {
        return prioridad;
    }
    
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public String getDiagnosticoPresuntivo() {
        return diagnosticoPresuntivo;
    }
    
    public void setDiagnosticoPresuntivo(String diagnosticoPresuntivo) {
        this.diagnosticoPresuntivo = diagnosticoPresuntivo;
    }
    
    public String getSintomas() {
        return sintomas;
    }
    
    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }
    
    public int getIdMascota() {
        return idMascota;
    }
    
    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }
    
    public int getIdVeterinario() {
        return idVeterinario;
    }
    
    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }
    
    public String getVeterinario() {
        return veterinario;
    }
    
    public void setVeterinario(String veterinario) {
        this.veterinario = veterinario;
    }
    
    public String getNombreMascota() {
        return nombreMascota;
    }
    
    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }
    
    public String getEspecieMascota() {
        return especieMascota;
    }
    
    public void setEspecieMascota(String especieMascota) {
        this.especieMascota = especieMascota;
    }
    
    public String getNombreVeterinario() {
        return nombreVeterinario;
    }
    
    public void setNombreVeterinario(String nombreVeterinario) {
        this.nombreVeterinario = nombreVeterinario;
    }
    
    public String getEspecialidadVeterinario() {
        return especialidadVeterinario;
    }
    
    public void setEspecialidadVeterinario(String especialidadVeterinario) {
        this.especialidadVeterinario = especialidadVeterinario;
    }
    
    @Override
    public String toString() {
        return "BeanOrden [idOrden=" + idOrden + ", fechaOrden=" + fechaOrden + 
               ", tipoExamen=" + tipoExamen + ", estado=" + estado + 
               ", prioridad=" + prioridad + ", idMascota=" + idMascota + 
               ", idVeterinario=" + idVeterinario + "]";
    }
}