package servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanDueno;
import mysql.Sql_Dueno;

/**
 * Servlet para listar todos los dueños
 * Veterinaria PetSalud
 */
@WebServlet("/listarDuenos")
public class ServletListarDuenos extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletListarDuenos inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener lista de dueños
            List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
            
            // Pasar lista a la vista JSP
            request.setAttribute("listaDuenos", listaDuenos);
            request.setAttribute("totalDuenos", listaDuenos.size());
            
            // Forward a la bandeja
            request.getRequestDispatcher("WEB-INF/duenos/bandejaDuenos.jsp").forward(request, response);
            
            System.out.println("✅ Listado de dueños cargado: " + listaDuenos.size() + " registro(s)");
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletListarDuenos");
            e.printStackTrace();
            
            // En lugar de redirigir a error.jsp, mostrar el error en la misma bandeja
            request.setAttribute("listaDuenos", new java.util.ArrayList<BeanDueno>());
            request.setAttribute("totalDuenos", 0);
            request.setAttribute("error", "Error al cargar los dueños: " + e.getMessage());
            request.getRequestDispatcher("WEB-INF/duenos/bandejaDuenos.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}