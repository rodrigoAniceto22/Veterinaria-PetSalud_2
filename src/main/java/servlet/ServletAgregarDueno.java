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
 * Servlet para agregar un nuevo dueño
 * Veterinaria PetSalud
 */
@WebServlet("/agregarDueno")
public class ServletAgregarDueno extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletAgregarDueno inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Mostrar formulario de registro
        request.getRequestDispatcher("WEB-INF/duenos/registrarDueno.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configurar encoding UTF-8
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros del formulario
            String dni = request.getParameter("dni");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String telefono = request.getParameter("telefono");
            String email = request.getParameter("email");
            String direccion = request.getParameter("direccion");
            
            // Validaciones básicas
            if (dni == null || dni.trim().isEmpty()) {
                throw new Exception("El DNI es obligatorio");
            }
            if (nombres == null || nombres.trim().isEmpty()) {
                throw new Exception("Los nombres son obligatorios");
            }
            if (apellidos == null || apellidos.trim().isEmpty()) {
                throw new Exception("Los apellidos son obligatorios");
            }
            
            // Validar formato DNI (8 dígitos)
            if (!dni.matches("\\d{8}")) {
                throw new Exception("DNI inválido. Debe contener 8 dígitos");
            }
            
            // Verificar si el DNI ya existe
            if (sqlDueno.existeDNI(dni)) {
                throw new Exception("Ya existe un dueño registrado con el DNI: " + dni);
            }
            
            // Crear bean
            BeanDueno dueno = new BeanDueno(
                dni.trim(),
                nombres.trim(),
                apellidos.trim(),
                telefono != null ? telefono.trim() : null,
                email != null ? email.trim() : null,
                direccion != null ? direccion.trim() : null
            );
            
            // Insertar en la base de datos
            boolean resultado = sqlDueno.agregar(dueno);
            
            if (resultado) {
                System.out.println("✅ Dueño agregado: " + dueno.getNombreCompleto());
                
                // Redirigir a la bandeja con mensaje de éxito
                response.sendRedirect(request.getContextPath() + "/listarDuenos");
            } else {
                throw new Exception("No se pudo registrar el dueño");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al agregar dueño: " + e.getMessage());
            e.printStackTrace();
            
            // Redirigir al formulario con mensaje de error
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("WEB-INF/duenos/registrarDueno.jsp").forward(request, response);
        }
    }
}