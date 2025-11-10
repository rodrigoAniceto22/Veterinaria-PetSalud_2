<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="bean.BeanDueno" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Mascota - Veterinaria PetSalud</title>
    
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
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarMascotas">Mascotas</a></li>
                <li class="breadcrumb-item active">Registrar Mascota</li>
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
                <i class="fas fa-dog"></i> Registrar Nueva Mascota
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/agregarMascota" method="post" id="formRegistrarMascota">
                    
                    <!-- Sección: Información Básica -->
                    <h5 class="mb-3"><i class="fas fa-info-circle"></i> Información Básica</h5>
                    <div class="row">
                        <!-- Nombre -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="nombre" class="required">Nombre de la Mascota</label>
                                <input type="text" class="form-control" id="nombre" name="nombre" 
                                       placeholder="Ej: Max, Luna, Rocky" required>
                            </div>
                        </div>

                        <!-- Especie -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="especie" class="required">Especie</label>
                                <select class="form-control" id="especie" name="especie" required>
                                    <option value="">Seleccione...</option>
                                    <option value="Perro">Perro</option>
                                    <option value="Gato">Gato</option>
                                    <option value="Ave">Ave</option>
                                    <option value="Conejo">Conejo</option>
                                    <option value="Hámster">Hámster</option>
                                    <option value="Otro">Otro</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <!-- Raza -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="raza">Raza</label>
                                <input type="text" class="form-control" id="raza" name="raza" 
                                       placeholder="Ej: Labrador, Persa, Mestizo">
                                <small class="form-text text-muted">Opcional</small>
                            </div>
                        </div>

                        <!-- Color -->
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="color">Color</label>
                                <input type="text" class="form-control" id="color" name="color" 
                                       placeholder="Ej: Negro, Blanco, Marrón">
                            </div>
                        </div>
                    </div>

                    <!-- Sección: Datos Físicos -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-weight"></i> Datos Físicos</h5>
                    <div class="row">
                        <!-- Edad -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="edad" class="required">Edad (años)</label>
                                <input type="number" class="form-control" id="edad" name="edad" 
                                       min="0" max="30" placeholder="0" required>
                            </div>
                        </div>

                        <!-- Sexo -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="sexo" class="required">Sexo</label>
                                <select class="form-control" id="sexo" name="sexo" required>
                                    <option value="">Seleccione...</option>
                                    <option value="M">Macho</option>
                                    <option value="H">Hembra</option>
                                </select>
                            </div>
                        </div>

                        <!-- Peso -->
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="peso" class="required">Peso (kg)</label>
                                <input type="number" class="form-control" id="peso" name="peso" 
                                       min="0" step="0.1" placeholder="0.0" required>
                            </div>
                        </div>
                    </div>

                    <!-- Sección: Dueño -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-user"></i> Información del Dueño</h5>
                    
                    <!-- Búsqueda de Dueño -->
                    <div class="card bg-light mb-3">
                        <div class="card-body">
                            <div class="row">
                                <div class="col-md-8">
                                    <input type="text" class="form-control" id="dniBuscar" 
                                           placeholder="Buscar dueño por DNI" maxlength="8">
                                </div>
                                <div class="col-md-4">
                                    <button type="button" class="btn btn-info btn-block" id="btnBuscarDueno">
                                        <i class="fas fa-search"></i> Buscar Dueño
                                    </button>
                                </div>
                            </div>
                            <div id="resultadoBusquedaDueno" class="mt-3"></div>
                        </div>
                    </div>

                    <div class="row">
                        <!-- ID Dueño (oculto) -->
                        <input type="hidden" id="idDueno" name="idDueno" required>
                        
                        <!-- Dueño seleccionado -->
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="nombreDueno" class="required">Dueño Seleccionado</label>
                                <input type="text" class="form-control" id="nombreDueno" 
                                       placeholder="Busque y seleccione un dueño" readonly required>
                            </div>
                        </div>
                    </div>

                    <!-- Observaciones -->
                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="observaciones">Observaciones</label>
                                <textarea class="form-control" id="observaciones" name="observaciones" 
                                          rows="3" placeholder="Información adicional sobre la mascota"></textarea>
                            </div>
                        </div>
                    </div>

                    <!-- Botones de Acción -->
                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-success">
                            <i class="fas fa-save"></i> Registrar Mascota
                        </button>
                        <a href="<%=request.getContextPath()%>/listarMascotas" class="btn btn-secondary">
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
    
    <!-- Scripts AJAX -->
    <script src="<%=request.getContextPath()%>/ajax/gestionGeneral.js"></script>
    <script src="<%=request.getContextPath()%>/ajax/buscarDueno.js"></script>
    
    <!-- Validación del formulario -->
    <script>
        $(document).ready(function() {
            // Validación antes de enviar
            $('#formRegistrarMascota').on('submit', function(e) {
                var idDueno = $('#idDueno').val();
                
                if (!idDueno || idDueno.trim() === '') {
                    e.preventDefault();
                    alert('Debe seleccionar un dueño para la mascota');
                    $('#dniBuscar').focus();
                    return false;
                }
            });
        });
    </script>
</body>
</html>