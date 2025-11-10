package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanMascota;
import mysql.Sql_Mascota;

/**
 * Servlet para ver detalles de una mascota
 * Veterinaria PetSalud
 */
@WebServlet("/verMascota")
public class ServletVerMascota extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        System.out.println("✅ ServletVerMascota inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID de la mascota
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                throw new Exception("ID no proporcionado");
            }
            
            int id = Integer.parseInt(idParam);
            
            // Buscar mascota
            BeanMascota mascota = sqlMascota.buscarPorId(id);
            
            if (mascota == null) {
                throw new Exception("Mascota no encontrada con ID: " + id);
            }
            
            // Pasar mascota a la vista
            request.setAttribute("mascota", mascota);
            request.getRequestDispatcher("WEB-INF/mascotas/verMascota.jsp").forward(request, response);
            
            System.out.println("✅ Mostrando detalles de la mascota: " + mascota.getNombre());
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar mascota: " + e.getMessage());
            response.sendRedirect("listarMascotas?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}