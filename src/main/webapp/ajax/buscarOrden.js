/**
 * AJAX 3 - Búsqueda de Orden por Estado
 * Veterinaria PetSalud
 */

// Función para buscar órdenes por estado
function buscarOrdenPorEstado(estado) {
    // Validar estado
    if (!estado || estado.trim() === '') {
        mostrarMensaje('Por favor seleccione un estado', 'warning');
        return;
    }
    
    // Mostrar loading
    mostrarLoading('resultadoBusquedaOrden');
    
    // Realizar petición AJAX
    fetch('buscarOrdenPorEstado?estado=' + encodeURIComponent(estado), {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error('Error en la búsqueda');
        }
        return response.json();
    })
    .then(data => {
        ocultarLoading('resultadoBusquedaOrden');
        
        if (data.success && data.ordenes && data.ordenes.length > 0) {
            mostrarResultadosOrdenes(data.ordenes, estado);
        } else {
            mostrarMensaje(data.message || 'No se encontraron órdenes', 'info');
            limpiarResultadoOrden();
        }
    })
    .catch(error => {
        ocultarLoading('resultadoBusquedaOrden');
        mostrarMensaje('Error al buscar órdenes: ' + error.message, 'danger');
        console.error('Error:', error);
    });
}

// Función para mostrar resultados de órdenes
function mostrarResultadosOrdenes(ordenes, estado) {
    const contenedor = document.getElementById('resultadoBusquedaOrden');
    
    if (!contenedor) {
        console.error('Contenedor resultadoBusquedaOrden no encontrado');
        return;
    }
    
    // Determinar color según estado
    let colorEstado = 'secondary';
    if (estado === 'PENDIENTE') colorEstado = 'warning';
    else if (estado === 'EN_PROCESO') colorEstado = 'info';
    else if (estado === 'COMPLETADA') colorEstado = 'success';
    else if (estado === 'CANCELADA') colorEstado = 'danger';
    
    let html = `
        <div class="card">
            <div class="card-header bg-${colorEstado} text-white">
                <i class="fas fa-clipboard-list"></i> Órdenes en Estado: ${estado} (${ordenes.length})
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-sm table-hover">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Fecha</th>
                                <th>Tipo Examen</th>
                                <th>Mascota</th>
                                <th>Veterinario</th>
                                <th>Prioridad</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
    `;
    
    ordenes.forEach(orden => {
        // Color de prioridad
        let badgePrioridad = 'secondary';
        if (orden.prioridad === 'ALTA') badgePrioridad = 'danger';
        else if (orden.prioridad === 'MEDIA') badgePrioridad = 'warning';
        else if (orden.prioridad === 'BAJA') badgePrioridad = 'info';
        
        html += `
            <tr>
                <td><strong>#${orden.idOrden}</strong></td>
                <td>${formatearFecha(orden.fechaOrden)}</td>
                <td>${orden.tipoExamen}</td>
                <td>${orden.nombreMascota || 'N/A'}</td>
                <td>${orden.nombreVeterinario || 'N/A'}</td>
                <td><span class="badge badge-${badgePrioridad}">${orden.prioridad}</span></td>
                <td>
                    <button class="btn btn-info btn-sm" 
                            onclick="verDetalleOrden(${orden.idOrden})" 
                            title="Ver Detalle">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-primary btn-sm" 
                            onclick="seleccionarOrden(${orden.idOrden}, '${orden.tipoExamen}')" 
                            title="Seleccionar">
                        <i class="fas fa-check"></i>
                    </button>
                </td>
            </tr>
        `;
    });
    
    html += `
                        </tbody>
                    </table>
                </div>
                <button class="btn btn-secondary btn-sm mt-2" onclick="limpiarResultadoOrden()">
                    <i class="fas fa-times"></i> Limpiar Búsqueda
                </button>
            </div>
        </div>
    `;
    
    contenedor.innerHTML = html;
}

// Función para limpiar resultado de búsqueda
function limpiarResultadoOrden() {
    const contenedor = document.getElementById('resultadoBusquedaOrden');
    if (contenedor) {
        contenedor.innerHTML = '';
    }
}

// Función para ver detalle de orden
function verDetalleOrden(idOrden) {
    window.location.href = 'verOrden?id=' + idOrden;
}

// Función para seleccionar orden
function seleccionarOrden(idOrden, tipoExamen) {
    // Rellenar campo oculto con ID
    const inputId = document.getElementById('idOrden');
    if (inputId) {
        inputId.value = idOrden;
    }
    
    // Rellenar campo visible
    const inputOrden = document.getElementById('ordenSeleccionada');
    if (inputOrden) {
        inputOrden.value = 'Orden #' + idOrden + ' - ' + tipoExamen;
    }
    
    mostrarMensaje('Orden seleccionada correctamente', 'success');
}

// Event listener para búsqueda
function configurarBusquedaOrden() {
    const selectEstado = document.getElementById('estadoBuscar');
    const btnBuscar = document.getElementById('btnBuscarOrden');
    
    if (btnBuscar) {
        btnBuscar.addEventListener('click', function() {
            const estado = selectEstado ? selectEstado.value : '';
            buscarOrdenPorEstado(estado);
        });
    }
    
    // Buscar automáticamente al cambiar el select
    if (selectEstado) {
        selectEstado.addEventListener('change', function() {
            if (this.value) {
                buscarOrdenPorEstado(this.value);
            } else {
                limpiarResultadoOrden();
            }
        });
    }
}

// Inicializar cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', configurarBusquedaOrden);