package export;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import bean.BeanDueno;
import bean.BeanMascota;
import bean.BeanOrden;

/**
 * Exportación a Excel usando Apache POI
 * Veterinaria PetSalud
 */
public class ExportExcel {
    
    /**
     * Exportar listado de dueños a Excel
     */
    public static ByteArrayOutputStream exportarDuenos(List<BeanDueno> lista) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Dueños");
        
        // Estilos
        CellStyle headerStyle = crearEstiloHeader(workbook);
        CellStyle dataStyle = crearEstiloData(workbook);
        
        // Título
        Row titleRow = sheet.createRow(0);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("LISTADO DE DUEÑOS - VETERINARIA PETSALUD");
        CellStyle titleStyle = crearEstiloTitulo(workbook);
        titleCell.setCellStyle(titleStyle);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 5));
        
        // Fecha de generación
        Row dateRow = sheet.createRow(1);
        Cell dateCell = dateRow.createCell(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        dateCell.setCellValue("Fecha de generación: " + sdf.format(new java.util.Date()));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 5));
        
        // Cabecera
        Row headerRow = sheet.createRow(3);
        String[] headers = {"DNI", "Nombres", "Apellidos", "Teléfono", "Email", "Dirección"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Datos
        int rowNum = 4;
        for (BeanDueno dueno : lista) {
            Row row = sheet.createRow(rowNum++);
            
            Cell cell0 = row.createCell(0);
            cell0.setCellValue(dueno.getDni());
            cell0.setCellStyle(dataStyle);
            
            Cell cell1 = row.createCell(1);
            cell1.setCellValue(dueno.getNombres());
            cell1.setCellStyle(dataStyle);
            
            Cell cell2 = row.createCell(2);
            cell2.setCellValue(dueno.getApellidos());
            cell2.setCellStyle(dataStyle);
            
            Cell cell3 = row.createCell(3);
            cell3.setCellValue(dueno.getTelefono());
            cell3.setCellStyle(dataStyle);
            
            Cell cell4 = row.createCell(4);
            cell4.setCellValue(dueno.getEmail() != null ? dueno.getEmail() : "-");
            cell4.setCellStyle(dataStyle);
            
            Cell cell5 = row.createCell(5);
            cell5.setCellValue(dueno.getDireccion() != null ? dueno.getDireccion() : "-");
            cell5.setCellStyle(dataStyle);
        }
        
        // Ajustar ancho de columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        // Total
        Row totalRow = sheet.createRow(rowNum + 1);
        Cell totalCell = totalRow.createCell(0);
        totalCell.setCellValue("Total de registros: " + lista.size());
        CellStyle totalStyle = crearEstiloTotal(workbook);
        totalCell.setCellStyle(totalStyle);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(rowNum + 1, rowNum + 1, 0, 5));
        
        // Escribir a ByteArrayOutputStream
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos;
    }
    
    /**
     * Exportar listado de mascotas a Excel
     */
    public static ByteArrayOutputStream exportarMascotas(List<BeanMascota> lista) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Mascotas");
        
        // Estilos
        CellStyle headerStyle = crearEstiloHeader(workbook);
        CellStyle dataStyle = crearEstiloData(workbook);
        
        // Título
        Row titleRow = sheet.createRow(0);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("LISTADO DE MASCOTAS - VETERINARIA PETSALUD");
        CellStyle titleStyle = crearEstiloTitulo(workbook);
        titleCell.setCellStyle(titleStyle);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 7));
        
        // Fecha
        Row dateRow = sheet.createRow(1);
        Cell dateCell = dateRow.createCell(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        dateCell.setCellValue("Fecha de generación: " + sdf.format(new java.util.Date()));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 7));
        
        // Cabecera
        Row headerRow = sheet.createRow(3);
        String[] headers = {"Nombre", "Especie", "Raza", "Edad", "Sexo", "Peso (kg)", "Color", "Dueño"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Datos
        int rowNum = 4;
        for (BeanMascota mascota : lista) {
            Row row = sheet.createRow(rowNum++);
            
            row.createCell(0).setCellValue(mascota.getNombre());
            row.createCell(1).setCellValue(mascota.getEspecie());
            row.createCell(2).setCellValue(mascota.getRaza() != null ? mascota.getRaza() : "-");
            row.createCell(3).setCellValue(mascota.getEdad());
            row.createCell(4).setCellValue(mascota.getSexo() != null ? mascota.getSexo() : "-");
            row.createCell(5).setCellValue(mascota.getPeso());
            row.createCell(6).setCellValue(mascota.getColor() != null ? mascota.getColor() : "-");
            row.createCell(7).setCellValue(mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "-");
            
            for (int i = 0; i < 8; i++) {
                row.getCell(i).setCellStyle(dataStyle);
            }
        }
        
        // Ajustar ancho
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        // Total
        Row totalRow = sheet.createRow(rowNum + 1);
        Cell totalCell = totalRow.createCell(0);
        totalCell.setCellValue("Total de registros: " + lista.size());
        totalCell.setCellStyle(crearEstiloTotal(workbook));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(rowNum + 1, rowNum + 1, 0, 7));
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos;
    }
    
    /**
     * Exportar listado de órdenes a Excel
     */
    public static ByteArrayOutputStream exportarOrdenes(List<BeanOrden> lista) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Órdenes");
        
        CellStyle headerStyle = crearEstiloHeader(workbook);
        CellStyle dataStyle = crearEstiloData(workbook);
        
        // Título
        Row titleRow = sheet.createRow(0);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("LISTADO DE ÓRDENES VETERINARIAS - VETERINARIA PETSALUD");
        titleCell.setCellStyle(crearEstiloTitulo(workbook));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 6));
        
        // Fecha
        Row dateRow = sheet.createRow(1);
        Cell dateCell = dateRow.createCell(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        dateCell.setCellValue("Fecha de generación: " + sdf.format(new java.util.Date()));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 6));
        
        // Cabecera
        Row headerRow = sheet.createRow(3);
        String[] headers = {"ID", "Fecha", "Tipo Examen", "Mascota", "Prioridad", "Estado", "Veterinario"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Datos
        SimpleDateFormat sdfFecha = new SimpleDateFormat("dd/MM/yyyy");
        int rowNum = 4;
        for (BeanOrden orden : lista) {
            Row row = sheet.createRow(rowNum++);
            
            row.createCell(0).setCellValue(orden.getIdOrden());
            row.createCell(1).setCellValue(sdfFecha.format(orden.getFechaOrden()));
            row.createCell(2).setCellValue(orden.getTipoExamen());
            row.createCell(3).setCellValue(orden.getNombreMascota() != null ? orden.getNombreMascota() : "-");
            row.createCell(4).setCellValue(orden.getPrioridad());
            row.createCell(5).setCellValue(orden.getEstado());
            row.createCell(6).setCellValue(orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "-");
            
            for (int i = 0; i < 7; i++) {
                row.getCell(i).setCellStyle(dataStyle);
            }
        }
        
        // Ajustar ancho
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        // Total
        Row totalRow = sheet.createRow(rowNum + 1);
        Cell totalCell = totalRow.createCell(0);
        totalCell.setCellValue("Total de registros: " + lista.size());
        totalCell.setCellStyle(crearEstiloTotal(workbook));
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(rowNum + 1, rowNum + 1, 0, 6));
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos;
    }
    
    // Estilos
    private static CellStyle crearEstiloTitulo(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 14);
        font.setColor(IndexedColors.BLUE.getIndex());
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }
    
    private static CellStyle crearEstiloHeader(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
    
    private static CellStyle crearEstiloData(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
    
    private static CellStyle crearEstiloTotal(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.RIGHT);
        return style;
    }
}