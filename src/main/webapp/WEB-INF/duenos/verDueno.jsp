<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanDueno" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ver Dueño - Veterinaria PetSalud</title>
    
    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <!-- Estilos personalizados -->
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
        <!-- Breadcrumb -->
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarDuenos">Dueños</a></li>
                <li class="breadcrumb-item active">Detalle de Dueño</li>
            </ol>
        </nav>

        <%
            BeanDueno dueno = (BeanDueno) request.getAttribute("dueno");
            
            if (dueno == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró el dueño solicitado.
                <a href="<%=request.getContextPath()%>/listarDuenos" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
        %>

        <!-- Card de Información del Dueño -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-user"></i> Información del Dueño
                <span class="badge badge-primary float-right">ID: <%= dueno.getIdDueno() %></span>
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-6">
                        <div class="info-row">
                            <div class="info-label">DNI:</div>
                            <div class="info-value"><%= dueno.getDni() %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Nombres:</div>
                            <div class="info-value"><%= dueno.getNombres() %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Apellidos:</div>
                            <div class="info-value"><%= dueno.getApellidos() %></div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Nombre Completo:</div>
                            <div class="info-value"><strong><%= dueno.getNombreCompleto() %></strong></div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <div class="info-row">
                            <div class="info-label">Teléfono:</div>
                            <div class="info-value">
                                <%= dueno.getTelefono() != null ? dueno.getTelefono() : "No registrado" %>
                            </div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Email:</div>
                            <div class="info-value">
                                <%= dueno.getEmail() != null ? dueno.getEmail() : "No registrado" %>
                            </div>
                        </div>
                        
                        <div class="info-row">
                            <div class="info-label">Dirección:</div>
                            <div class="info-value">
                                <%= dueno.getDireccion() != null ? dueno.getDireccion() : "No registrado" %>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Botones de Acción -->
                <div class="text-center mt-4">
                    <a href="<%=request.getContextPath()%>/actualizarDueno?id=<%= dueno.getIdDueno() %>" 
                       class="btn btn-warning">
                        <i class="fas fa-edit"></i> Editar
                    </a>
                    <a href="<%=request.getContextPath()%>/listarDuenos" class="btn btn-secondary">
                        <i class="fas fa-arrow-left"></i> Volver al Listado
                    </a>
                    <button onclick="window.print()" class="btn btn-info">
                        <i class="fas fa-print"></i> Imprimir
                    </button>
                </div>
            </div>
        </div>

        <!-- Card de Mascotas (opcional, para futuro) -->
        <div class="card mt-4">
            <div class="card-header">
                <i class="fas fa-paw"></i> Mascotas Registradas
            </div>
            <div class="card-body">
                <div class="alert alert-info text-center">
                    <i class="fas fa-info-circle"></i> Información de mascotas próximamente...
                </div>
            </div>
        </div>

        <%
            }
        %>
    </div>

    <!-- Footer -->
    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <!-- jQuery, Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>