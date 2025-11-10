<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="bean.BeanDueno" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bandeja de Dueños - Veterinaria PetSalud</title>
    
    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <!-- Estilos personalizados -->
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
                    <li class="nav-item active">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarDuenos">Dueños</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarMascotas">Mascotas</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarOrdenes">Órdenes</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container-fluid mt-4">
        <!-- Breadcrumb -->
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item active">Dueños</li>
            </ol>
        </nav>

        <!-- Mensajes -->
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
                <h2 class="page-title"><i class="fas fa-users"></i> Gestión de Dueños</h2>
            </div>
            <div class="col-md-6 text-right">
                <a href="<%=request.getContextPath()%>/agregarDueno" class="btn btn-success">
                    <i class="fas fa-plus"></i> Agregar Dueño
                </a>
            </div>
        </div>

        <!-- Card con la tabla -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-list"></i> Listado de Dueños
                <span class="badge badge-light float-right">
                    Total: <%= request.getAttribute("totalDuenos") != null ? request.getAttribute("totalDuenos") : 0 %>
                </span>
            </div>
            <div class="card-body">
                <%
                    @SuppressWarnings("unchecked")
                    List<BeanDueno> listaDuenos = (List<BeanDueno>) request.getAttribute("listaDuenos");
                    
                    if (listaDuenos != null && !listaDuenos.isEmpty()) {
                %>
                    <div class="table-responsive">
                        <table class="table table-hover" id="tablaDuenos">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>DNI</th>
                                    <th>Nombres</th>
                                    <th>Apellidos</th>
                                    <th>Teléfono</th>
                                    <th>Email</th>
                                    <th>Dirección</th>
                                    <th class="text-center">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    for (BeanDueno dueno : listaDuenos) {
                                %>
                                    <tr>
                                        <td><strong>#<%= dueno.getIdDueno() %></strong></td>
                                        <td><span class="badge badge-primary"><%= dueno.getDni() %></span></td>
                                        <td><i class="fas fa-user text-primary"></i> <%= dueno.getNombres() %></td>
                                        <td><%= dueno.getApellidos() %></td>
                                        <td><i class="fas fa-phone"></i> <%= dueno.getTelefono() != null ? dueno.getTelefono() : "N/A" %></td>
                                        <td>
                                            <% if (dueno.getEmail() != null && !dueno.getEmail().isEmpty()) { %>
                                                <i class="fas fa-envelope"></i> <%= dueno.getEmail() %>
                                            <% } else { %>
                                                N/A
                                            <% } %>
                                        </td>
                                        <td><%= dueno.getDireccion() != null ? dueno.getDireccion() : "N/A" %></td>
                                        <td class="text-center">
                                            <div class="btn-group-actions">
                                                <a href="<%=request.getContextPath()%>/verDueno?id=<%= dueno.getIdDueno() %>" 
                                                   class="btn btn-info btn-sm" title="Ver">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <a href="<%=request.getContextPath()%>/actualizarDueno?id=<%= dueno.getIdDueno() %>" 
                                                   class="btn btn-warning btn-sm" title="Editar">
                                                    <i class="fas fa-edit"></i>
                                                </a>
                                                <a href="<%=request.getContextPath()%>/eliminarDueno?id=<%= dueno.getIdDueno() %>" 
                                                   class="btn btn-danger btn-sm" title="Eliminar"
                                                   onclick="return confirm('¿Está seguro de eliminar a <%= dueno.getNombreCompleto() %>?')">
                                                    <i class="fas fa-trash"></i>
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
                        <i class="fas fa-info-circle"></i> No hay dueños registrados en el sistema.
                    </div>
                <%
                    }
                %>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud - Sistema de Gestión Veterinaria</p>
        </div>
    </footer>

    <!-- jQuery, Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Scripts personalizados -->
    <script src="<%=request.getContextPath()%>/ajax/gestionGeneral.js"></script>
    <script src="<%=request.getContextPath()%>/ajax/buscarDueno.js"></script>
</body>
</html>