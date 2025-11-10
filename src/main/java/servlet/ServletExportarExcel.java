package servlet;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;
import export.ExportExcel;
import mysql.Sql_Dueno;
import mysql.Sql_Mascota;
import mysql.Sql_Orden;

/**
 * Servlet para exportar datos a Excel
 * Veterinaria PetSalud
 */
@WebServlet("/exportarExcel")
public class ServletExportarExcel extends HttpServlet {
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
        System.out.println("✅ ServletExportarExcel inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Obtener parámetro del tipo de exportación
        String tipo = request.getParameter("tipo");
        
        if (tipo == null || tipo.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parámetro 'tipo' no proporcionado");
            return;
        }
        try {
    String csvContent = null;
    String nombreArchivo = null;
    
    switch (tipo.toLowerCase()) {
        case "duenos":
            List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
            csvContent = ExportExcel.exportarDuenos(listaDuenos);
            nombreArchivo = "Duenos_" + System.currentTimeMillis() + ".csv";
            System.out.println("✅ Exportando " + listaDuenos.size() + " dueños a CSV");
            break;
            
        case "mascotas":
            List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
            csvContent = ExportExcel.exportarMascotas(listaMascotas);
            nombreArchivo = "Mascotas_" + System.currentTimeMillis() + ".csv";
            System.out.println("✅ Exportando " + listaMascotas.size() + " mascotas a CSV");
            break;
            
        case "ordenes":
            String estadoFiltro = request.getParameter("estado");
            List<BeanOrden> listaOrdenes;
            
            if (estadoFiltro != null && !estadoFiltro.isEmpty() && !estadoFiltro.equals("TODOS")) {
                listaOrdenes = sqlOrden.buscarPorEstado(estadoFiltro);
                nombreArchivo = "Ordenes_" + estadoFiltro + "_" + System.currentTimeMillis() + ".csv";
            } else {
                listaOrdenes = sqlOrden.listarTodas();
                nombreArchivo = "Ordenes_" + System.currentTimeMillis() + ".csv";
            }
            
            csvContent = ExportExcel.exportarOrdenes(listaOrdenes);
            System.out.println("✅ Exportando " + listaOrdenes.size() + " órdenes a CSV");
            break;
            
        default:
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Tipo de exportación no válido: " + tipo);
            return;
    }
    
    // Configurar respuesta para CSV
    response.setContentType("text/csv;charset=UTF-8");
    response.setCharacterEncoding("UTF-8");
    response.setHeader("Content-Disposition", "attachment; filename=\"" + nombreArchivo + "\"");
    
    // Escribir el CSV en la respuesta
    response.getWriter().write(csvContent);
    response.getWriter().flush();
    
    System.out.println("✅ CSV generado exitosamente: " + nombreArchivo);
        } catch (Exception e) {
            System.err.println("❌ Error al exportar Excel");
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al generar Excel: " + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}