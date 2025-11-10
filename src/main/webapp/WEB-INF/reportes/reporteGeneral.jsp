<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reporte General - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .report-card {
            border-left: 4px solid;
            margin-bottom: 20px;
            transition: all 0.3s ease;
        }
        .report-card:hover {
            transform: translateX(5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.15);
        }
        .report-card.duenos {
            border-left-color: #007bff;
        }
        .report-card.mascotas {
            border-left-color: #28a745;
        }
        .report-card.ordenes {
            border-left-color: #17a2b8;
        }
        .report-card.resultados {
            border-left-color: #ffc107;
        }
        .chart-container {
            position: relative;
            height: 300px;
            margin: 20px 0;
        }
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

    <div class="container-fluid mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item active">Reportes</li>
            </ol>
        </nav>

        <h2 class="page-title"><i class="fas fa-chart-bar"></i> Reportes Generales del Sistema</h2>

        <!-- Filtros de Fecha -->
        <div class="card mb-4">
            <div class="card-header">
                <i class="fas fa-filter"></i> Filtros de Búsqueda
            </div>
            <div class="card-body">
                <form id="formFiltros">
                    <div class="row">
                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="fechaInicio">Fecha Inicio:</label>
                                <input type="date" class="form-control" id="fechaInicio" name="fechaInicio">
                            </div>
                        </div>
                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="fechaFin">Fecha Fin:</label>
                                <input type="date" class="form-control" id="fechaFin" name="fechaFin">
                            </div>
                        </div>
                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="tipoReporte">Tipo de Reporte:</label>
                                <select class="form-control" id="tipoReporte">
                                    <option value="general">General</option>
                                    <option value="duenos">Dueños</option>
                                    <option value="mascotas">Mascotas</option>
                                    <option value="ordenes">Órdenes</option>
                                    <option value="resultados">Resultados</option>
                                </select>
                            </div>
                        </div>
                        <div class="col-md-3 d-flex align-items-end">
                            <button type="button" class="btn btn-primary btn-block" onclick="generarReporte()">
                                <i class="fas fa-search"></i> Generar Reporte
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>

        <!-- Estadísticas Generales -->
        <div class="row">
            <div class="col-md-3">
                <div class="report-card card duenos">
                    <div class="card-body text-center">
                        <i class="fas fa-users fa-3x text-primary mb-3"></i>
                        <h3 class="text-primary">150</h3>
                        <p class="mb-0">Dueños Registrados</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="report-card card mascotas">
                    <div class="card-body text-center">
                        <i class="fas fa-paw fa-3x text-success mb-3"></i>
                        <h3 class="text-success">320</h3>
                        <p class="mb-0">Mascotas Registradas</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="report-card card ordenes">
                    <div class="card-body text-center">
                        <i class="fas fa-clipboard-list fa-3x text-info mb-3"></i>
                        <h3 class="text-info">245</h3>
                        <p class="mb-0">Órdenes Generadas</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="report-card card resultados">
                    <div class="card-body text-center">
                        <i class="fas fa-flask fa-3x text-warning mb-3"></i>
                        <h3 class="text-warning">198</h3>
                        <p class="mb-0">Resultados Entregados</p>
                    </div>
                </div>
            </div>
        </div>

        <!-- Gráficos -->
        <div class="row mt-4">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">
                        <i class="fas fa-chart-pie"></i> Distribución de Mascotas por Especie
                    </div>
                    <div class="card-body">
                        <div class="chart-container">
                            <canvas id="chartEspecies"></canvas>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">
                        <i class="fas fa-chart-line"></i> Órdenes por Estado
                    </div>
                    <div class="card-body">
                        <div class="chart-container">
                            <canvas id="chartOrdenes"></canvas>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Tabla de Resumen -->
        <div class="card mt-4">
            <div class="card-header">
                <i class="fas fa-table"></i> Resumen de Actividades Recientes
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Fecha</th>
                                <th>Tipo</th>
                                <th>Descripción</th>
                                <th>Estado</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>08/11/2024</td>
                                <td><span class="badge badge-info">Orden</span></td>
                                <td>Hemograma completo - Max (Perro)</td>
                                <td><span class="badge badge-warning">Pendiente</span></td>
                            </tr>
                            <tr>
                                <td>08/11/2024</td>
                                <td><span class="badge badge-success">Resultado</span></td>
                                <td>Resultado entregado - Luna (Gato)</td>
                                <td><span class="badge badge-success">Completado</span></td>
                            </tr>
                            <tr>
                                <td>07/11/2024</td>
                                <td><span class="badge badge-primary">Registro</span></td>
                                <td>Nueva mascota registrada - Rocky (Perro)</td>
                                <td><span class="badge badge-success">Activo</span></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <!-- Botones de Exportación -->
        <div class="text-center mt-4 mb-5">
            <a href="<%=request.getContextPath()%>/exportaciones.jsp" class="btn btn-success">
                <i class="fas fa-file-export"></i> Ir a Exportaciones
            </a>
        </div>
    </div>

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/chart.js@3.9.1/dist/chart.min.js"></script>
    
    <script>
        // Gráfico de Especies
        const ctxEspecies = document.getElementById('chartEspecies').getContext('2d');
        new Chart(ctxEspecies, {
            type: 'pie',
            data: {
                labels: ['Perros', 'Gatos', 'Aves', 'Otros'],
                datasets: [{
                    data: [180, 100, 25, 15],
                    backgroundColor: ['#007bff', '#28a745', '#ffc107', '#17a2b8']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false
            }
        });

        // Gráfico de Órdenes
        const ctxOrdenes = document.getElementById('chartOrdenes').getContext('2d');
        new Chart(ctxOrdenes, {
            type: 'bar',
            data: {
                labels: ['Pendiente', 'En Proceso', 'Completada', 'Cancelada'],
                datasets: [{
                    label: 'Cantidad de Órdenes',
                    data: [45, 60, 130, 10],
                    backgroundColor: ['#ffc107', '#17a2b8', '#28a745', '#dc3545']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });

        function generarReporte() {
            alert('Generando reporte con los filtros seleccionados...');
        }
    </script>
</body>
</html>