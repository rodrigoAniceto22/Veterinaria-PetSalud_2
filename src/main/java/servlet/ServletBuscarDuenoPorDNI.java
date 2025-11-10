package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanDueno;
import export.ExportJSON;
import mysql.Sql_Dueno;

/**
 * AJAX 1: Buscar Dueño por DNI
 * Servlet que responde con JSON para búsquedas AJAX
 * Veterinaria PetSalud
 * 
 * URL: /buscarDuenoPorDNI
 * Parámetro: dni (String)
 * Respuesta: JSON con datos del dueño o error
 */
@WebServlet("/buscarDuenoPorDNI")
public class ServletBuscarDuenoPorDNI extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ Servlet AJAX 1 inicializado: Buscar Dueño por DNI");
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
            // Obtener parámetro DNI
            String dni = request.getParameter("dni");
            
            // Validación básica
            if (dni == null || dni.trim().isEmpty()) {
                String errorJson = ExportJSON.crearErrorJSON("El DNI es obligatorio");
                out.print(errorJson);
                return;
            }
            
            // Limpiar DNI (quitar espacios)
            dni = dni.trim();
            
            // Validar formato DNI (8 dígitos)
            if (!dni.matches("\\d{8}")) {
                String errorJson = ExportJSON.crearErrorJSON("DNI inválido. Debe contener 8 dígitos");
                out.print(errorJson);
                return;
            }
            
            // Buscar dueño en la base de datos
            BeanDueno dueno = sqlDueno.buscarPorDNI(dni);
            
            // Generar respuesta JSON
            String jsonResponse = ExportJSON.exportarDuenoSimple(dueno);
            out.print(jsonResponse);
            
            // Log para debugging
            if (dueno != null) {
                System.out.println("✅ Dueño encontrado: " + dueno.getNombreCompleto() + " (DNI: " + dni + ")");
            } else {
                System.out.println("⚠️ No se encontró dueño con DNI: " + dni);
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletBuscarDuenoPorDNI");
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
     * Maneja peticiones POST (redirige a doGet para AJAX)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public String getServletInfo() {
        return "AJAX 1: Búsqueda de dueño por DNI - Veterinaria PetSalud";
    }
}