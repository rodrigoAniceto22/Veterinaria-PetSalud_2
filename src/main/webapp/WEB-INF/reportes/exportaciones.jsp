<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Exportaciones - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .export-card {
            border: 2px solid #e9ecef;
            border-radius: 10px;
            padding: 30px;
            margin-bottom: 20px;
            text-align: center;
            transition: all 0.3s ease;
            cursor: pointer;
        }
        .export-card:hover {
            border-color: #28a745;
            box-shadow: 0 5px 20px rgba(40, 167, 69, 0.2);
            transform: translateY(-5px);
        }
        .export-icon {
            font-size: 4rem;
            margin-bottom: 20px;
        }
        .pdf-icon { color: #dc3545; }
        .excel-icon { color: #28a745; }
        .json-icon { color: #ffc107; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%=request.getContextPath()%>/index.jsp">
                <i class="fas fa-paw"></i> Veterinaria PetSalud
            </a>
        </div>
    </nav>

    <div class="container mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/reporteGeneral.jsp">Reportes</a></li>
                <li class="breadcrumb-item active">Exportaciones</li>
            </ol>
        </nav>

        <h2 class="page-title"><i class="fas fa-file-export"></i> Centro de Exportaciones</h2>

        <div class="alert alert-info">
            <i class="fas fa-info-circle"></i> 
            Seleccione el tipo de datos a exportar y el formato deseado.
        </div>

        <!-- Selección de Datos -->
        <div class="card mb-4">
            <div class="card-header">
                <i class="fas fa-database"></i> Seleccionar Datos a Exportar
            </div>
            <div class="card-body">
                <div class="form-group">
                    <label for="tipoExportacion"><strong>Tipo de Información:</strong></label>
                    <select class="form-control" id="tipoExportacion">
                        <option value="">-- Seleccione --</option>
                        <option value="duenos">Listado de Dueños</option>
                        <option value="mascotas">Listado de Mascotas</option>
                        <option value="ordenes">Listado de Órdenes</option>
                        <option value="resultados">Listado de Resultados</option>
                        <option value="reporte_completo">Reporte Completo del Sistema</option>
                    </select>
                </div>

                <div class="form-group">
                    <label><strong>Filtros Opcionales:</strong></label>
                    <div class="row">
                        <div class="col-md-4">
                            <label for="fechaDesde">Fecha Desde:</label>
                            <input type="date" class="form-control" id="fechaDesde">
                        </div>
                        <div class="col-md-4">
                            <label for="fechaHasta">Fecha Hasta:</label>
                            <input type="date" class="form-control" id="fechaHasta">
                        </div>
                        <div class="col-md-4">
                            <label for="estado">Estado (Órdenes):</label>
                            <select class="form-control" id="estado">
                                <option value="">Todos</option>
                                <option value="PENDIENTE">Pendiente</option>
                                <option value="EN_PROCESO">En Proceso</option>
                                <option value="COMPLETADA">Completada</option>
                            </select>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Formatos de Exportación -->
        <h4 class="mb-4"><i class="fas fa-file-download"></i> Seleccione el Formato</h4>
        
        <div class="row">
            <!-- PDF -->
            <div class="col-md-4">
                <div class="export-card" onclick="exportar('pdf')">
                    <i class="fas fa-file-pdf export-icon pdf-icon"></i>
                    <h4>Exportar a PDF</h4>
                    <p class="text-muted">Documento imprimible con formato profesional</p>
                    <button class="btn btn-danger btn-block">
                        <i class="fas fa-download"></i> Generar PDF
                    </button>
                </div>
            </div>

            <!-- Excel -->
            <div class="col-md-4">
                <div class="export-card" onclick="exportar('excel')">
                    <i class="fas fa-file-excel export-icon excel-icon"></i>
                    <h4>Exportar a Excel</h4>
                    <p class="text-muted">Hoja de cálculo para análisis de datos</p>
                    <button class="btn btn-success btn-block">
                        <i class="fas fa-download"></i> Generar Excel
                    </button>
                </div>
            </div>

            <!-- JSON -->
            <div class="col-md-4">
                <div class="export-card" onclick="exportar('json')">
                    <i class="fas fa-file-code export-icon json-icon"></i>
                    <h4>Exportar a JSON</h4>
                    <p class="text-muted">Formato de datos para integración</p>
                    <button class="btn btn-warning btn-block">
                        <i class="fas fa-download"></i> Generar JSON
                    </button>
                </div>
            </div>
        </div>

        <!-- Historial de Exportaciones -->
        <div class="card mt-5">
            <div class="card-header">
                <i class="fas fa-history"></i> Historial de Exportaciones Recientes
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Fecha</th>
                                <th>Tipo</th>
                                <th>Formato</th>
                                <th>Registros</th>
                                <th>Acción</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>08/11/2024 10:30</td>
                                <td>Listado de Órdenes</td>
                                <td><span class="badge badge-danger"><i class="fas fa-file-pdf"></i> PDF</span></td>
                                <td>245 registros</td>
                                <td>
                                    <button class="btn btn-sm btn-primary">
                                        <i class="fas fa-download"></i> Descargar
                                    </button>
                                </td>
                            </tr>
                            <tr>
                                <td>07/11/2024 15:45</td>
                                <td>Listado de Mascotas</td>
                                <td><span class="badge badge-success"><i class="fas fa-file-excel"></i> Excel</span></td>
                                <td>320 registros</td>
                                <td>
                                    <button class="btn btn-sm btn-primary">
                                        <i class="fas fa-download"></i> Descargar
                                    </button>
                                </td>
                            </tr>
                            <tr>
                                <td>06/11/2024 09:15</td>
                                <td>Reporte Completo</td>
                                <td><span class="badge badge-warning"><i class="fas fa-file-code"></i> JSON</span></td>
                                <td>715 registros</td>
                                <td>
                                    <button class="btn btn-sm btn-primary">
                                        <i class="fas fa-download"></i> Descargar
                                    </button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <!-- Información adicional -->
        <div class="alert alert-light mt-4">
            <h5><i class="fas fa-lightbulb"></i> Información sobre Exportaciones</h5>
            <ul class="mb-0">
                <li><strong>PDF:</strong> Ideal para impresión y distribución de reportes formales.</li>
                <li><strong>Excel:</strong> Perfecto para análisis de datos, filtros y gráficos personalizados.</li>
                <li><strong>JSON:</strong> Formato estándar para integración con otros sistemas o APIs.</li>
            </ul>
        </div>
    </div>

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        function exportar(formato) {
            const tipo = $('#tipoExportacion').val();
            
            if (!tipo) {
                alert('Por favor seleccione el tipo de información a exportar');
                return;
            }

            const fechaDesde = $('#fechaDesde').val();
            const fechaHasta = $('#fechaHasta').val();
            const estado = $('#estado').val();

            // Construir URL con parámetros
            let url = '<%=request.getContextPath()%>/export';
            url += '?tipo=' + tipo;
            url += '&formato=' + formato;
            
            if (fechaDesde) url += '&fechaDesde=' + fechaDesde;
            if (fechaHasta) url += '&fechaHasta=' + fechaHasta;
            if (estado) url += '&estado=' + estado;

            // Mostrar mensaje de generación
            alert('Generando archivo ' + formato.toUpperCase() + ' de ' + tipo + '...');
            
            // Redirigir o descargar
            // window.location.href = url;
            
            console.log('URL de exportación:', url);
        }

        // Auto-llenar fecha de hoy
        $(document).ready(function() {
            const hoy = new Date().toISOString().split('T')[0];
            $('#fechaHasta').val(hoy);
        });
    </script>
</body>
</html>