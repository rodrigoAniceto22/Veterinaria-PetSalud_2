package export;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;

/**
 * Exportación a JSON sin librerías externas
 * Veterinaria PetSalud
 */
public class ExportJSON {
    
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Exportar listado de dueños a JSON
     */
    public static String exportarDuenos(List<BeanDueno> lista) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"metadata\": {\n");
        json.append("    \"titulo\": \"Listado de Dueños\",\n");
        json.append("    \"empresa\": \"Veterinaria PetSalud\",\n");
        json.append("    \"fechaGeneracion\": \"").append(dateFormat.format(new Date())).append("\",\n");
        json.append("    \"totalRegistros\": ").append(lista.size()).append("\n");
        json.append("  },\n");
        json.append("  \"datos\": [\n");
        
        for (int i = 0; i < lista.size(); i++) {
            BeanDueno dueno = lista.get(i);
            json.append("    {\n");
            json.append("      \"idDueno\": ").append(dueno.getIdDueno()).append(",\n");
            json.append("      \"dni\": \"").append(escapeJson(dueno.getDni())).append("\",\n");
            json.append("      \"nombres\": \"").append(escapeJson(dueno.getNombres())).append("\",\n");
            json.append("      \"apellidos\": \"").append(escapeJson(dueno.getApellidos())).append("\",\n");
            json.append("      \"nombreCompleto\": \"").append(escapeJson(dueno.getNombreCompleto())).append("\",\n");
            json.append("      \"telefono\": \"").append(escapeJson(dueno.getTelefono())).append("\",\n");
            json.append("      \"email\": \"").append(escapeJson(dueno.getEmail())).append("\",\n");
            json.append("      \"direccion\": \"").append(escapeJson(dueno.getDireccion())).append("\"\n");
            json.append("    }").append(i < lista.size() - 1 ? "," : "").append("\n");
        }
        
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Exportar listado de mascotas a JSON
     */
    public static String exportarMascotas(List<BeanMascota> lista) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"metadata\": {\n");
        json.append("    \"titulo\": \"Listado de Mascotas\",\n");
        json.append("    \"empresa\": \"Veterinaria PetSalud\",\n");
        json.append("    \"fechaGeneracion\": \"").append(dateFormat.format(new Date())).append("\",\n");
        json.append("    \"totalRegistros\": ").append(lista.size()).append("\n");
        json.append("  },\n");
        json.append("  \"datos\": [\n");
        
        for (int i = 0; i < lista.size(); i++) {
            BeanMascota mascota = lista.get(i);
            json.append("    {\n");
            json.append("      \"idMascota\": ").append(mascota.getIdMascota()).append(",\n");
            json.append("      \"nombre\": \"").append(escapeJson(mascota.getNombre())).append("\",\n");
            json.append("      \"especie\": \"").append(escapeJson(mascota.getEspecie())).append("\",\n");
            json.append("      \"raza\": \"").append(escapeJson(mascota.getRaza())).append("\",\n");
            json.append("      \"edad\": ").append(mascota.getEdad()).append(",\n");
            json.append("      \"sexo\": \"").append(escapeJson(mascota.getSexo())).append("\",\n");
            json.append("      \"peso\": ").append(mascota.getPeso()).append(",\n");
            json.append("      \"color\": \"").append(escapeJson(mascota.getColor())).append("\",\n");
            json.append("      \"observaciones\": \"").append(escapeJson(mascota.getObservaciones())).append("\",\n");
            json.append("      \"idDueno\": ").append(mascota.getIdDueno()).append(",\n");
            json.append("      \"nombreDueno\": \"").append(escapeJson(mascota.getNombreDueno())).append("\",\n");
            json.append("      \"dniDueno\": \"").append(escapeJson(mascota.getDniDueno())).append("\"\n");
            json.append("    }").append(i < lista.size() - 1 ? "," : "").append("\n");
        }
        
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Exportar listado de órdenes a JSON
     */
    public static String exportarOrdenes(List<BeanOrden> lista) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"metadata\": {\n");
        json.append("    \"titulo\": \"Listado de Órdenes Veterinarias\",\n");
        json.append("    \"empresa\": \"Veterinaria PetSalud\",\n");
        json.append("    \"fechaGeneracion\": \"").append(dateFormat.format(new Date())).append("\",\n");
        json.append("    \"totalRegistros\": ").append(lista.size()).append("\n");
        json.append("  },\n");
        json.append("  \"estadisticas\": {\n");
        long pendientes = lista.stream().filter(o -> "PENDIENTE".equals(o.getEstado())).count();
        long enProceso = lista.stream().filter(o -> "EN_PROCESO".equals(o.getEstado())).count();
        long completadas = lista.stream().filter(o -> "COMPLETADA".equals(o.getEstado())).count();
        json.append("    \"pendientes\": ").append(pendientes).append(",\n");
        json.append("    \"enProceso\": ").append(enProceso).append(",\n");
        json.append("    \"completadas\": ").append(completadas).append("\n");
        json.append("  },\n");
        json.append("  \"datos\": [\n");
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (int i = 0; i < lista.size(); i++) {
            BeanOrden orden = lista.get(i);
            json.append("    {\n");
            json.append("      \"idOrden\": ").append(orden.getIdOrden()).append(",\n");
            json.append("      \"fechaOrden\": \"").append(sdf.format(orden.getFechaOrden())).append("\",\n");
            json.append("      \"tipoExamen\": \"").append(escapeJson(orden.getTipoExamen())).append("\",\n");
            json.append("      \"prioridad\": \"").append(escapeJson(orden.getPrioridad())).append("\",\n");
            json.append("      \"estado\": \"").append(escapeJson(orden.getEstado())).append("\",\n");
            json.append("      \"observaciones\": \"").append(escapeJson(orden.getObservaciones())).append("\",\n");
            json.append("      \"diagnosticoPresuntivo\": \"").append(escapeJson(orden.getDiagnosticoPresuntivo())).append("\",\n");
            json.append("      \"sintomas\": \"").append(escapeJson(orden.getSintomas())).append("\",\n");
            json.append("      \"idMascota\": ").append(orden.getIdMascota()).append(",\n");
            json.append("      \"nombreMascota\": \"").append(escapeJson(orden.getNombreMascota())).append("\",\n");
            json.append("      \"especieMascota\": \"").append(escapeJson(orden.getEspecieMascota())).append("\",\n");
            json.append("      \"idVeterinario\": ").append(orden.getIdVeterinario()).append(",\n");
            json.append("      \"nombreVeterinario\": \"").append(escapeJson(orden.getNombreVeterinario())).append("\",\n");
            json.append("      \"especialidadVeterinario\": \"").append(escapeJson(orden.getEspecialidadVeterinario())).append("\"\n");
            json.append("    }").append(i < lista.size() - 1 ? "," : "").append("\n");
        }
        
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Exportar un solo objeto a JSON (para respuestas AJAX)
     */
    public static String exportarDuenoSimple(BeanDueno dueno) {
        if (dueno == null) {
            return "{\"success\": false, \"message\": \"Dueño no encontrado\"}";
        }
        
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"success\": true,\n");
        json.append("  \"dueno\": {\n");
        json.append("    \"idDueno\": ").append(dueno.getIdDueno()).append(",\n");
        json.append("    \"dni\": \"").append(escapeJson(dueno.getDni())).append("\",\n");
        json.append("    \"nombres\": \"").append(escapeJson(dueno.getNombres())).append("\",\n");
        json.append("    \"apellidos\": \"").append(escapeJson(dueno.getApellidos())).append("\",\n");
        json.append("    \"nombreCompleto\": \"").append(escapeJson(dueno.getNombreCompleto())).append("\",\n");
        json.append("    \"telefono\": \"").append(escapeJson(dueno.getTelefono())).append("\",\n");
        json.append("    \"email\": \"").append(escapeJson(dueno.getEmail())).append("\",\n");
        json.append("    \"direccion\": \"").append(escapeJson(dueno.getDireccion())).append("\"\n");
        json.append("  }\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Exportar lista de mascotas simple (para respuestas AJAX)
     */
    public static String exportarMascotasSimple(List<BeanMascota> lista) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"success\": true,\n");
        json.append("  \"total\": ").append(lista.size()).append(",\n");
        json.append("  \"datos\": [\n");
        
        for (int i = 0; i < lista.size(); i++) {
            BeanMascota mascota = lista.get(i);
            json.append("    {\n");
            json.append("      \"idMascota\": ").append(mascota.getIdMascota()).append(",\n");
            json.append("      \"nombre\": \"").append(escapeJson(mascota.getNombre())).append("\",\n");
            json.append("      \"especie\": \"").append(escapeJson(mascota.getEspecie())).append("\",\n");
            json.append("      \"raza\": \"").append(escapeJson(mascota.getRaza())).append("\",\n");
            json.append("      \"edad\": ").append(mascota.getEdad()).append(",\n");
            json.append("      \"nombreDueno\": \"").append(escapeJson(mascota.getNombreDueno())).append("\"\n");
            json.append("    }").append(i < lista.size() - 1 ? "," : "").append("\n");
        }
        
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Exportar lista de órdenes simple (para respuestas AJAX)
     */
    public static String exportarOrdenesSimple(List<BeanOrden> lista) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"success\": true,\n");
        json.append("  \"total\": ").append(lista.size()).append(",\n");
        json.append("  \"datos\": [\n");
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (int i = 0; i < lista.size(); i++) {
            BeanOrden orden = lista.get(i);
            json.append("    {\n");
            json.append("      \"idOrden\": ").append(orden.getIdOrden()).append(",\n");
            json.append("      \"fechaOrden\": \"").append(sdf.format(orden.getFechaOrden())).append("\",\n");
            json.append("      \"tipoExamen\": \"").append(escapeJson(orden.getTipoExamen())).append("\",\n");
            json.append("      \"estado\": \"").append(escapeJson(orden.getEstado())).append("\",\n");
            json.append("      \"prioridad\": \"").append(escapeJson(orden.getPrioridad())).append("\",\n");
            json.append("      \"nombreMascota\": \"").append(escapeJson(orden.getNombreMascota())).append("\",\n");
            json.append("      \"nombreVeterinario\": \"").append(escapeJson(orden.getNombreVeterinario())).append("\"\n");
            json.append("    }").append(i < lista.size() - 1 ? "," : "").append("\n");
        }
        
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }
    
    /**
     * Crear respuesta de error JSON
     */
    public static String crearErrorJSON(String mensaje) {
        return "{\"success\": false, \"error\": \"" + escapeJson(mensaje) + "\"}";
    }
    
    /**
     * Crear respuesta de éxito JSON
     */
    public static String crearExitoJSON(String mensaje) {
        return "{\"success\": true, \"mensaje\": \"" + escapeJson(mensaje) + "\", \"timestamp\": \"" + dateFormat.format(new Date()) + "\"}";
    }
    
    /**
     * Escapar caracteres especiales para JSON
     */
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}