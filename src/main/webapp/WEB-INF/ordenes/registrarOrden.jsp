<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Orden - Veterinaria PetSalud</title>
    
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
                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/listarOrdenes">Órdenes</a></li>
                <li class="breadcrumb-item active">Registrar Orden</li>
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
        %>

        <div class="card">
            <div class="card-header">
                <i class="fas fa-file-medical"></i> Registrar Nueva Orden de Examen
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/agregarOrden" method="post" id="formRegistrarOrden">
                    
                    <!-- Información del Examen -->
                    <h5 class="mb-3"><i class="fas fa-flask"></i> Información del Examen</h5>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="tipoExamen" class="required">Tipo de Examen</label>
                                <select class="form-control" id="tipoExamen" name="tipoExamen" required>
                                    <option value="">Seleccione...</option>
                                    <option value="Hemograma Completo">Hemograma Completo</option>
                                    <option value="Perfil Bioquímico">Perfil Bioquímico</option>
                                    <option value="Urianálisis">Urianálisis</option>
                                    <option value="Coprologico">Coprologico</option>
                                    <option value="Radiografía">Radiografía</option>
                                    <option value="Ecografía">Ecografía</option>
                                    <option value="Biopsia">Biopsia</option>
                                    <option value="Cultivo">Cultivo</option>
                                    <option value="PCR">PCR</option>
                                    <option value="Otro">Otro</option>
                                </select>
                            </div>
                        </div>

                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="prioridad" class="required">Prioridad</label>
                                <select class="form-control" id="prioridad" name="prioridad" required>
                                    <option value="">Seleccione...</option>
                                    <option value="BAJA">Baja</option>
                                    <option value="NORMAL" selected>Normal</option>
                                    <option value="ALTA">Alta</option>
                                    <option value="URGENTE">Urgente</option>
                                </select>
                            </div>
                        </div>

                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="estado" class="required">Estado</label>
                                <select class="form-control" id="estado" name="estado" required>
                                    <option value="PENDIENTE" selected>Pendiente</option>
                                    <option value="EN_PROCESO">En Proceso</option>
                                    <option value="COMPLETADA">Completada</option>
                                    <option value="CANCELADA">Cancelada</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <!-- Búsqueda de Mascota -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-paw"></i> Seleccionar Mascota</h5>
                    <div class="card bg-light mb-3">
                        <div class="card-body">
                            <div class="row">
                                <div class="col-md-8">
                                    <input type="text" class="form-control" id="nombreBuscar" 
                                           placeholder="Buscar mascota por nombre">
                                </div>
                                <div class="col-md-4">
                                    <button type="button" class="btn btn-info btn-block" id="btnBuscarMascota">
                                        <i class="fas fa-search"></i> Buscar Mascota
                                    </button>
                                </div>
                            </div>
                            <div id="resultadoBusquedaMascota" class="mt-3"></div>
                        </div>
                    </div>

                    <input type="hidden" id="idMascota" name="idMascota" required>
                    <div class="form-group">
                        <label for="nombreMascota" class="required">Mascota Seleccionada</label>
                        <input type="text" class="form-control" id="nombreMascota" 
                               placeholder="Busque y seleccione una mascota" readonly required>
                    </div>

                    <!-- Información del Veterinario -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-user-md"></i> Veterinario</h5>
                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="idVeterinario" class="required">Veterinario Solicitante</label>
                                <select class="form-control" id="idVeterinario" name="idVeterinario" required>
                                    <option value="">Seleccione un veterinario...</option>
                                    <option value="1">Dr. Juan Pérez - Clínica General</option>
                                    <option value="2">Dra. María García - Especialista en Felinos</option>
                                    <option value="3">Dr. Carlos López - Cirugía</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <!-- Información Clínica -->
                    <h5 class="mb-3 mt-4"><i class="fas fa-notes-medical"></i> Información Clínica</h5>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="sintomas">Síntomas</label>
                                <textarea class="form-control" id="sintomas" name="sintomas" 
                                          rows="3" placeholder="Describa los síntomas presentados"></textarea>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="diagnosticoPresuntivo">Diagnóstico Presuntivo</label>
                                <textarea class="form-control" id="diagnosticoPresuntivo" name="diagnosticoPresuntivo" 
                                          rows="3" placeholder="Diagnóstico preliminar"></textarea>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="observaciones">Observaciones Generales</label>
                                <textarea class="form-control" id="observaciones" name="observaciones" 
                                          rows="3" placeholder="Información adicional relevante"></textarea>
                            </div>
                        </div>
                    </div>

                    <!-- Botones de Acción -->
                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-success">
                            <i class="fas fa-save"></i> Registrar Orden
                        </button>
                        <a href="<%=request.getContextPath()%>/listarOrdenes" class="btn btn-secondary">
                            <i class="fas fa-times"></i> Cancelar
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <footer class="footer mt-5">
        <div class="container">
            <p class="mb-0">&copy; 2024 Veterinaria PetSalud</p>
        </div>
    </footer>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="<%=request.getContextPath()%>/ajax/gestionGeneral.js"></script>
    <script src="<%=request.getContextPath()%>/ajax/buscarMascota.js"></script>
    
    <script>
        $(document).ready(function() {
            $('#formRegistrarOrden').on('submit', function(e) {
                var idMascota = $('#idMascota').val();
                
                if (!idMascota || idMascota.trim() === '') {
                    e.preventDefault();
                    alert('Debe seleccionar una mascota para la orden');
                    return false;
                }
            });
        });
    </script>
</body>
</html>