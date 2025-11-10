package bean;

import java.io.Serializable;
import java.util.Date;

/**
 * Bean Toma de Muestra - Registro de toma de muestras
 * Veterinaria PetSalud
 */
public class BeanTomaMuestra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idToma;
    private Date fechaHora;
    private String tipoMuestra;
    private String metodoObtencion;
    private String volumenMuestra;
    private String condicionesMuestra;
    private String observaciones;
    private String estado;
    private String codigoMuestra;
    private int idOrden;
    private int idTecnico;
    
    // Atributos adicionales (para mostrar información relacionada)
    private String tipoExamen;
    private String nombreTecnico;
    
    // Constructores
    public BeanTomaMuestra() {
        super();
        this.fechaHora = new Date();
        this.estado = "PROGRAMADA";
    }
    
    public BeanTomaMuestra(int idToma, Date fechaHora, String tipoMuestra,
                          String metodoObtencion, String volumenMuestra,
                          String condicionesMuestra, String observaciones,
                          String estado, String codigoMuestra,
                          int idOrden, int idTecnico) {
        this.idToma = idToma;
        this.fechaHora = fechaHora;
        this.tipoMuestra = tipoMuestra;
        this.metodoObtencion = metodoObtencion;
        this.volumenMuestra = volumenMuestra;
        this.condicionesMuestra = condicionesMuestra;
        this.observaciones = observaciones;
        this.estado = estado;
        this.codigoMuestra = codigoMuestra;
        this.idOrden = idOrden;
        this.idTecnico = idTecnico;
    }
    
    // Getters y Setters
    public int getIdToma() {
        return idToma;
    }
    
    public void setIdToma(int idToma) {
        this.idToma = idToma;
    }
    
    public Date getFechaHora() {
        return fechaHora;
    }
    
    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    public String getTipoMuestra() {
        return tipoMuestra;
    }
    
    public void setTipoMuestra(String tipoMuestra) {
        this.tipoMuestra = tipoMuestra;
    }
    
    public String getMetodoObtencion() {
        return metodoObtencion;
    }
    
    public void setMetodoObtencion(String metodoObtencion) {
        this.metodoObtencion = metodoObtencion;
    }
    
    public String getVolumenMuestra() {
        return volumenMuestra;
    }
    
    public void setVolumenMuestra(String volumenMuestra) {
        this.volumenMuestra = volumenMuestra;
    }
    
    public String getCondicionesMuestra() {
        return condicionesMuestra;
    }
    
    public void setCondicionesMuestra(String condicionesMuestra) {
        this.condicionesMuestra = condicionesMuestra;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public String getCodigoMuestra() {
        return codigoMuestra;
    }
    
    public void setCodigoMuestra(String codigoMuestra) {
        this.codigoMuestra = codigoMuestra;
    }
    
    public int getIdOrden() {
        return idOrden;
    }
    
    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }
    
    public int getIdTecnico() {
        return idTecnico;
    }
    
    public void setIdTecnico(int idTecnico) {
        this.idTecnico = idTecnico;
    }
    
    public String getTipoExamen() {
        return tipoExamen;
    }
    
    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }
    
    public String getNombreTecnico() {
        return nombreTecnico;
    }
    
    public void setNombreTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
    }
    
    @Override
    public String toString() {
        return "BeanTomaMuestra [idToma=" + idToma + ", fechaHora=" + fechaHora + 
               ", tipoMuestra=" + tipoMuestra + ", codigoMuestra=" + codigoMuestra + 
               ", estado=" + estado + ", idOrden=" + idOrden + 
               ", idTecnico=" + idTecnico + "]";
    }
}