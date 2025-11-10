package bean;

import java.io.Serializable;
import java.util.Date;

/**
 * Bean Resultado Veterinario - Resultados de análisis
 * Veterinaria PetSalud
 */
public class BeanResultado implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idResultado;
    private Date fechaResultado;
    private String descripcion;
    private String valores;
    private String valoresReferencia;
    private String conclusiones;
    private String recomendaciones;
    private boolean validado;
    private Date fechaValidacion;
    private boolean entregado;
    private Date fechaEntrega;
    private String metodoAnalisis;
    private String observacionesTecnicas;
    private int idOrden;
    
    // Atributos adicionales (para mostrar información relacionada)
    private String tipoExamen;
    private String nombreMascota;
    private String nombreVeterinario;
    
    // Constructores
    public BeanResultado() {
        super();
        this.fechaResultado = new Date();
        this.validado = false;
        this.entregado = false;
    }
    
    public BeanResultado(int idResultado, Date fechaResultado, String descripcion,
                        String valores, String valoresReferencia, String conclusiones,
                        String recomendaciones, boolean validado, Date fechaValidacion,
                        boolean entregado, Date fechaEntrega, String metodoAnalisis,
                        String observacionesTecnicas, int idOrden) {
        this.idResultado = idResultado;
        this.fechaResultado = fechaResultado;
        this.descripcion = descripcion;
        this.valores = valores;
        this.valoresReferencia = valoresReferencia;
        this.conclusiones = conclusiones;
        this.recomendaciones = recomendaciones;
        this.validado = validado;
        this.fechaValidacion = fechaValidacion;
        this.entregado = entregado;
        this.fechaEntrega = fechaEntrega;
        this.metodoAnalisis = metodoAnalisis;
        this.observacionesTecnicas = observacionesTecnicas;
        this.idOrden = idOrden;
    }
    
    // Getters y Setters
    public int getIdResultado() {
        return idResultado;
    }
    
    public void setIdResultado(int idResultado) {
        this.idResultado = idResultado;
    }
    
    public Date getFechaResultado() {
        return fechaResultado;
    }
    
    public void setFechaResultado(Date fechaResultado) {
        this.fechaResultado = fechaResultado;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getValores() {
        return valores;
    }
    
    public void setValores(String valores) {
        this.valores = valores;
    }
    
    public String getValoresReferencia() {
        return valoresReferencia;
    }
    
    public void setValoresReferencia(String valoresReferencia) {
        this.valoresReferencia = valoresReferencia;
    }
    
    public String getConclusiones() {
        return conclusiones;
    }
    
    public void setConclusiones(String conclusiones) {
        this.conclusiones = conclusiones;
    }
    
    public String getRecomendaciones() {
        return recomendaciones;
    }
    
    public void setRecomendaciones(String recomendaciones) {
        this.recomendaciones = recomendaciones;
    }
    
    public boolean isValidado() {
        return validado;
    }
    
    public void setValidado(boolean validado) {
        this.validado = validado;
    }
    
    public Date getFechaValidacion() {
        return fechaValidacion;
    }
    
    public void setFechaValidacion(Date fechaValidacion) {
        this.fechaValidacion = fechaValidacion;
    }
    
    public boolean isEntregado() {
        return entregado;
    }
    
    public void setEntregado(boolean entregado) {
        this.entregado = entregado;
    }
    
    public Date getFechaEntrega() {
        return fechaEntrega;
    }
    
    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    
    public String getMetodoAnalisis() {
        return metodoAnalisis;
    }
    
    public void setMetodoAnalisis(String metodoAnalisis) {
        this.metodoAnalisis = metodoAnalisis;
    }
    
    public String getObservacionesTecnicas() {
        return observacionesTecnicas;
    }
    
    public void setObservacionesTecnicas(String observacionesTecnicas) {
        this.observacionesTecnicas = observacionesTecnicas;
    }
    
    public int getIdOrden() {
        return idOrden;
    }
    
    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }
    
    public String getTipoExamen() {
        return tipoExamen;
    }
    
    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }
    
    public String getNombreMascota() {
        return nombreMascota;
    }
    
    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }
    
    public String getNombreVeterinario() {
        return nombreVeterinario;
    }
    
    public void setNombreVeterinario(String nombreVeterinario) {
        this.nombreVeterinario = nombreVeterinario;
    }
    
    @Override
    public String toString() {
        return "BeanResultado [idResultado=" + idResultado + 
               ", fechaResultado=" + fechaResultado + ", descripcion=" + descripcion + 
               ", validado=" + validado + ", entregado=" + entregado + 
               ", idOrden=" + idOrden + "]";
    }
}