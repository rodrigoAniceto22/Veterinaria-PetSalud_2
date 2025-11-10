package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mysql.Sql_Dueno;

/**
 * Servlet para eliminar un dueño
 * Veterinaria PetSalud
 */
@WebServlet("/eliminarDueno")
public class ServletEliminarDueno extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletEliminarDueno inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Obtener ID
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                throw new Exception("ID no proporcionado");
            }
            
            int id = Integer.parseInt(idParam);
            
            // Eliminar dueño
            boolean resultado = sqlDueno.eliminar(id);
            
            if (resultado) {
                System.out.println("✅ Dueño eliminado con ID: " + id);
                response.sendRedirect(request.getContextPath() + "/listarDuenos");
            } else {
                throw new Exception("No se pudo eliminar el dueño. Puede tener mascotas asociadas.");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al eliminar dueño: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/listarDuenos?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}