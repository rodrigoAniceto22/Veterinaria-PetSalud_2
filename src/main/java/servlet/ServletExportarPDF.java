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
import export.ExportPDF;
import mysql.Sql_Dueno;
import mysql.Sql_Mascota;
import mysql.Sql_Orden;

/**
 * Servlet para exportar datos a PDF
 * Veterinaria PetSalud
 */
@WebServlet("/exportarPDF")
public class ServletExportarPDF extends HttpServlet {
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
        System.out.println("✅ ServletExportarPDF inicializado");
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
            String htmlContent = null;
            String nombreArchivo = null;
            
            switch (tipo.toLowerCase()) {
                case "duenos":
                    List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
                    htmlContent = ExportPDF.exportarDuenos(listaDuenos);
                    nombreArchivo = "Duenos_" + System.currentTimeMillis() + ".html";
                    System.out.println("✅ Exportando " + listaDuenos.size() + " dueños a HTML/PDF");
                    break;
                    
                case "mascotas":
                    List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
                    htmlContent = ExportPDF.exportarMascotas(listaMascotas);
                    nombreArchivo = "Mascotas_" + System.currentTimeMillis() + ".html";
                    System.out.println("✅ Exportando " + listaMascotas.size() + " mascotas a HTML/PDF");
                    break;
                    
                case "ordenes":
                    String estadoFiltro = request.getParameter("estado");
                    List<BeanOrden> listaOrdenes;
                    
                    if (estadoFiltro != null && !estadoFiltro.isEmpty() && !estadoFiltro.equals("TODOS")) {
                        listaOrdenes = sqlOrden.buscarPorEstado(estadoFiltro);
                        nombreArchivo = "Ordenes_" + estadoFiltro + "_" + System.currentTimeMillis() + ".html";
                    } else {
                        listaOrdenes = sqlOrden.listarTodas();
                        nombreArchivo = "Ordenes_" + System.currentTimeMillis() + ".html";
                    }
                    
                    htmlContent = ExportPDF.exportarOrdenes(listaOrdenes);
                    System.out.println("✅ Exportando " + listaOrdenes.size() + " órdenes a HTML/PDF");
                    break;
                    
                default:
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Tipo de exportación no válido: " + tipo);
                    return;
            }
            
            // Configurar respuesta para HTML (se puede imprimir como PDF desde el navegador)
            response.setContentType("text/html;charset=UTF-8");
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Disposition", "inline; filename=\"" + nombreArchivo + "\"");
            
            // Escribir el HTML en la respuesta
            response.getWriter().write(htmlContent);
            response.getWriter().flush();
            
            System.out.println("✅ HTML generado exitosamente: " + nombreArchivo);
            
        } catch (Exception e) {
            System.err.println("❌ Error al exportar PDF");
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al generar PDF: " + e.getMessage());
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}