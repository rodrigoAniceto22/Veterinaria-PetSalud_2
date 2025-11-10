package servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanMascota;
import bean.BeanOrden;
import bean.BeanVeterinario;
import mysql.Sql_Mascota;
import mysql.Sql_Orden;
import mysql.Sql_Veterinario;

/**
 * Servlet para actualizar una orden veterinaria existente
 * Veterinaria PetSalud
 */
@WebServlet("/actualizarOrden")
public class ServletActualizarOrden extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Orden sqlOrden;
    private Sql_Mascota sqlMascota;
    private Sql_Veterinario sqlVeterinario;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlOrden = new Sql_Orden();
        sqlMascota = new Sql_Mascota();
        sqlVeterinario = new Sql_Veterinario();
        System.out.println("✅ ServletActualizarOrden inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID de la orden a editar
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
            
            // Cargar listas para los combos
            List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
            List<BeanVeterinario> listaVeterinarios = sqlVeterinario.listarActivos();
            
            // Pasar datos a la vista
            request.setAttribute("orden", orden);
            request.setAttribute("listaMascotas", listaMascotas);
            request.setAttribute("listaVeterinarios", listaVeterinarios);
            request.getRequestDispatcher("WEB-INF/ordenes/actualizarOrden.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar orden: " + e.getMessage());
            response.sendRedirect("listarOrdenes?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros
            int idOrden = Integer.parseInt(request.getParameter("idOrden"));
            String fechaParam = request.getParameter("fechaOrden");
            String tipoExamen = request.getParameter("tipoExamen");
            String prioridad = request.getParameter("prioridad");
            String estado = request.getParameter("estado");
            String observaciones = request.getParameter("observaciones");
            String diagnosticoPresuntivo = request.getParameter("diagnosticoPresuntivo");
            String sintomas = request.getParameter("sintomas");
            int idMascota = Integer.parseInt(request.getParameter("idMascota"));
            int idVeterinario = Integer.parseInt(request.getParameter("idVeterinario"));
            
            // Validaciones
            if (tipoExamen == null || tipoExamen.trim().isEmpty()) {
                throw new Exception("El tipo de examen es obligatorio");
            }
            
            // Conversión de fecha
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date fechaOrden = sdf.parse(fechaParam);
            
            // Crear bean actualizado
            BeanOrden orden = new BeanOrden(
                idOrden,
                fechaOrden,
                tipoExamen.trim(),
                prioridad.trim(),
                estado.trim(),
                observaciones != null ? observaciones.trim() : null,
                diagnosticoPresuntivo != null ? diagnosticoPresuntivo.trim() : null,
                sintomas != null ? sintomas.trim() : null,
                idMascota,
                idVeterinario
            );
            
            // Actualizar en la base de datos
            boolean resultado = sqlOrden.actualizar(orden);
            
            if (resultado) {
                System.out.println("✅ Orden actualizada: #" + orden.getIdOrden());
                response.sendRedirect("listarOrdenes?success=Orden actualizada exitosamente");
            } else {
                throw new Exception("No se pudo actualizar la orden");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al actualizar orden: " + e.getMessage());
            e.printStackTrace();
            
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("WEB-INF/ordenes/actualizarOrden.jsp").forward(request, response);
        }
    }
}