package servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;
import mysql.Sql_Dueno;
import mysql.Sql_Mascota;
import mysql.Sql_Orden;

/**
 * Servlet para mostrar la página de reportes
 * Veterinaria PetSalud
 */
@WebServlet("/reportes")
public class ServletReportes extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    private Sql_Mascota sqlMascota;
    private Sql_Orden sqlOrden;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        sqlMascota = new Sql_Mascota();
        sqlOrden = new Sql_Orden();
        System.out.println("✅ ServletReportes inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener estadísticas generales
            List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
            List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
            List<BeanOrden> listaOrdenes = sqlOrden.listarTodas();
            
            // Estadísticas de dueños
            request.setAttribute("totalDuenos", listaDuenos.size());
            
            // Estadísticas de mascotas
            request.setAttribute("totalMascotas", listaMascotas.size());
            long perros = listaMascotas.stream().filter(m -> "Perro".equalsIgnoreCase(m.getEspecie())).count();
            long gatos = listaMascotas.stream().filter(m -> "Gato".equalsIgnoreCase(m.getEspecie())).count();
            request.setAttribute("totalPerros", perros);
            request.setAttribute("totalGatos", gatos);
            
            // Estadísticas de órdenes
            request.setAttribute("totalOrdenes", listaOrdenes.size());
            long pendientes = listaOrdenes.stream().filter(o -> "Pendiente".equals(o.getEstado())).count();
            long enProceso = listaOrdenes.stream().filter(o -> "En Proceso".equals(o.getEstado())).count();
            long completadas = listaOrdenes.stream().filter(o -> "Completado".equals(o.getEstado())).count();
            long canceladas = listaOrdenes.stream().filter(o -> "Cancelado".equals(o.getEstado())).count();
            
            request.setAttribute("ordenesPendientes", pendientes);
            request.setAttribute("ordenesEnProceso", enProceso);
            request.setAttribute("ordenesCompletadas", completadas);
            request.setAttribute("ordenesCanceladas", canceladas);
            
            // Forward a la página de reportes
            request.getRequestDispatcher("WEB-INF/reportes/reportes.jsp").forward(request, response);
            
            System.out.println("✅ Página de reportes cargada");
            
        } catch (Exception e) {
            System.err.println("❌ Error en ServletReportes");
            e.printStackTrace();
            
            request.setAttribute("error", "Error al cargar reportes: " + e.getMessage());
            request.getRequestDispatcher("WEB-INF/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}