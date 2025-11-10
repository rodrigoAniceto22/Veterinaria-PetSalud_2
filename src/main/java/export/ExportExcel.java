package export;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;

/**
 * Exportación a CSV (compatible con Excel)
 * Veterinaria PetSalud - Sin librerías externas
 */
public class ExportExcel {
    
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private static final SimpleDateFormat dateFormatSimple = new SimpleDateFormat("dd/MM/yyyy");
    private static final String SEPARATOR = ",";
    private static final String LINE_BREAK = "\n";
    
    /**
     * Exportar listado de dueños a CSV
     */
    public static String exportarDuenos(List<BeanDueno> lista) {
        StringBuilder csv = new StringBuilder();
        
        // Encabezado
        csv.append("LISTADO DE DUEÑOS - VETERINARIA PETSALUD").append(LINE_BREAK);
        csv.append("Fecha de generación: ").append(dateFormat.format(new Date())).append(LINE_BREAK);
        csv.append(LINE_BREAK);
        
        // Cabecera de columnas
        csv.append("DNI").append(SEPARATOR);
        csv.append("Nombres").append(SEPARATOR);
        csv.append("Apellidos").append(SEPARATOR);
        csv.append("Teléfono").append(SEPARATOR);
        csv.append("Email").append(SEPARATOR);
        csv.append("Dirección").append(LINE_BREAK);
        
        // Datos
        for (BeanDueno dueno : lista) {
            csv.append(escapeCsv(dueno.getDni())).append(SEPARATOR);
            csv.append(escapeCsv(dueno.getNombres())).append(SEPARATOR);
            csv.append(escapeCsv(dueno.getApellidos())).append(SEPARATOR);
            csv.append(escapeCsv(dueno.getTelefono())).append(SEPARATOR);
            csv.append(escapeCsv(dueno.getEmail() != null ? dueno.getEmail() : "-")).append(SEPARATOR);
            csv.append(escapeCsv(dueno.getDireccion() != null ? dueno.getDireccion() : "-")).append(LINE_BREAK);
        }
        
        // Total
        csv.append(LINE_BREAK);
        csv.append("Total de registros: ").append(lista.size()).append(LINE_BREAK);
        
        return csv.toString();
    }
    
    /**
     * Exportar listado de mascotas a CSV
     */
    public static String exportarMascotas(List<BeanMascota> lista) {
        StringBuilder csv = new StringBuilder();
        
        // Encabezado
        csv.append("LISTADO DE MASCOTAS - VETERINARIA PETSALUD").append(LINE_BREAK);
        csv.append("Fecha de generación: ").append(dateFormat.format(new Date())).append(LINE_BREAK);
        csv.append(LINE_BREAK);
        
        // Cabecera de columnas
        csv.append("Nombre").append(SEPARATOR);
        csv.append("Especie").append(SEPARATOR);
        csv.append("Raza").append(SEPARATOR);
        csv.append("Edad").append(SEPARATOR);
        csv.append("Sexo").append(SEPARATOR);
        csv.append("Peso (kg)").append(SEPARATOR);
        csv.append("Color").append(SEPARATOR);
        csv.append("Dueño").append(LINE_BREAK);
        
        // Datos
        for (BeanMascota mascota : lista) {
            csv.append(escapeCsv(mascota.getNombre())).append(SEPARATOR);
            csv.append(escapeCsv(mascota.getEspecie())).append(SEPARATOR);
            csv.append(escapeCsv(mascota.getRaza() != null ? mascota.getRaza() : "-")).append(SEPARATOR);
            csv.append(mascota.getEdad()).append(SEPARATOR);
            csv.append(escapeCsv(mascota.getSexo() != null ? mascota.getSexo() : "-")).append(SEPARATOR);
            csv.append(mascota.getPeso()).append(SEPARATOR);
            csv.append(escapeCsv(mascota.getColor() != null ? mascota.getColor() : "-")).append(SEPARATOR);
            csv.append(escapeCsv(mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "-")).append(LINE_BREAK);
        }
        
        // Total
        csv.append(LINE_BREAK);
        csv.append("Total de registros: ").append(lista.size()).append(LINE_BREAK);
        
        return csv.toString();
    }
    
    /**
     * Exportar listado de órdenes a CSV
     */
    public static String exportarOrdenes(List<BeanOrden> lista) {
        StringBuilder csv = new StringBuilder();
        
        // Encabezado
        csv.append("LISTADO DE ÓRDENES VETERINARIAS - VETERINARIA PETSALUD").append(LINE_BREAK);
        csv.append("Fecha de generación: ").append(dateFormat.format(new Date())).append(LINE_BREAK);
        csv.append(LINE_BREAK);
        
        // Cabecera de columnas
        csv.append("ID").append(SEPARATOR);
        csv.append("Fecha").append(SEPARATOR);
        csv.append("Tipo Examen").append(SEPARATOR);
        csv.append("Mascota").append(SEPARATOR);
        csv.append("Prioridad").append(SEPARATOR);
        csv.append("Estado").append(SEPARATOR);
        csv.append("Veterinario").append(LINE_BREAK);
        
        // Datos
        for (BeanOrden orden : lista) {
            csv.append(orden.getIdOrden()).append(SEPARATOR);
            csv.append(dateFormatSimple.format(orden.getFechaOrden())).append(SEPARATOR);
            csv.append(escapeCsv(orden.getTipoExamen())).append(SEPARATOR);
            csv.append(escapeCsv(orden.getNombreMascota() != null ? orden.getNombreMascota() : "-")).append(SEPARATOR);
            csv.append(escapeCsv(orden.getPrioridad())).append(SEPARATOR);
            csv.append(escapeCsv(orden.getEstado())).append(SEPARATOR);
            csv.append(escapeCsv(orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "-")).append(LINE_BREAK);
        }
        
        // Total
        csv.append(LINE_BREAK);
        csv.append("Total de registros: ").append(lista.size()).append(LINE_BREAK);
        
        return csv.toString();
    }
    
    /**
     * Escapar caracteres especiales para CSV
     */
    private static String escapeCsv(String str) {
        if (str == null) return "";
        
        // Si contiene coma, comillas o saltos de línea, envolver en comillas
        if (str.contains(",") || str.contains("\"") || str.contains("\n") || str.contains("\r")) {
            // Escapar comillas dobles duplicándolas
            str = str.replace("\"", "\"\"");
            return "\"" + str + "\"";
        }
        
        return str;
    }
}