package servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanOrden;
import mysql.Sql_Orden;

/**
 * Servlet para listar todas las órdenes veterinarias
 * Veterinaria PetSalud
 */
@WebServlet("/listarOrdenes")
public class ServletListarOrdenes extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Orden sqlOrden;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlOrden = new Sql_Orden();
        System.out.println("✅ ServletListarOrdenes inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener lista de órdenes
            List<BeanOrden> listaOrdenes = sqlOrden.listarTodas();
            
            // Calcular estadísticas
            long pendientes = listaOrdenes.stream().filter(o -> "Pendiente".equals(o.getEstado())).count();
            long enProceso = listaOrdenes.stream().filter(o -> "En Proceso".equals(o.getEstado())).count();
            long completadas = listaOrdenes.stream().filter(o -> "Completado".equals(o.getEstado())).count();
            
            // Pasar datos a la vista JSP
            request.setAttribute("listaOrdenes", listaOrdenes);
            request.setAttribute("totalOrdenes", listaOrdenes.size());
            request.setAttribute("pendientes", pendientes);
            request.setAttribute("enProceso", enProceso);
            request.setAttribute("completadas", completadas);
            
            // Forward a la bandeja
            request.getRequestDispatcher("WEB-INF/ordenes/bandejaOrdenes.jsp").forward(request, response);
            
            System.out.println("✅ Listado de órdenes cargado: " + listaOrdenes.size() + " registro(s)");
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletListarOrdenes");
            e.printStackTrace();
            
            request.setAttribute("error", "Error al cargar las órdenes: " + e.getMessage());
            request.getRequestDispatcher("WEB-INF/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}