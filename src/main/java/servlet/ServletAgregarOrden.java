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
 * Servlet para agregar una nueva orden veterinaria
 * Veterinaria PetSalud
 */
@WebServlet("/agregarOrden")
public class ServletAgregarOrden extends HttpServlet {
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
        System.out.println("✅ ServletAgregarOrden inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cargar listas para los combos
        List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
        List<BeanVeterinario> listaVeterinarios = sqlVeterinario.listarActivos();
        
        request.setAttribute("listaMascotas", listaMascotas);
        request.setAttribute("listaVeterinarios", listaVeterinarios);
        
        // Mostrar formulario de registro
        request.getRequestDispatcher("WEB-INF/ordenes/registrarOrden.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros del formulario
            String fechaParam = request.getParameter("fechaOrden");
            String tipoExamen = request.getParameter("tipoExamen");
            String prioridad = request.getParameter("prioridad");
            String estado = request.getParameter("estado");
            String observaciones = request.getParameter("observaciones");
            String diagnosticoPresuntivo = request.getParameter("diagnosticoPresuntivo");
            String sintomas = request.getParameter("sintomas");
            String idMascotaParam = request.getParameter("idMascota");
            String idVeterinarioParam = request.getParameter("idVeterinario");
            
            // Validaciones básicas
            if (tipoExamen == null || tipoExamen.trim().isEmpty()) {
                throw new Exception("El tipo de examen es obligatorio");
            }
            if (idMascotaParam == null || idMascotaParam.trim().isEmpty()) {
                throw new Exception("Debe seleccionar una mascota");
            }
            if (idVeterinarioParam == null || idVeterinarioParam.trim().isEmpty()) {
                throw new Exception("Debe seleccionar un veterinario");
            }
            
            // Conversión de fecha
            Date fechaOrden;
            if (fechaParam != null && !fechaParam.trim().isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                fechaOrden = sdf.parse(fechaParam);
            } else {
                fechaOrden = new Date();
            }
            
            // Conversiones
            int idMascota = Integer.parseInt(idMascotaParam);
            int idVeterinario = Integer.parseInt(idVeterinarioParam);
            
            // Valores por defecto
            if (prioridad == null || prioridad.trim().isEmpty()) {
                prioridad = "NORMAL";
            }
            if (estado == null || estado.trim().isEmpty()) {
                estado = "PENDIENTE";
            }
            
            // Crear bean
            BeanOrden orden = new BeanOrden(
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
            
            // Insertar en la base de datos
            boolean resultado = sqlOrden.agregar(orden);
            
            if (resultado) {
                System.out.println("✅ Orden agregada: " + orden.getTipoExamen());
                response.sendRedirect("listarOrdenes?success=Orden registrada exitosamente");
            } else {
                throw new Exception("No se pudo registrar la orden");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al agregar orden: " + e.getMessage());
            e.printStackTrace();
            
            request.setAttribute("error", e.getMessage());
            
            // Recargar listas
            List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
            List<BeanVeterinario> listaVeterinarios = sqlVeterinario.listarActivos();
            request.setAttribute("listaMascotas", listaMascotas);
            request.setAttribute("listaVeterinarios", listaVeterinarios);
            
            request.getRequestDispatcher("WEB-INF/ordenes/registrarOrden.jsp").forward(request, response);
        }
    }
}