package export;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;

/**
 * Exportación a HTML (para imprimir como PDF desde el navegador)
 * Veterinaria PetSalud - Sin librerías externas
 */
public class ExportPDF {
    
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private static final SimpleDateFormat dateFormatSimple = new SimpleDateFormat("dd/MM/yyyy");
    
    /**
     * Exportar listado de dueños a HTML
     */
    public static String exportarDuenos(List<BeanDueno> lista) {
        StringBuilder html = new StringBuilder();
        
        html.append(crearEncabezadoHTML("LISTADO DE DUEÑOS"));
        html.append("<table>\n");
        html.append("<thead>\n<tr>\n");
        html.append("<th>DNI</th>\n<th>Nombres</th>\n<th>Apellidos</th>\n");
        html.append("<th>Teléfono</th>\n<th>Email</th>\n<th>Dirección</th>\n");
        html.append("</tr>\n</thead>\n<tbody>\n");
        
        for (BeanDueno dueno : lista) {
            html.append("<tr>\n");
            html.append("<td>").append(escapeHtml(dueno.getDni())).append("</td>\n");
            html.append("<td>").append(escapeHtml(dueno.getNombres())).append("</td>\n");
            html.append("<td>").append(escapeHtml(dueno.getApellidos())).append("</td>\n");
            html.append("<td>").append(escapeHtml(dueno.getTelefono())).append("</td>\n");
            html.append("<td>").append(escapeHtml(dueno.getEmail() != null ? dueno.getEmail() : "-")).append("</td>\n");
            html.append("<td>").append(escapeHtml(dueno.getDireccion() != null ? dueno.getDireccion() : "-")).append("</td>\n");
            html.append("</tr>\n");
        }
        
        html.append("</tbody>\n</table>\n");
        html.append(crearPieHTML(lista.size()));
        html.append("</body>\n</html>");
        
        return html.toString();
    }
    
    /**
     * Exportar listado de mascotas a HTML
     */
    public static String exportarMascotas(List<BeanMascota> lista) {
        StringBuilder html = new StringBuilder();
        
        html.append(crearEncabezadoHTML("LISTADO DE MASCOTAS"));
        html.append("<table>\n");
        html.append("<thead>\n<tr>\n");
        html.append("<th>Nombre</th>\n<th>Especie</th>\n<th>Raza</th>\n<th>Edad</th>\n");
        html.append("<th>Sexo</th>\n<th>Peso (kg)</th>\n<th>Color</th>\n<th>Dueño</th>\n");
        html.append("</tr>\n</thead>\n<tbody>\n");
        
        for (BeanMascota mascota : lista) {
            html.append("<tr>\n");
            html.append("<td>").append(escapeHtml(mascota.getNombre())).append("</td>\n");
            html.append("<td>").append(escapeHtml(mascota.getEspecie())).append("</td>\n");
            html.append("<td>").append(escapeHtml(mascota.getRaza() != null ? mascota.getRaza() : "-")).append("</td>\n");
            html.append("<td>").append(mascota.getEdad()).append("</td>\n");
            html.append("<td>").append(escapeHtml(mascota.getSexo() != null ? mascota.getSexo() : "-")).append("</td>\n");
            html.append("<td>").append(mascota.getPeso()).append("</td>\n");
            html.append("<td>").append(escapeHtml(mascota.getColor() != null ? mascota.getColor() : "-")).append("</td>\n");
            html.append("<td>").append(escapeHtml(mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "-")).append("</td>\n");
            html.append("</tr>\n");
        }
        
        html.append("</tbody>\n</table>\n");
        html.append(crearPieHTML(lista.size()));
        html.append("</body>\n</html>");
        
        return html.toString();
    }
    
    /**
     * Exportar listado de órdenes a HTML
     */
    public static String exportarOrdenes(List<BeanOrden> lista) {
        StringBuilder html = new StringBuilder();
        
        html.append(crearEncabezadoHTML("LISTADO DE ÓRDENES VETERINARIAS"));
        html.append("<table>\n");
        html.append("<thead>\n<tr>\n");
        html.append("<th>ID</th>\n<th>Fecha</th>\n<th>Tipo Examen</th>\n<th>Mascota</th>\n");
        html.append("<th>Prioridad</th>\n<th>Estado</th>\n<th>Veterinario</th>\n");
        html.append("</tr>\n</thead>\n<tbody>\n");
        
        for (BeanOrden orden : lista) {
            html.append("<tr>\n");
            html.append("<td>").append(orden.getIdOrden()).append("</td>\n");
            html.append("<td>").append(dateFormatSimple.format(orden.getFechaOrden())).append("</td>\n");
            html.append("<td>").append(escapeHtml(orden.getTipoExamen())).append("</td>\n");
            html.append("<td>").append(escapeHtml(orden.getNombreMascota() != null ? orden.getNombreMascota() : "-")).append("</td>\n");
            html.append("<td>").append(escapeHtml(orden.getPrioridad())).append("</td>\n");
            html.append("<td>").append(escapeHtml(orden.getEstado())).append("</td>\n");
            html.append("<td>").append(escapeHtml(orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "-")).append("</td>\n");
            html.append("</tr>\n");
        }
        
        html.append("</tbody>\n</table>\n");
        html.append(crearPieHTML(lista.size()));
        html.append("</body>\n</html>");
        
        return html.toString();
    }
    
    /**
     * Crear encabezado HTML con estilos
     */
    private static String crearEncabezadoHTML(String titulo) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n<html>\n<head>\n");
        html.append("<meta charset='UTF-8'>\n");
        html.append("<title>").append(titulo).append("</title>\n");
        html.append("<style>\n");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; }\n");
        html.append("h1 { color: #0066cc; text-align: center; }\n");
        html.append("h2 { color: #333; text-align: center; margin-top: 5px; }\n");
        html.append(".fecha { text-align: center; color: #666; margin-bottom: 20px; }\n");
        html.append("table { width: 100%; border-collapse: collapse; margin: 20px 0; }\n");
        html.append("th { background-color: #0066cc; color: white; padding: 10px; text-align: left; }\n");
        html.append("td { border: 1px solid #ddd; padding: 8px; }\n");
        html.append("tr:nth-child(even) { background-color: #f2f2f2; }\n");
        html.append(".footer { text-align: right; margin-top: 20px; font-weight: bold; }\n");
        html.append(".info { text-align: center; margin-top: 10px; color: #666; }\n");
        html.append("@media print { body { margin: 10px; } }\n");
        html.append("</style>\n");
        html.append("</head>\n<body>\n");
        html.append("<h1>VETERINARIA PETSALUD</h1>\n");
        html.append("<h2>").append(titulo).append("</h2>\n");
        html.append("<p class='fecha'>Fecha de generación: ").append(dateFormat.format(new Date())).append("</p>\n");
        return html.toString();
    }
    
    /**
     * Crear pie de página HTML
     */
    private static String crearPieHTML(int totalRegistros) {
        StringBuilder html = new StringBuilder();
        html.append("<p class='footer'>Total de registros: ").append(totalRegistros).append("</p>\n");
        html.append("<p class='info'>Documento generado por Sistema PetSalud</p>\n");
        html.append("<script>window.onload = function() { window.print(); }</script>\n");
        return html.toString();
    }
    
    /**
     * Escapar caracteres HTML
     */
    private static String escapeHtml(String str) {
        if (str == null) return "";
        return str.replace("&", "&amp;")
                  .replace("<", "&lt;")
                  .replace(">", "&gt;")
                  .replace("\"", "&quot;");
    }
}