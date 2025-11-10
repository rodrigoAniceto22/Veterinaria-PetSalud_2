package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanDueno;
import mysql.Sql_Dueno;

/**
 * Servlet para ver detalles de un dueño
 * Veterinaria PetSalud
 */
@WebServlet("/verDueno")
public class ServletVerDueno extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletVerDueno inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID del dueño
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                throw new Exception("ID no proporcionado");
            }
            
            int id = Integer.parseInt(idParam);
            
            // Buscar dueño
            BeanDueno dueno = sqlDueno.buscarPorId(id);
            
            if (dueno == null) {
                throw new Exception("Dueño no encontrado con ID: " + id);
            }
            
            // Pasar dueño a la vista
            request.setAttribute("dueno", dueno);
            request.getRequestDispatcher("WEB-INF/duenos/verDueno.jsp").forward(request, response);
            
            System.out.println("✅ Mostrando detalles del dueño: " + dueno.getNombreCompleto());
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar dueño: " + e.getMessage());
            response.sendRedirect("listarDuenos?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}