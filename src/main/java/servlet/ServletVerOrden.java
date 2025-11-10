package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanOrden;
import mysql.Sql_Orden;

/**
 * Servlet para ver detalles de una orden
 * Veterinaria PetSalud
 */
@WebServlet("/verOrden")
public class ServletVerOrden extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Orden sqlOrden;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlOrden = new Sql_Orden();
        System.out.println("✅ ServletVerOrden inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID de la orden
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                throw new Exception("ID no proporcionado");
            }
            
            int id = Integer.parseInt(idParam);
            
            // Buscar orden
            BeanOrden orden = sqlOrden.buscarPorId(id);
            
            if (orden == null) {
                throw new Exception("Orden no encontrada con ID: " + id);
            }
            
            // Pasar orden a la vista
            request.setAttribute("orden", orden);
            request.getRequestDispatcher("WEB-INF/ordenes/verOrden.jsp").forward(request, response);
            
            System.out.println("✅ Mostrando detalles de la orden: #" + orden.getIdOrden());
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar orden: " + e.getMessage());
            response.sendRedirect("listarOrdenes?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}