<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.BeanOrden" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Actualizar Orden - Veterinaria PetSalud</title>
    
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
                <li class="breadcrumb-item active">Actualizar Orden</li>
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

            BeanOrden orden = (BeanOrden) request.getAttribute("orden");
            
            if (orden == null) {
        %>
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i> No se encontró la orden a editar.
                <a href="<%=request.getContextPath()%>/listarOrdenes" class="alert-link">Volver al listado</a>
            </div>
        <%
            } else {
        %>

        <div class="card">
            <div class="card-header">
                <i class="fas fa-edit"></i> Actualizar Orden de Examen #<%= orden.getIdOrden() %>
            </div>
            <div class="card-body">
                <form action="<%=request.getContextPath()%>/actualizarOrden" method="post" id="formActualizarOrden">
                    <input type="hidden" name="idOrden" value="<%= orden.getIdOrden() %>">
                    <input type="hidden" name="idMascota" value="<%= orden.getIdMascota() %>">
                    <input type="hidden" name="idVeterinario" value="<%= orden.getIdVeterinario() %>">

                    <h5 class="mb-3"><i class="fas fa-flask"></i> Información del Examen</h5>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="tipoExamen" class="required">Tipo de Examen</label>
                                <select class="form-control" id="tipoExamen" name="tipoExamen" required>
                                    <option value="">Seleccione...</option>
                                    <option value="Hemograma Completo" <%= "Hemograma Completo".equals(orden.getTipoExamen()) ? "selected" : "" %>>Hemograma Completo</option>
                                    <option value="Perfil Bioquímico" <%= "Perfil Bioquímico".equals(orden.getTipoExamen()) ? "selected" : "" %>>Perfil Bioquímico</option>
                                    <option value="Urianálisis" <%= "Urianálisis".equals(orden.getTipoExamen()) ? "selected" : "" %>>Urianálisis</option>
                                    <option value="Coprologico" <%= "Coprologico".equals(orden.getTipoExamen()) ? "selected" : "" %>>Coprologico</option>
                                    <option value="Radiografía" <%= "Radiografía".equals(orden.getTipoExamen()) ? "selected" : "" %>>Radiografía</option>
                                    <option value="Ecografía" <%= "Ecografía".equals(orden.getTipoExamen()) ? "selected" : "" %>>Ecografía</option>
                                    <option value="Biopsia" <%= "Biopsia".equals(orden.getTipoExamen()) ? "selected" : "" %>>Biopsia</option>
                                    <option value="Cultivo" <%= "Cultivo".equals(orden.getTipoExamen()) ? "selected" : "" %>>Cultivo</option>
                                    <option value="PCR" <%= "PCR".equals(orden.getTipoExamen()) ? "selected" : "" %>>PCR</option>
                                    <option value="Otro" <%= "Otro".equals(orden.getTipoExamen()) ? "selected" : "" %>>Otro</option>
                                </select>
                            </div>
                        </div>

                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="prioridad" class="required">Prioridad</label>
                                <select class="form-control" id="prioridad" name="prioridad" required>
                                    <option value="BAJA" <%= "BAJA".equals(orden.getPrioridad()) ? "selected" : "" %>>Baja</option>
                                    <option value="NORMAL" <%= "NORMAL".equals(orden.getPrioridad()) ? "selected" : "" %>>Normal</option>
                                    <option value="ALTA" <%= "ALTA".equals(orden.getPrioridad()) ? "selected" : "" %>>Alta</option>
                                    <option value="URGENTE" <%= "URGENTE".equals(orden.getPrioridad()) ? "selected" : "" %>>Urgente</option>
                                </select>
                            </div>
                        </div>

                        <div class="col-md-3">
                            <div class="form-group">
                                <label for="estado" class="required">Estado</label>
                                <select class="form-control" id="estado" name="estado" required>
                                    <option value="PENDIENTE" <%= "PENDIENTE".equals(orden.getEstado()) ? "selected" : "" %>>Pendiente</option>
                                    <option value="EN_PROCESO" <%= "EN_PROCESO".equals(orden.getEstado()) ? "selected" : "" %>>En Proceso</option>
                                    <option value="COMPLETADA" <%= "COMPLETADA".equals(orden.getEstado()) ? "selected" : "" %>>Completada</option>
                                    <option value="CANCELADA" <%= "CANCELADA".equals(orden.getEstado()) ? "selected" : "" %>>Cancelada</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <h5 class="mb-3 mt-4"><i class="fas fa-paw"></i> Información de la Mascota</h5>
                    <div class="alert alert-info">
                        <strong>Mascota:</strong> <%= orden.getNombreMascota() != null ? orden.getNombreMascota() : "No especificado" %><br>
                        <strong>Especie:</strong> <%= orden.getEspecieMascota() != null ? orden.getEspecieMascota() : "No especificado" %>
                    </div>

                    <h5 class="mb-3 mt-4"><i class="fas fa-user-md"></i> Veterinario</h5>
                    <div class="alert alert-info">
                        <strong>Veterinario:</strong> <%= orden.getNombreVeterinario() != null ? orden.getNombreVeterinario() : "No especificado" %><br>
                        <strong>Especialidad:</strong> <%= orden.getEspecialidadVeterinario() != null ? orden.getEspecialidadVeterinario() : "No especificado" %>
                    </div>

                    <h5 class="mb-3 mt-4"><i class="fas fa-notes-medical"></i> Información Clínica</h5>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="sintomas">Síntomas</label>
                                <textarea class="form-control" id="sintomas" name="sintomas" 
                                          rows="3"><%= orden.getSintomas() != null ? orden.getSintomas() : "" %></textarea>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <div class="form-group">
                                <label for="diagnosticoPresuntivo">Diagnóstico Presuntivo</label>
                                <textarea class="form-control" id="diagnosticoPresuntivo" name="diagnosticoPresuntivo" 
                                          rows="3"><%= orden.getDiagnosticoPresuntivo() != null ? orden.getDiagnosticoPresuntivo() : "" %></textarea>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-md-12">
                            <div class="form-group">
                                <label for="observaciones">Observaciones Generales</label>
                                <textarea class="form-control" id="observaciones" name="observaciones" 
                                          rows="3"><%= orden.getObservaciones() != null ? orden.getObservaciones() : "" %></textarea>
                            </div>
                        </div>
                    </div>

                    <div class="form-group text-center mt-4">
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save"></i> Guardar Cambios
                        </button>
                        <a href="<%=request.getContextPath()%>/listarOrdenes" class="btn btn-secondary">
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
            $('#formActualizarOrden').on('submit', function(e) {
                return confirm('¿Está seguro de actualizar los datos de la orden?');
            });
        });
    </script>
</body>
</html>