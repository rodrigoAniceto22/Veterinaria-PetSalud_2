<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Dueño - Veterinaria PetSalud</title>
    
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
                <li class="breadcrumb-item active">Registrar Dueño</li>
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
        %>

        <!-- Formulario de Registro -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-user-plus"></i> Registrar Nuevo Dueño
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/agregarDueno" method="post" id="formRegistrarDueno">
                    
                    <!-- Sección: Información Personal -->
                    <h5 class="mb-3"><i class="fas fa-id-card"></i> Información Personal</h5>
                    <div class="row">
                        <!-- DNI -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="dni" class="required">DNI</label>
                                <input type="text" class="form-control" id="dni" name="dni" 
                                       placeholder="Ej: 12345678" maxlength="8" required>
                                <small class="form-text text-muted">8 dígitos</small>
                            </div>
                        </div>

                        <!-- Nombres -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="nombres" class="required">Nombres</label>
                                <input type="text" class="form-control" id="nombres" name="nombres" 
                                       placeholder="Ej: Juan Carlos" required>
                            </div>
                        </div>

                        <!-- Apellidos -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="apellidos" class="required">Apellidos</label>
                                <input type="text" class="form-control" id="apellidos" name="apellidos" 
                                       placeholder="Ej: Pérez García" required>
                            </div>
                        </div>
                    </div>

                    <!-- Sección: Información de Contacto -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-phone"></i> Información de Contacto</h5>
                    <div class="row">
                        <!-- Teléfono -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="telefono">Teléfono</label>
                                <input type="text" class="form-control" id="telefono" name="telefono" 
                                       placeholder="Ej: 987654321" maxlength="9">
                                <small class="form-text text-muted">Opcional - 9 dígitos</small>
                            </div>
                        </div>

                        <!-- Email -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="email">Email</label>
                                <input type="email" class="form-control" id="email" name="email" 
                                       placeholder="Ej: ejemplo@correo.com">
                                <small class="form-text text-muted">Opcional</small>
                            </div>
                        </div>
                    </div>

                    <!-- Dirección -->
                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="direccion">Dirección</label>
                                <textarea class="form-control" id="direccion" name="direccion" 
                                          rows="2" placeholder="Ej: Av. Principal 123, Lima"></textarea>
                                <small class="form-text text-muted">Opcional</small>
                            </div>
                        </div>
                    </div>

                    <!-- Botones de Acción -->
                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-success">
                            <i class="fas fa-save"></i> Registrar Dueño
                        </button>
                        <a href="<%=request.getContextPath()%>/listarDuenos" class="btn btn-secondary">
                            <i class="fas fa-times"></i> Cancelar
                        </a>
                    </div>
                </form>
            </div>
        </div>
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
            // Validar DNI en tiempo real
            $('#dni').on('input', function() {
                var dni = $(this).val();
                if (dni.length > 0 && !/^\d+$/.test(dni)) {
                    $(this).addClass('is-invalid');
                } else {
                    $(this).removeClass('is-invalid');
                }
            });

            // Validar teléfono en tiempo real
            $('#telefono').on('input', function() {
                var telefono = $(this).val();
                if (telefono.length > 0 && !/^\d+$/.test(telefono)) {
                    $(this).addClass('is-invalid');
                } else {
                    $(this).removeClass('is-invalid');
                }
            });

            // Validación antes de enviar
            $('#formRegistrarDueno').on('submit', function(e) {
                var dni = $('#dni').val();
                
                if (dni.length !== 8 || !/^\d{8}$/.test(dni)) {
                    e.preventDefault();
                    alert('El DNI debe tener exactamente 8 dígitos');
                    $('#dni').focus();
                    return false;
                }
            });
        });
    </script>
</body>
</html>