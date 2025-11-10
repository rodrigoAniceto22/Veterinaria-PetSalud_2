<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanOrden" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ver Orden - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .orden-header {
            background: linear-gradient(135deg, #17a2b8 0%, #138496 100%);
            color: white;
            padding: 30px;
            border-radius: 10px;
            margin-bottom: 20px;
        }
        .orden-header h2 {
            color: white;
            margin: 0;
        }
        .info-section {
            margin-bottom: 20px;
        }
        .info-row {
            border-bottom: 1px solid #e9ecef;
            padding: 12px 0;
        }
        .info-row:last-child {
            border-bottom: none;
        }
        .info-label {
            font-weight: 600;
            color: #495057;
            width: 200px;
            display: inline-block;
        }
        .info-value {
            color: #212529;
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

    <div class="container mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarOrdenes">Órdenes</a></li>
                <li class="breadcrumb-item active">Detalle de Orden</li>
            </ol>
        </nav>

        <%
            BeanOrden orden = (BeanOrden) request.getAttribute("orden");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            
            if (orden == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró la orden solicitada.
                <a href="<%=request.getContextPath()%>/listarOrdenes" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
                String badgeEstado = "secondary";
                if ("PENDIENTE".equals(orden.getEstado())) badgeEstado = "warning";
                else if ("EN_PROCESO".equals(orden.getEstado())) badgeEstado = "info";
                else if ("COMPLETADA".equals(orden.getEstado())) badgeEstado = "success";
                else if ("CANCELADA".equals(orden.getEstado())) badgeEstado = "danger";
                
                String badgePrioridad = "secondary";
                if ("ALTA".equals(orden.getPrioridad())) badgePrioridad = "danger";
                else if ("MEDIA".equals(orden.getPrioridad())) badgePrioridad = "warning";
                else if ("BAJA".equals(orden.getPrioridad())) badgePrioridad = "info";
        %>

        <!-- Header de Orden -->
        <div class="orden-header text-center">
            <h2><i class="fas fa-clipboard-list"></i> ORDEN #<%= orden.getIdOrden() %></h2>
            <p class="mb-0 mt-2">
                <span class="badge badge-light mr-2">Estado: <%= orden.getEstado() %></span>
                <span class="badge badge-light">Prioridad: <%= orden.getPrioridad() %></span>
            </p>
        </div>

        <div class="row">
            <!-- Información del Examen -->
            <div class="col-md-6">
                <div class="card mb-4">
                    <div class="card-header bg-primary text-white">
                        <i class="fas fa-flask"></i> Información del Examen
                    </div>
                    <div class="card-body">
                        <div class="info-row">
                            <span class="info-label">Fecha de Orden:</span>
                            <span class="info-value"><%= sdf.format(orden.getFechaOrden()) %></span>
                        </div>
                        <div class="info-row">
                            <span class="info-label">Tipo de Examen:</span>
                            <span class="info-value"><strong><%= orden.getTipoExamen() %></strong></span>
                        </div>
                        <div class="info-row">
                            <span class="info-label">Estado:</span>
                            <span class="info-value">
                                <span class="badge badge-<%= badgeEstado %>"><%= orden.getEstado() %></span>
                            </span>
                        </div>
                        <div class="info-row">
                            <span class="info-label">Prioridad:</span>
                            <span class="info-value">
                                <span class="badge badge-<%= badgePrioridad %>"><%= orden.getPrioridad() %></span>
                            </span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Información de la Mascota -->
            <div class="col-md-6">
                <div class="card mb-4">
                    <div class="card-header bg-success text-white">
                        <i class="fas fa-paw"></i> Información de la Mascota
                    </div>
                    <div class="card-body">
                        <div class="info-row">
                            <span class="info-label">Nombre:</span>
                            <span class="info-value"><%= orden.getNombreMascota() != null ? orden.getNombreMascota() : "No especificado" %></span>
                        </div>
                        <div class="info-row">
                            <span class="info-label">Especie:</span>
                            <span class="info-value"><%= orden.getEspecieMascota() != null ? orden.getEspecieMascota() : "No especificado" %></span>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Información del Veterinario -->
        <div class="card mb-4">
            <div class="card-header bg-info text-white">
                <i class="fas fa-user-md"></i> Veterinario Responsable
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-6">
                        <div class="info-row">
                            <span class="info-label">Nombre:</span>
                            <span class="info-value"><%= orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "No especificado" %></span>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="info-row">
                            <span class="info-label">Especialidad:</span>
                            <span class="info-value"><%= orden.getEspecialidadVeterinario() != null ? orden.getEspecialidadVeterinario() : "No especificado" %></span>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Información Clínica -->
        <div class="card mb-4">
            <div class="card-header bg-warning">
                <i class="fas fa-notes-medical"></i> Información Clínica
            </div>
            <div class="card-body">
                <% if (orden.getSintomas() != null && !orden.getSintomas().isEmpty()) { %>
                <div class="mb-3">
                    <h6 class="text-primary">Síntomas:</h6>
                    <p><%= orden.getSintomas() %></p>
                </div>
                <% } %>
                
                <% if (orden.getDiagnosticoPresuntivo() != null && !orden.getDiagnosticoPresuntivo().isEmpty()) { %>
                <div class="mb-3">
                    <h6 class="text-primary">Diagnóstico Presuntivo:</h6>
                    <p><%= orden.getDiagnosticoPresuntivo() %></p>
                </div>
                <% } %>
                
                <% if (orden.getObservaciones() != null && !orden.getObservaciones().isEmpty()) { %>
                <div>
                    <h6 class="text-primary">Observaciones:</h6>
                    <p><%= orden.getObservaciones() %></p>
                </div>
                <% } %>
                
                <% if ((orden.getSintomas() == null || orden.getSintomas().isEmpty()) && 
                       (orden.getDiagnosticoPresuntivo() == null || orden.getDiagnosticoPresuntivo().isEmpty()) &&
                       (orden.getObservaciones() == null || orden.getObservaciones().isEmpty())) { %>
                    <p class="text-muted text-center">No hay información clínica registrada</p>
                <% } %>
            </div>
        </div>

        <!-- Botones de Acción -->
        <div class="text-center mb-4">
            <a href="<%=request.getContextPath()%>/actualizarOrden?id=<%= orden.getIdOrden() %>" 
               class="btn btn-warning">
                <i class="fas fa-edit"></i> Editar Orden
            </a>
            <a href="<%=request.getContextPath()%>/listarOrdenes" class="btn btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver al Listado
            </a>
            <button onclick="window.print()" class="btn btn-info">
                <i class="fas fa-print"></i> Imprimir
            </button>
        </div>

        <%
            }
        %>
    </div>

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>