package servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanMascota;
import mysql.Sql_Mascota;

/**
 * Servlet para listar todas las mascotas
 * Veterinaria PetSalud
 */
@WebServlet("/listarMascotas")
public class ServletListarMascotas extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        System.out.println("✅ ServletListarMascotas inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener lista de mascotas
            List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
            
            // Pasar lista a la vista JSP
            request.setAttribute("listaMascotas", listaMascotas);
            request.setAttribute("totalMascotas", listaMascotas.size());
            
            // Forward a la bandeja
            request.getRequestDispatcher("WEB-INF/mascotas/bandejaMascotas.jsp").forward(request, response);
            
            System.out.println("✅ Listado de mascotas cargado: " + listaMascotas.size() + " registro(s)");
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletListarMascotas");
            e.printStackTrace();
            
            request.setAttribute("error", "Error al cargar las mascotas: " + e.getMessage());
            request.getRequestDispatcher("WEB-INF/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}