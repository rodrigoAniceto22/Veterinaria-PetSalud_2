<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanDueno" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Actualizar Dueño - Veterinaria PetSalud</title>
    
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
        </div>
    </nav>

    <div class="container mt-4">
        <!-- Breadcrumb -->
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarDuenos">Dueños</a></li>
                <li class="breadcrumb-item active">Actualizar Dueño</li>
            </ol>
        </nav>

        <!-- Mensajes de Error -->
        <%
            String error = (String) request.getAttribute("error");
            if (error != null && !error.isEmpty()) {
        %>
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> <%= error %>
                <button type="button" class="close" data-dismiss="alert">&times;</button>
            </div>
        <%
            }

            BeanDueno dueno = (BeanDueno) request.getAttribute("dueno");
            
            if (dueno == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró el dueño a editar.
                <a href="<%=request.getContextPath()%>/listarDuenos" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
        %>

        <!-- Formulario de Actualización -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-user-edit"></i> Actualizar Datos del Dueño
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/actualizarDueno" method="post" id="formActualizarDueno">
                    <!-- ID oculto -->
                    <input type="hidden" name="idDueno" value="<%= dueno.getIdDueno() %>">

                    <div class="row">
                        <!-- DNI -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="dni" class="required">DNI</label>
                                <input type="text" class="form-control" id="dni" name="dni" 
                                       value="<%= dueno.getDni() %>"
                                       maxlength="8" pattern="[0-9]{8}" required>
                                <small class="form-text text-muted">8 dígitos numéricos</small>
                            </div>
                        </div>

                        <!-- Nombres -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="nombres" class="required">Nombres</label>
                                <input type="text" class="form-control" id="nombres" name="nombres" 
                                       value="<%= dueno.getNombres() %>" required>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <!-- Apellidos -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="apellidos" class="required">Apellidos</label>
                                <input type="text" class="form-control" id="apellidos" name="apellidos" 
                                       value="<%= dueno.getApellidos() %>" required>
                            </div>
                        </div>

                        <!-- Teléfono -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="telefono">Teléfono</label>
                                <input type="tel" class="form-control" id="telefono" name="telefono" 
                                       value="<%= dueno.getTelefono() != null ? dueno.getTelefono() : "" %>"
                                       maxlength="9" pattern="[0-9]{9}">
                                <small class="form-text text-muted">9 dígitos</small>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <!-- Email -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="email">Email</label>
                                <input type="email" class="form-control" id="email" name="email" 
                                       value="<%= dueno.getEmail() != null ? dueno.getEmail() : "" %>">
                            </div>
                        </div>

                        <!-- Dirección -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="direccion">Dirección</label>
                                <input type="text" class="form-control" id="direccion" name="direccion" 
                                       value="<%= dueno.getDireccion() != null ? dueno.getDireccion() : "" %>">
                            </div>
                        </div>
                    </div>

                    <!-- Botones de Acción -->
                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save"></i> Guardar Cambios
                        </button>
                        <a href="<%=request.getContextPath()%>/listarDuenos" class="btn btn-secondary">
                            <i class="fas fa-times"></i> Cancelar
                        </a>
                    </div>
                </form>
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
    
    <!-- Validación del formulario -->
    <script>
        $(document).ready(function() {
            // Validar solo números en DNI
            $('#dni').on('input', function() {
                this.value = this.value.replace(/[^0-9]/g, '');
            });

            // Validar solo números en teléfono
            $('#telefono').on('input', function() {
                this.value = this.value.replace(/[^0-9]/g, '');
            });

            // Validación antes de enviar
            $('#formActualizarDueno').on('submit', function(e) {
                var dni = $('#dni').val();
                var telefono = $('#telefono').val();

                if (dni.length !== 8) {
                    e.preventDefault();
                    alert('El DNI debe tener exactamente 8 dígitos');
                    $('#dni').focus();
                    return false;
                }

                if (telefono && telefono.length !== 9) {
                    e.preventDefault();
                    alert('El teléfono debe tener exactamente 9 dígitos');
                    $('#telefono').focus();
                    return false;
                }

                return confirm('¿Está seguro de actualizar los datos del dueño?');
            });
        });
    </script>
</body>
</html>