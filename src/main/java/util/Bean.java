package util;

import java.io.Serializable;

/**
 * Clase base abstracta para todos los Beans
 * Define comportamiento común para las entidades
 * Veterinaria PetSalud
 */
public abstract class Bean implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Constructor por defecto
     */
    public Bean() {
        super();
    }
    
    /**
     * Método abstracto que debe ser implementado por todas las subclases
     * @return String representación del objeto
     */
    @Override
    public abstract String toString();
    
    /**
     * Validar si el objeto es válido (puede ser sobrescrito)
     * @return true si es válido, false si no
     */
    public boolean esValido() {
        return true;
    }
    
    /**
     * Comparar dos beans por sus atributos principales
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return true;
    }
    
    /**
     * Generar hash code basado en los atributos
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    /**
     * Método de utilidad para validar strings no vacíos
     */
    protected boolean esStringValido(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    /**
     * Método de utilidad para validar números positivos
     */
    protected boolean esNumeroPositivo(int numero) {
        return numero > 0;
    }
    
    /**
     * Método de utilidad para validar números positivos (double)
     */
    protected boolean esNumeroPositivo(double numero) {
        return numero > 0.0;
    }
}