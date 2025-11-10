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
 * Servlet para agregar una nueva mascota
 * Veterinaria PetSalud
 */
@WebServlet("/agregarMascota")
public class ServletAgregarMascota extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private Sql_Mascota sqlMascota;
    private Sql_Dueno sqlDueno;
    
    @Override
    public void init() throws ServletException {
        super.init();
        sqlMascota = new Sql_Mascota();
        sqlDueno = new Sql_Dueno();
        System.out.println("✅ ServletAgregarMascota inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cargar lista de dueños para el combo
        List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
        request.setAttribute("listaDuenos", listaDuenos);
        
        // Mostrar formulario de registro
        request.getRequestDispatcher("WEB-INF/mascotas/registrarMascota.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Obtener parámetros del formulario
            String nombre = request.getParameter("nombre");
            String especie = request.getParameter("especie");
            String raza = request.getParameter("raza");
            String edadParam = request.getParameter("edad");
            String sexo = request.getParameter("sexo");
            String pesoParam = request.getParameter("peso");
            String color = request.getParameter("color");
            String observaciones = request.getParameter("observaciones");
            String idDuenoParam = request.getParameter("idDueno");
            
            // Validaciones básicas
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new Exception("El nombre es obligatorio");
            }
            if (especie == null || especie.trim().isEmpty()) {
                throw new Exception("La especie es obligatoria");
            }
            if (idDuenoParam == null || idDuenoParam.trim().isEmpty()) {
                throw new Exception("Debe seleccionar un dueño");
            }
            
            // Conversiones
            int edad = 0;
            if (edadParam != null && !edadParam.trim().isEmpty()) {
                edad = Integer.parseInt(edadParam);
            }
            
            double peso = 0.0;
            if (pesoParam != null && !pesoParam.trim().isEmpty()) {
                peso = Double.parseDouble(pesoParam);
            }
            
            int idDueno = Integer.parseInt(idDuenoParam);
            
            // Buscar el dueño para obtener su DNI
            BeanDueno dueno = sqlDueno.buscarPorId(idDueno);
            if (dueno == null) {
                throw new Exception("Dueño no encontrado con ID: " + idDueno);
            }
            
            // Crear bean con DNI del dueño
            BeanMascota mascota = new BeanMascota();
            mascota.setNombre(nombre.trim());
            mascota.setEspecie(especie.trim());
            mascota.setRaza(raza != null ? raza.trim() : null);
            mascota.setEdad(edad);
            mascota.setSexo(sexo);
            mascota.setPeso(peso);
            mascota.setColor(color != null ? color.trim() : null);
            mascota.setObservaciones(observaciones != null ? observaciones.trim() : null);
            mascota.setDniDueno(dueno.getDni());
            
            // Insertar en la base de datos
            boolean resultado = sqlMascota.agregar(mascota);
            
            if (resultado) {
                System.out.println("✅ Mascota agregada: " + mascota.getNombre());
                response.sendRedirect(request.getContextPath() + "/listarMascotas?success=Mascota registrada exitosamente");
            } else {
                throw new Exception("No se pudo registrar la mascota");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al agregar mascota: " + e.getMessage());
            e.printStackTrace();
            
            request.setAttribute("error", e.getMessage());
            
            // Recargar lista de dueños
            List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
            request.setAttribute("listaDuenos", listaDuenos);
            
            request.getRequestDispatcher("WEB-INF/mascotas/registrarMascota.jsp").forward(request, response);
        }
    }
}