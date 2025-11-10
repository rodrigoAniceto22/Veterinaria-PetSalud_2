package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mysql.Sql_Mascota;

/**
 * Servlet para eliminar una mascota
 * Veterinaria PetSalud
 */
@WebServlet("/eliminarMascota")
public class ServletEliminarMascota extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        System.out.println("✅ ServletEliminarMascota inicializado");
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
            
            // Eliminar mascota
            boolean resultado = sqlMascota.eliminar(id);
            
            if (resultado) {
                System.out.println("✅ Mascota eliminada con ID: " + id);
                response.sendRedirect("listarMascotas?success=Mascota eliminada exitosamente");
            } else {
                throw new Exception("No se pudo eliminar la mascota. Puede tener órdenes asociadas.");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al eliminar mascota: " + e.getMessage());
            response.sendRedirect("listarMascotas?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}