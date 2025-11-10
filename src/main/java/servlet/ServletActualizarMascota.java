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
import mysql.Sql_Dueno;
import mysql.Sql_Mascota;

/**
 * Servlet para actualizar una mascota existente
 * Veterinaria PetSalud
 */
@WebServlet("/actualizarMascota")
public class ServletActualizarMascota extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletActualizarMascota inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Obtener ID de la mascota a editar
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.trim().isEmpty()) {
                throw new Exception("ID no proporcionado");
            }
            
            int id = Integer.parseInt(idParam);
            
            // Buscar mascota
            BeanMascota mascota = sqlMascota.buscarPorId(id);
            
            if (mascota == null) {
                throw new Exception("Mascota no encontrada con ID: " + id);
            }
            
            // Cargar lista de dueños para el combo
            List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
            
            // Pasar datos a la vista
            request.setAttribute("mascota", mascota);
            request.setAttribute("listaDuenos", listaDuenos);
            request.getRequestDispatcher("WEB-INF/mascotas/actualizarMascota.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.err.println("❌ Error al cargar mascota: " + e.getMessage());
            response.sendRedirect("listarMascotas?error=" + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros
            int idMascota = Integer.parseInt(request.getParameter("idMascota"));
            String nombre = request.getParameter("nombre");
            String especie = request.getParameter("especie");
            String raza = request.getParameter("raza");
            int edad = Integer.parseInt(request.getParameter("edad"));
            String sexo = request.getParameter("sexo");
            double peso = Double.parseDouble(request.getParameter("peso"));
            String color = request.getParameter("color");
            String observaciones = request.getParameter("observaciones");
            int idDueno = Integer.parseInt(request.getParameter("idDueno"));
            
            // Validaciones
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new Exception("El nombre es obligatorio");
            }
            if (especie == null || especie.trim().isEmpty()) {
                throw new Exception("La especie es obligatoria");
            }
            
            // Crear bean actualizado
            BeanMascota mascota = new BeanMascota(
                idMascota,
                nombre.trim(),
                especie.trim(),
                raza != null ? raza.trim() : null,
                edad,
                sexo,
                peso,
                color != null ? color.trim() : null,
                observaciones != null ? observaciones.trim() : null,
                idDueno
            );
            
            // Actualizar en la base de datos
            boolean resultado = sqlMascota.actualizar(mascota);
            
            if (resultado) {
                System.out.println("✅ Mascota actualizada: " + mascota.getNombre());
                response.sendRedirect("listarMascotas?success=Mascota actualizada exitosamente");
            } else {
                throw new Exception("No se pudo actualizar la mascota");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al actualizar mascota: " + e.getMessage());
            e.printStackTrace();
            
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("WEB-INF/mascotas/actualizarMascota.jsp").forward(request, response);
        }
    }
}