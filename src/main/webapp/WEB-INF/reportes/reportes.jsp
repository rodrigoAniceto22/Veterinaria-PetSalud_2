<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reportes - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .report-card {
            border: none;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            transition: transform 0.3s, box-shadow 0.3s;
            margin-bottom: 20px;
        }
        
        .report-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.15);
        }
        
        .report-card .card-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 10px 10px 0 0 !important;
            padding: 20px;
        }
        
        .report-card.duenos .card-header {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
        }
        
        .report-card.mascotas .card-header {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
        }
        
        .report-card.ordenes .card-header {
            background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
        }
        
        .export-btn {
            margin: 5px;
            min-width: 120px;
        }
        
        .stats-box {
            background: #f8f9fa;
            border-radius: 8px;
            padding: 15px;
            margin: 10px 0;
            text-align: center;
        }
        
        .stats-box h4 {
            margin: 0;
            font-size: 2rem;
            font-weight: bold;
            color: #667eea;
        }
        
        .stats-box p {
            margin: 5px 0 0 0;
            color: #6c757d;
        }
        
        .icon-large {
            font-size: 3rem;
            margin-bottom: 10px;
            opacity: 0.8;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%=request.getContextPath()%>/index.jsp">
                <i class="fas fa-paw"></i> Veterinaria PetSalud
            </a>
            <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ml-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarDuenos">Dueños</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarMascotas">Mascotas</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarOrdenes">Órdenes</a>
                    </li>
                    <li class="nav-item active">
                        <a class="nav-link" href="<%=request.getContextPath()%>/reportes">Reportes</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container-fluid mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item active">Reportes y Exportación</li>
            </ol>
        </nav>

        <div class="row mb-4">
            <div class="col-md-12">
                <h2 class="page-title"><i class="fas fa-chart-bar"></i> Centro de Reportes</h2>
                <p class="text-muted">Genera y exporta reportes en PDF, Excel o JSON</p>
            </div>
        </div>

        <!-- Reportes de Dueños -->
        <div class="row">
            <div class="col-md-4">
                <div class="card report-card duenos">
                    <div class="card-header">
                        <i class="fas fa-users icon-large"></i>
                        <h4 class="mb-0">Reporte de Dueños</h4>
                    </div>
                    <div class="card-body">
                        <div class="stats-box">
                            <h4><%= request.getAttribute("totalDuenos") != null ? request.getAttribute("totalDuenos") : 0 %></h4>
                            <p>Total de Dueños Registrados</p>
                        </div>
                        
                        <p class="mt-3"><strong>Contenido del reporte:</strong></p>
                        <ul class="text-left">
                            <li>DNI y datos personales</li>
                            <li>Información de contacto</li>
                            <li>Dirección completa</li>
                        </ul>
                        
                        <hr>
                        <p class="text-center"><strong>Exportar como:</strong></p>
                        <div class="text-center">
                            <a href="<%=request.getContextPath()%>/exportarPDF?tipo=duenos" 
                               class="btn btn-danger export-btn" target="_blank">
                                <i class="fas fa-file-pdf"></i> PDF
                            </a>
                            <a href="<%=request.getContextPath()%>/exportarExcel?tipo=duenos" 
                               class="btn btn-success export-btn">
                                <i class="fas fa-file-excel"></i> Excel
                            </a>
                            <a href="<%=request.getContextPath()%>/exportarJSON?tipo=duenos" 
                               class="btn btn-info export-btn" target="_blank">
                                <i class="fas fa-code"></i> JSON
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Reportes de Mascotas -->
            <div class="col-md-4">
                <div class="card report-card mascotas">
                    <div class="card-header">
                        <i class="fas fa-paw icon-large"></i>
                        <h4 class="mb-0">Reporte de Mascotas</h4>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-6">
                                <div class="stats-box">
                                    <h4><%= request.getAttribute("totalMascotas") != null ? request.getAttribute("totalMascotas") : 0 %></h4>
                                    <p>Total Mascotas</p>
                                </div>
                            </div>
                            <div class="col-6">
                                <div class="stats-box">
                                    <h4><%= request.getAttribute("totalPerros") != null ? request.getAttribute("totalPerros") : 0 %></h4>
                                    <p>Perros</p>
                                </div>
                            </div>
                        </div>
                        
                        <p class="mt-3"><strong>Contenido del reporte:</strong></p>
                        <ul class="text-left">
                            <li>Datos de la mascota</li>
                            <li>Especie, raza y características</li>
                            <li>Información del dueño</li>
                        </ul>
                        
                        <hr>
                        <p class="text-center"><strong>Exportar como:</strong></p>
                        <div class="text-center">
                            <a href="<%=request.getContextPath()%>/exportarPDF?tipo=mascotas" 
                               class="btn btn-danger export-btn" target="_blank">
                                <i class="fas fa-file-pdf"></i> PDF
                            </a>
                            <a href="<%=request.getContextPath()%>/exportarExcel?tipo=mascotas" 
                               class="btn btn-success export-btn">
                                <i class="fas fa-file-excel"></i> Excel
                            </a>
                            <a href="<%=request.getContextPath()%>/exportarJSON?tipo=mascotas" 
                               class="btn btn-info export-btn" target="_blank">
                                <i class="fas fa-code"></i> JSON
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Reportes de Órdenes -->
            <div class="col-md-4">
                <div class="card report-card ordenes">
                    <div class="card-header">
                        <i class="fas fa-clipboard-list icon-large"></i>
                        <h4 class="mb-0">Reporte de Órdenes</h4>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-6">
                                <div class="stats-box">
                                    <h4><%= request.getAttribute("totalOrdenes") != null ? request.getAttribute("totalOrdenes") : 0 %></h4>
                                    <p>Total Órdenes</p>
                                </div>
                            </div>
                            <div class="col-6">
                                <div class="stats-box">
                                    <h4><%= request.getAttribute("ordenesPendientes") != null ? request.getAttribute("ordenesPendientes") : 0 %></h4>
                                    <p>Pendientes</p>
                                </div>
                            </div>
                        </div>
                        
                        <p class="mt-3"><strong>Filtrar por estado:</strong></p>
                        <select class="form-control mb-2" id="estadoFiltro">
                            <option value="">Todas las órdenes</option>
                            <option value="Pendiente">Pendiente</option>
                            <option value="En Proceso">En Proceso</option>
                            <option value="Completado">Completado</option>
                            <option value="Cancelado">Cancelado</option>
                        </select>
                        
                        <hr>
                        <p class="text-center"><strong>Exportar como:</strong></p>
                        <div class="text-center">
                            <a href="#" id="btnPdfOrdenes" 
                               class="btn btn-danger export-btn" target="_blank">
                                <i class="fas fa-file-pdf"></i> PDF
                            </a>
                            <a href="#" id="btnExcelOrdenes" 
                               class="btn btn-success export-btn">
                                <i class="fas fa-file-excel"></i> Excel
                            </a>
                            <a href="#" id="btnJsonOrdenes" 
                               class="btn btn-info export-btn" target="_blank">
                                <i class="fas fa-code"></i> JSON
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Estadísticas Adicionales -->
        <div class="row mt-4">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header bg-primary text-white">
                        <i class="fas fa-chart-pie"></i> Estadísticas Generales del Sistema
                    </div>
                    <div class="card-body">
                        <div class="row text-center">
                            <div class="col-md-3">
                                <div class="stats-box">
                                    <i class="fas fa-check-circle text-success" style="font-size: 2rem;"></i>
                                    <h4 class="text-success"><%= request.getAttribute("ordenesCompletadas") != null ? request.getAttribute("ordenesCompletadas") : 0 %></h4>
                                    <p>Órdenes Completadas</p>
                                </div>
                            </div>
                            <div class="col-md-3">
                                <div class="stats-box">
                                    <i class="fas fa-spinner text-info" style="font-size: 2rem;"></i>
                                    <h4 class="text-info"><%= request.getAttribute("ordenesEnProceso") != null ? request.getAttribute("ordenesEnProceso") : 0 %></h4>
                                    <p>Órdenes en Proceso</p>
                                </div>
                            </div>
                            <div class="col-md-3">
                                <div class="stats-box">
                                    <i class="fas fa-clock text-warning" style="font-size: 2rem;"></i>
                                    <h4 class="text-warning"><%= request.getAttribute("ordenesPendientes") != null ? request.getAttribute("ordenesPendientes") : 0 %></h4>
                                    <p>Órdenes Pendientes</p>
                                </div>
                            </div>
                            <div class="col-md-3">
                                <div class="stats-box">
                                    <i class="fas fa-times-circle text-danger" style="font-size: 2rem;"></i>
                                    <h4 class="text-danger"><%= request.getAttribute("ordenesCanceladas") != null ? request.getAttribute("ordenesCanceladas") : 0 %></h4>
                                    <p>Órdenes Canceladas</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud - Sistema de Gestión Veterinaria</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        $(document).ready(function() {
            const contextPath = '<%= request.getContextPath() %>';
            
            // Actualizar enlaces de exportación de órdenes según filtro
            function actualizarEnlacesOrdenes() {
                const estado = $('#estadoFiltro').val();
                const estadoParam = estado ? '&estado=' + encodeURIComponent(estado) : '';
                
                $('#btnPdfOrdenes').attr('href', contextPath + '/exportarPDF?tipo=ordenes' + estadoParam);
                $('#btnExcelOrdenes').attr('href', contextPath + '/exportarExcel?tipo=ordenes' + estadoParam);
                $('#btnJsonOrdenes').attr('href', contextPath + '/exportarJSON?tipo=ordenes' + estadoParam);
            }
            
            // Inicializar enlaces
            actualizarEnlacesOrdenes();
            
            // Actualizar al cambiar el filtro
            $('#estadoFiltro').on('change', actualizarEnlacesOrdenes);
            
            // Mostrar mensaje de descarga
            $('.export-btn').on('click', function() {
                const formato = $(this).text().trim();
                console.log('Exportando en formato: ' + formato);
            });
        });
    </script>
</body>
</html>