<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="bean.BeanOrden" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bandeja de Órdenes - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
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
                    <li class="nav-item active">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarOrdenes">Órdenes</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container-fluid mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item active">Órdenes</li>
            </ol>
        </nav>

        <%
            String success = request.getParameter("success");
            String error = request.getParameter("error");
            
            if (success != null && !success.isEmpty()) {
        %>
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i> <%= success %>
                <button type="button" class="close" data-dismiss="alert">&times;</button>
            </div>
        <%
            }
            
            if (error != null && !error.isEmpty()) {
        %>
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> <%= error %>
                <button type="button" class="close" data-dismiss="alert">&times;</button>
            </div>
        <%
            }
        %>

        <!-- Título y Botón Agregar -->
        <div class="row mb-4">
            <div class="col-md-6">
                <h2 class="page-title"><i class="fas fa-clipboard-list"></i> Gestión de Órdenes</h2>
            </div>
            <div class="col-md-6 text-right">
                <a href="<%=request.getContextPath()%>/agregarOrden" class="btn btn-success">
                    <i class="fas fa-plus"></i> Nueva Orden
                </a>
            </div>
        </div>

        <!-- Estadísticas -->
        <%
            Long pendientes = (Long) request.getAttribute("pendientes");
            Long enProceso = (Long) request.getAttribute("enProceso");
            Long completadas = (Long) request.getAttribute("completadas");
        %>
        <div class="row mb-4">
            <div class="col-md-3">
                <div class="stat-card">
                    <div class="stat-number text-warning"><%= pendientes != null ? pendientes : 0 %></div>
                    <div class="stat-label">Pendientes</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stat-card">
                    <div class="stat-number text-info"><%= enProceso != null ? enProceso : 0 %></div>
                    <div class="stat-label">En Proceso</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stat-card">
                    <div class="stat-number text-success"><%= completadas != null ? completadas : 0 %></div>
                    <div class="stat-label">Completadas</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stat-card">
                    <div class="stat-number"><%= request.getAttribute("totalOrdenes") != null ? request.getAttribute("totalOrdenes") : 0 %></div>
                    <div class="stat-label">Total Órdenes</div>
                </div>
            </div>
        </div>

        <!-- Filtro por Estado -->
        <div class="card mb-4">
            <div class="card-body">
                <div class="row">
                    <div class="col-md-4">
                        <label for="estadoBuscar">Filtrar por Estado:</label>
                        <select class="form-control" id="estadoBuscar">
                            <option value="">Todos los estados</option>
                            <option value="Pendiente">Pendiente</option>
                            <option value="En Proceso">En Proceso</option>
                            <option value="Completado">Completado</option>
                            <option value="Cancelado">Cancelado</option>
                        </select>
                    </div>
                    <div class="col-md-4 d-flex align-items-end">
                        <button type="button" class="btn btn-primary" id="btnBuscarOrden">
                            <i class="fas fa-search"></i> Buscar
                        </button>
                    </div>
                </div>
                <div id="resultadoBusquedaOrden" class="mt-3"></div>
            </div>
        </div>

        <!-- Tabla de Órdenes -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-list"></i> Listado de Órdenes
            </div>
            <div class="card-body">
                <%
                    @SuppressWarnings("unchecked")
                    List<BeanOrden> listaOrdenes = (List<BeanOrden>) request.getAttribute("listaOrdenes");
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    
                    if (listaOrdenes != null && !listaOrdenes.isEmpty()) {
                %>
                    <div class="table-responsive">
                        <table class="table table-hover" id="tablaOrdenes">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Fecha</th>
                                    <th>Tipo Examen</th>
                                    <th>Mascota</th>
                                    <th>Veterinario</th>
                                    <th>Estado</th>
                                    <th>Prioridad</th>
                                    <th class="text-center">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    for (BeanOrden orden : listaOrdenes) {
                                        // Normalizar estado para comparación
                                        String estado = orden.getEstado();
                                        String estadoNorm = estado != null ? estado.toUpperCase().replace(" ", "_") : "";
                                        
                                        String badgeEstado = "secondary";
                                        if ("PENDIENTE".equals(estadoNorm)) badgeEstado = "warning";
                                        else if ("EN_PROCESO".equals(estadoNorm)) badgeEstado = "info";
                                        else if ("COMPLETADO".equals(estadoNorm) || "COMPLETADA".equals(estadoNorm)) badgeEstado = "success";
                                        else if ("CANCELADO".equals(estadoNorm) || "CANCELADA".equals(estadoNorm)) badgeEstado = "danger";
                                        
                                        // Normalizar prioridad para comparación
                                        String prioridad = orden.getPrioridad();
                                        String prioridadNorm = prioridad != null ? prioridad.toUpperCase() : "";
                                        
                                        String badgePrioridad = "secondary";
                                        if ("ALTA".equals(prioridadNorm) || "URGENTE".equals(prioridadNorm)) badgePrioridad = "danger";
                                        else if ("MEDIA".equals(prioridadNorm) || "NORMAL".equals(prioridadNorm)) badgePrioridad = "warning";
                                        else if ("BAJA".equals(prioridadNorm)) badgePrioridad = "info";
                                %>
                                    <tr>
                                        <td><strong>#<%= orden.getIdOrden() %></strong></td>
                                        <td><%= sdf.format(orden.getFechaOrden()) %></td>
                                        <td><%= orden.getTipoExamen() %></td>
                                        <td><%= orden.getNombreMascota() != null ? orden.getNombreMascota() : "N/A" %></td>
                                        <td><%= orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "N/A" %></td>
                                        <td><span class="badge badge-<%= badgeEstado %>"><%= orden.getEstado() %></span></td>
                                        <td><span class="badge badge-<%= badgePrioridad %>"><%= orden.getPrioridad() %></span></td>
                                        <td class="text-center">
                                            <div class="btn-group-actions">
                                                <a href="<%=request.getContextPath()%>/verOrden?id=<%= orden.getIdOrden() %>" 
                                                   class="btn btn-info btn-sm" title="Ver">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <a href="<%=request.getContextPath()%>/actualizarOrden?id=<%= orden.getIdOrden() %>" 
                                                   class="btn btn-warning btn-sm" title="Editar">
                                                    <i class="fas fa-edit"></i>
                                                </a>
                                            </div>
                                        </td>
                                    </tr>
                                <%
                                    }
                                %>
                            </tbody>
                        </table>
                    </div>
                <%
                    } else {
                %>
                    <div class="alert alert-info text-center">
                        <i class="fas fa-info-circle"></i> No hay órdenes registradas en el sistema.
                    </div>
                <%
                    }
                %>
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
    <script src="<%=request.getContextPath()%>/ajax/gestionGeneral.js"></script>
    <script src="<%=request.getContextPath()%>/ajax/buscarOrden.js"></script>
</body>
</html>