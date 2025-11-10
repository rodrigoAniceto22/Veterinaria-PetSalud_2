package bean;

import java.io.Serializable;

/**
 * Bean Mascota - Animales de compañía
 * Veterinaria PetSalud
 */
public class BeanMascota implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String sexo;
    private double peso;
    private String color;
    private String observaciones;
    private int idDueno;
    
    // Atributos adicionales (para mostrar información del dueño)
    private String nombreDueno;
    private String dniDueno;
    
    // Constructores
    public BeanMascota() {
        super();
    }
    
    public BeanMascota(int idMascota, String nombre, String especie, String raza, 
                       int edad, String sexo, double peso, String color, 
                       String observaciones, int idDueno) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.color = color;
        this.observaciones = observaciones;
        this.idDueno = idDueno;
    }
    
    // Constructor sin ID (para insertar)
    public BeanMascota(String nombre, String especie, String raza, int edad, 
                       String sexo, double peso, String color, 
                       String observaciones, int idDueno) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.color = color;
        this.observaciones = observaciones;
        this.idDueno = idDueno;
    }
    
    // Getters y Setters
    public int getIdMascota() {
        return idMascota;
    }
    
    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getEspecie() {
        return especie;
    }
    
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    
    public String getRaza() {
        return raza;
    }
    
    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public String getSexo() {
        return sexo;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    public double getPeso() {
        return peso;
    }
    
    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public int getIdDueno() {
        return idDueno;
    }
    
    public void setIdDueno(int idDueno) {
        this.idDueno = idDueno;
    }
    
    public String getNombreDueno() {
        return nombreDueno;
    }
    
    public void setNombreDueno(String nombreDueno) {
        this.nombreDueno = nombreDueno;
    }
    
    public String getDniDueno() {
        return dniDueno;
    }
    
    public void setDniDueno(String dniDueno) {
        this.dniDueno = dniDueno;
    }
    
    @Override
    public String toString() {
        return "BeanMascota [idMascota=" + idMascota + ", nombre=" + nombre + 
               ", especie=" + especie + ", raza=" + raza + ", edad=" + edad + 
               ", sexo=" + sexo + ", peso=" + peso + ", color=" + color + 
               ", idDueno=" + idDueno + "]";
    }
}