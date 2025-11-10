<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanMascota" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ver Mascota - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .info-row {
            border-bottom: 1px solid #e9ecef;
            padding: 15px 0;
        }
        .info-row:last-child {
            border-bottom: none;
        }
        .info-label {
            font-weight: 600;
            color: #495057;
        }
        .info-value {
            color: #212529;
        }
        .mascota-header {
            background: linear-gradient(135deg, #28a745 0%, #20c997 100%);
            color: white;
            padding: 30px;
            border-radius: 10px;
            margin-bottom: 20px;
            text-align: center;
        }
        .mascota-header h2 {
            color: white;
            margin: 0;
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
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarMascotas">Mascotas</a></li>
                <li class="breadcrumb-item active">Detalle de Mascota</li>
            </ol>
        </nav>

        <%
            BeanMascota mascota = (BeanMascota) request.getAttribute("mascota");
            
            if (mascota == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró la mascota solicitada.
                <a href="<%=request.getContextPath()%>/listarMascotas" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
        %>

        <!-- Header de Mascota -->
        <div class="mascota-header">
            <i class="fas fa-paw fa-3x mb-3"></i>
            <h2><%= mascota.getNombre() %></h2>
            <p class="mb-0">
                <% if ("M".equalsIgnoreCase(mascota.getSexo())) { %>
                    <i class="fas fa-mars"></i>
                <% } else { %>
                    <i class="fas fa-venus"></i>
                <% } %>
                <%= mascota.getEspecie() %> | <%= mascota.getEdad() %> año(s)
            </p>
        </div>

        <div class="row">
            <!-- Información General -->
            <div class="col-md-6">
                <div class="card mb-4">
                    <div class="card-header">
                        <i class="fas fa-info-circle"></i> Información General
                    </div>
                    <div class="card-body">
                        <div class="info-row">
                            <div class="info-label">ID:</div>
                            <div class="info-value"><strong>#<%= mascota.getIdMascota() %></strong></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Nombre:</div>
                            <div class="info-value"><%= mascota.getNombre() %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Especie:</div>
                            <div class="info-value"><%= mascota.getEspecie() %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Raza:</div>
                            <div class="info-value"><%= mascota.getRaza() != null ? mascota.getRaza() : "No especificado" %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Color:</div>
                            <div class="info-value"><%= mascota.getColor() != null ? mascota.getColor() : "No especificado" %></div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Datos Físicos -->
            <div class="col-md-6">
                <div class="card mb-4">
                    <div class="card-header">
                        <i class="fas fa-weight"></i> Datos Físicos
                    </div>
                    <div class="card-body">
                        <div class="info-row">
                            <div class="info-label">Edad:</div>
                            <div class="info-value"><%= mascota.getEdad() %> año(s)</div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Sexo:</div>
                            <div class="info-value">
                                <% if ("M".equalsIgnoreCase(mascota.getSexo())) { %>
                                    <i class="fas fa-mars text-primary"></i> Macho
                                <% } else if ("H".equalsIgnoreCase(mascota.getSexo())) { %>
                                    <i class="fas fa-venus text-danger"></i> Hembra
                                <% } else { %>
                                    <%= mascota.getSexo() %>
                                <% } %>
                            </div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Peso:</div>
                            <div class="info-value"><%= mascota.getPeso() %> kg</div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Información del Dueño -->
        <div class="card mb-4">
            <div class="card-header">
                <i class="fas fa-user"></i> Información del Dueño
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-6">
                        <div class="info-row">
                            <div class="info-label">Nombre del Dueño:</div>
                            <div class="info-value">
                                <%= mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "No especificado" %>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="info-row">
                            <div class="info-label">DNI del Dueño:</div>
                            <div class="info-value">
                                <%= mascota.getDniDueno() != null ? mascota.getDniDueno() : "No especificado" %>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Observaciones -->
        <% if (mascota.getObservaciones() != null && !mascota.getObservaciones().isEmpty()) { %>
        <div class="card mb-4">
            <div class="card-header">
                <i class="fas fa-sticky-note"></i> Observaciones
            </div>
            <div class="card-body">
                <p class="mb-0"><%= mascota.getObservaciones() %></p>
            </div>
        </div>
        <% } %>

        <!-- Botones de Acción -->
        <div class="text-center mb-4">
            <a href="<%=request.getContextPath()%>/actualizarMascota?id=<%= mascota.getIdMascota() %>" 
               class="btn btn-warning">
                <i class="fas fa-edit"></i> Editar
            </a>
            <a href="<%=request.getContextPath()%>/listarMascotas" class="btn btn-secondary">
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