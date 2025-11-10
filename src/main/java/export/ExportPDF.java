package export;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;

/**
 * Exportación a PDF usando iText
 * Veterinaria PetSalud
 */
public class ExportPDF {
    
    private static final Font FONT_TITLE = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.BLUE);
    private static final Font FONT_SUBTITLE = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
    private static final Font FONT_NORMAL = new Font(Font.FontFamily.HELVETICA, 10);
    private static final Font FONT_HEADER = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
    
    /**
     * Exportar listado de dueños a PDF
     */
    public static ByteArrayOutputStream exportarDuenos(List<BeanDueno> lista) throws Exception {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        
        document.open();
        
        // Encabezado
        agregarEncabezado(document, "LISTADO DE DUEÑOS");
        document.add(new Paragraph("\n"));
        
        // Tabla
        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1.5f, 2.5f, 2.5f, 1.8f, 2.5f, 2.5f});
        
        // Cabecera
        agregarCeldaHeader(table, "DNI");
        agregarCeldaHeader(table, "Nombres");
        agregarCeldaHeader(table, "Apellidos");
        agregarCeldaHeader(table, "Teléfono");
        agregarCeldaHeader(table, "Email");
        agregarCeldaHeader(table, "Dirección");
        
        // Datos
        for (BeanDueno dueno : lista) {
            agregarCelda(table, dueno.getDni());
            agregarCelda(table, dueno.getNombres());
            agregarCelda(table, dueno.getApellidos());
            agregarCelda(table, dueno.getTelefono());
            agregarCelda(table, dueno.getEmail() != null ? dueno.getEmail() : "-");
            agregarCelda(table, dueno.getDireccion() != null ? dueno.getDireccion() : "-");
        }
        
        document.add(table);
        
        // Pie de página
        agregarPiePagina(document, lista.size());
        
        document.close();
        return baos;
    }
    
    /**
     * Exportar listado de mascotas a PDF
     */
    public static ByteArrayOutputStream exportarMascotas(List<BeanMascota> lista) throws Exception {
        Document document = new Document(PageSize.A4.rotate()); // Horizontal
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        
        document.open();
        
        // Encabezado
        agregarEncabezado(document, "LISTADO DE MASCOTAS");
        document.add(new Paragraph("\n"));
        
        // Tabla
        PdfPTable table = new PdfPTable(8);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{2f, 1.5f, 2f, 1f, 1f, 1.2f, 1.5f, 2.5f});
        
        // Cabecera
        agregarCeldaHeader(table, "Nombre");
        agregarCeldaHeader(table, "Especie");
        agregarCeldaHeader(table, "Raza");
        agregarCeldaHeader(table, "Edad");
        agregarCeldaHeader(table, "Sexo");
        agregarCeldaHeader(table, "Peso (kg)");
        agregarCeldaHeader(table, "Color");
        agregarCeldaHeader(table, "Dueño");
        
        // Datos
        for (BeanMascota mascota : lista) {
            agregarCelda(table, mascota.getNombre());
            agregarCelda(table, mascota.getEspecie());
            agregarCelda(table, mascota.getRaza() != null ? mascota.getRaza() : "-");
            agregarCelda(table, String.valueOf(mascota.getEdad()));
            agregarCelda(table, mascota.getSexo() != null ? mascota.getSexo() : "-");
            agregarCelda(table, String.valueOf(mascota.getPeso()));
            agregarCelda(table, mascota.getColor() != null ? mascota.getColor() : "-");
            agregarCelda(table, mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "-");
        }
        
        document.add(table);
        
        // Pie de página
        agregarPiePagina(document, lista.size());
        
        document.close();
        return baos;
    }
    
    /**
     * Exportar listado de órdenes a PDF
     */
    public static ByteArrayOutputStream exportarOrdenes(List<BeanOrden> lista) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        
        document.open();
        
        // Encabezado
        agregarEncabezado(document, "LISTADO DE ÓRDENES VETERINARIAS");
        document.add(new Paragraph("\n"));
        
        // Tabla
        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 1.5f, 2.5f, 1.8f, 1.2f, 1.5f, 2.5f});
        
        // Cabecera
        agregarCeldaHeader(table, "ID");
        agregarCeldaHeader(table, "Fecha");
        agregarCeldaHeader(table, "Tipo Examen");
        agregarCeldaHeader(table, "Mascota");
        agregarCeldaHeader(table, "Prioridad");
        agregarCeldaHeader(table, "Estado");
        agregarCeldaHeader(table, "Veterinario");
        
        // Datos
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (BeanOrden orden : lista) {
            agregarCelda(table, String.valueOf(orden.getIdOrden()));
            agregarCelda(table, sdf.format(orden.getFechaOrden()));
            agregarCelda(table, orden.getTipoExamen());
            agregarCelda(table, orden.getNombreMascota() != null ? orden.getNombreMascota() : "-");
            agregarCelda(table, orden.getPrioridad());
            agregarCelda(table, orden.getEstado());
            agregarCelda(table, orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "-");
        }
        
        document.add(table);
        
        // Pie de página
        agregarPiePagina(document, lista.size());
        
        document.close();
        return baos;
    }
    
    /**
     * Agregar encabezado al documento
     */
    private static void agregarEncabezado(Document document, String titulo) throws DocumentException {
        Paragraph header = new Paragraph();
        header.setAlignment(Element.ALIGN_CENTER);
        
        Paragraph empresa = new Paragraph("VETERINARIA PETSALUD", FONT_TITLE);
        empresa.setAlignment(Element.ALIGN_CENTER);
        header.add(empresa);
        
        Paragraph subtitulo = new Paragraph(titulo, FONT_SUBTITLE);
        subtitulo.setAlignment(Element.ALIGN_CENTER);
        header.add(subtitulo);
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Paragraph fecha = new Paragraph("Fecha de generación: " + sdf.format(new Date()), FONT_NORMAL);
        fecha.setAlignment(Element.ALIGN_CENTER);
        header.add(fecha);
        
        document.add(header);
    }
    
    /**
     * Agregar celda de cabecera a la tabla
     */
    private static void agregarCeldaHeader(PdfPTable table, String texto) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, FONT_HEADER));
        cell.setBackgroundColor(new BaseColor(0, 102, 204));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(8);
        table.addCell(cell);
    }
    
    /**
     * Agregar celda normal a la tabla
     */
    private static void agregarCelda(PdfPTable table, String texto) {
        PdfPCell cell = new PdfPCell(new Phrase(texto != null ? texto : "-", FONT_NORMAL));
        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(5);
        table.addCell(cell);
    }
    
    /**
     * Agregar pie de página
     */
    private static void agregarPiePagina(Document document, int totalRegistros) throws DocumentException {
        document.add(new Paragraph("\n"));
        Paragraph footer = new Paragraph("Total de registros: " + totalRegistros, FONT_NORMAL);
        footer.setAlignment(Element.ALIGN_RIGHT);
        document.add(footer);
        
        Paragraph info = new Paragraph("Documento generado por Sistema PetSalud", FONT_NORMAL);
        info.setAlignment(Element.ALIGN_CENTER);
        document.add(info);
    }
}