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
 * Servlet para actualizar un dueño existente
 * Veterinaria PetSalud
 */
@WebServlet("/actualizarDueno")
public class ServletActualizarDueno extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletActualizarDueno inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID del dueño a editar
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
            request.getRequestDispatcher("WEB-INF/duenos/actualizarDueno.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar dueño: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/listarDuenos?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros
            int idDueno = Integer.parseInt(request.getParameter("idDueno"));
            String dni = request.getParameter("dni");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String telefono = request.getParameter("telefono");
            String email = request.getParameter("email");
            String direccion = request.getParameter("direccion");
            
            // Validaciones
            if (dni == null || dni.trim().isEmpty()) {
                throw new Exception("El DNI es obligatorio");
            }
            if (nombres == null || nombres.trim().isEmpty()) {
                throw new Exception("Los nombres son obligatorios");
            }
            if (apellidos == null || apellidos.trim().isEmpty()) {
                throw new Exception("Los apellidos son obligatorios");
            }
            
            // Crear bean actualizado
            BeanDueno dueno = new BeanDueno(
                idDueno,
                dni.trim(),
                nombres.trim(),
                apellidos.trim(),
                telefono != null ? telefono.trim() : null,
                email != null ? email.trim() : null,
                direccion != null ? direccion.trim() : null
            );
            
            // Actualizar en la base de datos
            boolean resultado = sqlDueno.actualizar(dueno);
            
            if (resultado) {
                System.out.println("✅ Dueño actualizado: " + dueno.getNombreCompleto());
                response.sendRedirect(request.getContextPath() + "/listarDuenos");
            } else {
                throw new Exception("No se pudo actualizar el dueño");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al actualizar dueño: " + e.getMessage());
            e.printStackTrace();
            
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("WEB-INF/duenos/actualizarDueno.jsp").forward(request, response);
        }
    }
}