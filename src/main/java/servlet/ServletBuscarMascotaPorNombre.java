package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanMascota;
import export.ExportJSON;
import mysql.Sql_Mascota;

/**
 * AJAX 2: Buscar Mascotas por Nombre
 * Servlet que responde con JSON para búsquedas AJAX
 * Veterinaria PetSalud
 * 
 * URL: /buscarMascotaPorNombre
 * Parámetro: nombre (String) - búsqueda parcial
 * Respuesta: JSON con lista de mascotas encontradas
 */
@WebServlet("/buscarMascotaPorNombre")
public class ServletBuscarMascotaPorNombre extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        System.out.println("✅ Servlet AJAX 2 inicializado: Buscar Mascota por Nombre");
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
            // Obtener parámetro nombre
            String nombre = request.getParameter("nombre");
            
            // Validación básica
            if (nombre == null || nombre.trim().isEmpty()) {
                String errorJson = ExportJSON.crearErrorJSON("El nombre es obligatorio");
                out.print(errorJson);
                return;
            }
            
            // Limpiar nombre
            nombre = nombre.trim();
            
            // Validar longitud mínima (al menos 2 caracteres)
            if (nombre.length() < 2) {
                String errorJson = ExportJSON.crearErrorJSON("El nombre debe tener al menos 2 caracteres");
                out.print(errorJson);
                return;
            }
            
            // Buscar mascotas en la base de datos (búsqueda parcial con LIKE)
            List<BeanMascota> mascotas = sqlMascota.buscarPorNombre(nombre);
            
            // Generar respuesta JSON
            String jsonResponse = ExportJSON.exportarMascotasSimple(mascotas);
            out.print(jsonResponse);
            
            // Log para debugging
            System.out.println("✅ Búsqueda realizada: '" + nombre + "' - " + mascotas.size() + " resultado(s)");
            
            if (mascotas.isEmpty()) {
                System.out.println("⚠️ No se encontraron mascotas con nombre: " + nombre);
            } else {
                for (BeanMascota m : mascotas) {
                    System.out.println("   - " + m.getNombre() + " (" + m.getEspecie() + ") - Dueño: " + m.getNombreDueno());
                }
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletBuscarMascotaPorNombre");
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
        return "AJAX 2: Búsqueda de mascotas por nombre - Veterinaria PetSalud";
    }
}