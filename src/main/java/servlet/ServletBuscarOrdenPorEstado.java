package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanOrden;
import export.ExportJSON;
import mysql.Sql_Orden;

/**
 * AJAX 3: Buscar Órdenes por Estado
 * Servlet que responde con JSON para búsquedas AJAX
 * Veterinaria PetSalud
 * 
 * URL: /buscarOrdenPorEstado
 * Parámetro: estado (String) - PENDIENTE, EN_PROCESO, COMPLETADA
 * Respuesta: JSON con lista de órdenes encontradas
 */
@WebServlet("/buscarOrdenPorEstado")
public class ServletBuscarOrdenPorEstado extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Orden sqlOrden;
    
    // Estados válidos
    private static final String[] ESTADOS_VALIDOS = {
        "PENDIENTE", 
        "EN_PROCESO", 
        "COMPLETADA", 
        "CANCELADA"
    };
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlOrden = new Sql_Orden();
        System.out.println("✅ Servlet AJAX 3 inicializado: Buscar Orden por Estado");
    }
    
    /**
     * Maneja peticiones GET (búsqueda AJAX)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configurar respuesta JSON con UTF-8
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // Deshabilitar caché para AJAX
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        
        PrintWriter out = response.getWriter();
        
        try {
            // Obtener parámetro estado
            String estado = request.getParameter("estado");
            
            // Validación básica
            if (estado == null || estado.trim().isEmpty()) {
                String errorJson = ExportJSON.crearErrorJSON("El estado es obligatorio");
                out.print(errorJson);
                return;
            }
            
            // Limpiar y convertir a mayúsculas
            estado = estado.trim().toUpperCase();
            
            // Validar que el estado sea válido
            if (!esEstadoValido(estado)) {
                String estadosPermitidos = String.join(", ", ESTADOS_VALIDOS);
                String errorJson = ExportJSON.crearErrorJSON(
                    "Estado inválido. Estados permitidos: " + estadosPermitidos
                );
                out.print(errorJson);
                return;
            }
            
            // Buscar órdenes en la base de datos
            List<BeanOrden> ordenes = sqlOrden.buscarPorEstado(estado);
            
            // Generar respuesta JSON
            String jsonResponse = ExportJSON.exportarOrdenesSimple(ordenes);
            out.print(jsonResponse);
            
            // Log para debugging
            System.out.println("✅ Búsqueda realizada: Estado '" + estado + "' - " + ordenes.size() + " orden(es)");
            
            if (ordenes.isEmpty()) {
                System.out.println("⚠️ No se encontraron órdenes con estado: " + estado);
            } else {
                for (BeanOrden o : ordenes) {
                    System.out.println("   - Orden #" + o.getIdOrden() + 
                                     " | " + o.getTipoExamen() + 
                                     " | Mascota: " + o.getNombreMascota() + 
                                     " | Prioridad: " + o.getPrioridad());
                }
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletBuscarOrdenPorEstado");
            e.printStackTrace();
            
            String errorJson = ExportJSON.crearErrorJSON("Error interno del servidor: " + e.getMessage());
            out.print(errorJson);
            
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        } finally {
            out.flush();
            out.close();
        }
    }
    
    /**
     * Validar si el estado es válido
     */
    private boolean esEstadoValido(String estado) {
        for (String estadoValido : ESTADOS_VALIDOS) {
            if (estadoValido.equals(estado)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Maneja peticiones POST (redirige a doGet para AJAX)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public String getServletInfo() {
        return "AJAX 3: Búsqueda de órdenes por estado - Veterinaria PetSalud";
    }
}