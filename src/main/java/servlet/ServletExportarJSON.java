package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;


import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;
import export.ExportJSON;
import mysql.Sql_Dueno;
import mysql.Sql_Mascota;
import mysql.Sql_Orden;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/exportarJSON")
public class ServletExportarJSON extends HttpServlet {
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
        System.out.println("✅ ServletExportarJSON inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configurar respuesta JSON con UTF-8
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // Parámetro para descargar como archivo (opcional)
        String download = request.getParameter("download");
        boolean esDescarga = "true".equalsIgnoreCase(download);
        
        // Obtener parámetro del tipo de exportación
        String tipo = request.getParameter("tipo");
        
        if (tipo == null || tipo.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parámetro 'tipo' no proporcionado");
            return;
        }
        
        PrintWriter out = response.getWriter();
        
        try {
            String jsonData = null;
            String nombreArchivo = null;
            
            switch (tipo.toLowerCase()) {
                case "duenos":
                    List<BeanDueno> listaDuenos = sqlDueno.listarTodos();
                    jsonData = ExportJSON.exportarDuenos(listaDuenos);
                    nombreArchivo = "Duenos_" + System.currentTimeMillis() + ".json";
                    System.out.println("✅ Exportando " + listaDuenos.size() + " dueños a JSON");
                    break;
                    
                case "mascotas":
                    List<BeanMascota> listaMascotas = sqlMascota.listarTodas();
                    jsonData = ExportJSON.exportarMascotas(listaMascotas);
                    nombreArchivo = "Mascotas_" + System.currentTimeMillis() + ".json";
                    System.out.println("✅ Exportando " + listaMascotas.size() + " mascotas a JSON");
                    break;
                    
                case "ordenes":
                    String estadoFiltro = request.getParameter("estado");
                    List<BeanOrden> listaOrdenes;
                    
                    if (estadoFiltro != null && !estadoFiltro.isEmpty() && !estadoFiltro.equals("TODOS")) {
                        listaOrdenes = sqlOrden.buscarPorEstado(estadoFiltro);
                        nombreArchivo = "Ordenes_" + estadoFiltro + "_" + System.currentTimeMillis() + ".json";
                    } else {
                        listaOrdenes = sqlOrden.listarTodas();
                        nombreArchivo = "Ordenes_" + System.currentTimeMillis() + ".json";
                    }
                    
                    jsonData = ExportJSON.exportarOrdenes(listaOrdenes);
                    System.out.println("✅ Exportando " + listaOrdenes.size() + " órdenes a JSON");
                    break;
                    
                default:
                    String error = ExportJSON.crearErrorJSON("Tipo de exportación no válido: " + tipo);
                    out.print(error);
                    return;
            }
            
            // Si es descarga, configurar headers para archivo
            if (esDescarga) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + nombreArchivo + "\"");
            }
            
            // Escribir JSON en la respuesta
            out.print(jsonData);
            out.flush();
            
            System.out.println("✅ JSON generado exitosamente" + (esDescarga ? ": " + nombreArchivo : ""));
            
        } catch (Exception e) {
            System.err.println("❌ Error al exportar JSON");
            e.printStackTrace();
            
            String errorJson = ExportJSON.crearErrorJSON("Error al generar JSON: " + e.getMessage());
            out.print(errorJson);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        } finally {
            out.close();
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}