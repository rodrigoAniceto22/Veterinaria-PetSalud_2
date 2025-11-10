<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanMascota" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Actualizar Mascota - Veterinaria PetSalud</title>
    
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
        </div>
    </nav>

    <div class="container mt-4">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/index.jsp">Inicio</a></li>
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarMascotas">Mascotas</a></li>
                <li class="breadcrumb-item active">Actualizar Mascota</li>
            </ol>
        </nav>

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

            BeanMascota mascota = (BeanMascota) request.getAttribute("mascota");
            
            if (mascota == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró la mascota a editar.
                <a href="<%=request.getContextPath()%>/listarMascotas" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
        %>

        <div class="card">
            <div class="card-header">
                <i class="fas fa-edit"></i> Actualizar Datos de la Mascota
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/actualizarMascota" method="post" id="formActualizarMascota">
                    <input type="hidden" name="idMascota" value="<%= mascota.getIdMascota() %>">
                    <input type="hidden" name="idDueno" value="<%= mascota.getIdDueno() %>">

                    <h5 class="mb-3"><i class="fas fa-info-circle"></i> Información Básica</h5>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="nombre" class="required">Nombre de la Mascota</label>
                                <input type="text" class="form-control" id="nombre" name="nombre" 
                                       value="<%= mascota.getNombre() %>" required>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="especie" class="required">Especie</label>
                                <select class="form-control" id="especie" name="especie" required>
                                    <option value="">Seleccione...</option>
                                    <option value="Perro" <%= "Perro".equals(mascota.getEspecie()) ? "selected" : "" %>>Perro</option>
                                    <option value="Gato" <%= "Gato".equals(mascota.getEspecie()) ? "selected" : "" %>>Gato</option>
                                    <option value="Ave" <%= "Ave".equals(mascota.getEspecie()) ? "selected" : "" %>>Ave</option>
                                    <option value="Conejo" <%= "Conejo".equals(mascota.getEspecie()) ? "selected" : "" %>>Conejo</option>
                                    <option value="Hámster" <%= "Hámster".equals(mascota.getEspecie()) ? "selected" : "" %>>Hámster</option>
                                    <option value="Otro" <%= "Otro".equals(mascota.getEspecie()) ? "selected" : "" %>>Otro</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="raza">Raza</label>
                                <input type="text" class="form-control" id="raza" name="raza" 
                                       value="<%= mascota.getRaza() != null ? mascota.getRaza() : "" %>">
                            </div>
                        </div>

                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="color">Color</label>
                                <input type="text" class="form-control" id="color" name="color" 
                                       value="<%= mascota.getColor() != null ? mascota.getColor() : "" %>">
                            </div>
                        </div>
                    </div>

                    <h5 class="mb-3 mt-4"><i class="fas fa-weight"></i> Datos Físicos</h5>
                    <div class="row">
                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="edad" class="required">Edad (años)</label>
                                <input type="number" class="form-control" id="edad" name="edad" 
                                       value="<%= mascota.getEdad() %>" min="0" max="30" required>
                            </div>
                        </div>

                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="sexo" class="required">Sexo</label>
                                <select class="form-control" id="sexo" name="sexo" required>
                                    <option value="">Seleccione...</option>
                                    <option value="M" <%= "M".equals(mascota.getSexo()) ? "selected" : "" %>>Macho</option>
                                    <option value="H" <%= "H".equals(mascota.getSexo()) ? "selected" : "" %>>Hembra</option>
                                </select>
                            </div>
                        </div>

                        <div class="col-md-4">
                            <div class="form-group">
                                <label for="peso" class="required">Peso (kg)</label>
                                <input type="number" class="form-control" id="peso" name="peso" 
                                       value="<%= mascota.getPeso() %>" min="0" step="0.1" required>
                            </div>
                        </div>
                    </div>

                    <h5 class="mb-3 mt-4"><i class="fas fa-user"></i> Dueño Actual</h5>
                    <div class="alert alert-info">
                        <i class="fas fa-info-circle"></i> 
                        Dueño: <strong><%= mascota.getNombreDueno() != null ? mascota.getNombreDueno() : "No especificado" %></strong>
                    </div>

                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="observaciones">Observaciones</label>
                                <textarea class="form-control" id="observaciones" name="observaciones" 
                                          rows="3"><%= mascota.getObservaciones() != null ? mascota.getObservaciones() : "" %></textarea>
                            </div>
                        </div>
                    </div>

                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save"></i> Guardar Cambios
                        </button>
                        <a href="<%=request.getContextPath()%>/listarMascotas" class="btn btn-secondary">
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

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        $(document).ready(function() {
            $('#formActualizarMascota').on('submit', function(e) {
                return confirm('¿Está seguro de actualizar los datos de la mascota?');
            });
        });
    </script>
</body>
</html>