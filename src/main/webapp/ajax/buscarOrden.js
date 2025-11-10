/**
 * AJAX 3 - Búsqueda de Orden por Estado
 * Veterinaria PetSalud
 */

// Función para buscar órdenes por estado
function buscarOrdenPorEstado(estado) {
    console.log(' Iniciando búsqueda de órdenes por estado:', estado);
    
    // Validar estado
    if (!estado || estado.trim() === '') {
        console.warn(' Estado vacío');
        mostrarMensaje('Por favor seleccione un estado', 'warning');
        return;
    }
    
    console.log(' Estado válido, mostrando loading...');
    // Mostrar loading
    mostrarLoading('resultadoBusquedaOrden');
    
    const url = 'buscarOrdenPorEstado?estado=' + encodeURIComponent(estado);
    console.log(' URL de petición:', url);
    
    // Realizar petición AJAX
    fetch(url, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => {
        console.log(' Respuesta recibida, status:', response.status);
        if (!response.ok) {
            throw new Error('Error en la búsqueda - Status: ' + response.status);
        }
        return response.json();
    })
    .then(data => {
        console.log(' Datos JSON recibidos:', data);
        ocultarLoading('resultadoBusquedaOrden');
        
        if (data.success && data.datos && data.datos.length > 0) {
            console.log(' Órdenes encontradas:', data.datos.length);
            mostrarResultadosOrdenes(data.datos, estado);
        } else {
            console.warn(' No se encontraron órdenes o error:', data.message);
            mostrarMensaje(data.message || 'No se encontraron órdenes', 'info');
            limpiarResultadoOrden();
        }
    })
    .catch(error => {
        console.error(' Error en la petición:', error);
        ocultarLoading('resultadoBusquedaOrden');
        mostrarMensaje('Error al buscar órdenes: ' + error.message, 'danger');
    });
}

// Función para mostrar resultados de órdenes
function mostrarResultadosOrdenes(ordenes, estado) {
    const contenedor = document.getElementById('resultadoBusquedaOrden');
    
    if (!contenedor) {
        console.error('Contenedor resultadoBusquedaOrden no encontrado');
        return;
    }
    
    // Normalizar estado para comparación
    const estadoNorm = estado ? estado.toUpperCase().replace(/ /g, '_') : '';
    
    // Determinar color según estado
    let colorEstado = 'secondary';
    if (estadoNorm === 'PENDIENTE') colorEstado = 'warning';
    else if (estadoNorm === 'EN_PROCESO') colorEstado = 'info';
    else if (estadoNorm === 'COMPLETADO' || estadoNorm === 'COMPLETADA') colorEstado = 'success';
    else if (estadoNorm === 'CANCELADO' || estadoNorm === 'CANCELADA') colorEstado = 'danger';
    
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
        // Normalizar prioridad para comparación
        const prioridadNorm = orden.prioridad ? orden.prioridad.toUpperCase() : '';
        
        // Color de prioridad
        let badgePrioridad = 'secondary';
        if (prioridadNorm === 'ALTA' || prioridadNorm === 'URGENTE') badgePrioridad = 'danger';
        else if (prioridadNorm === 'MEDIA' || prioridadNorm === 'NORMAL') badgePrioridad = 'warning';
        else if (prioridadNorm === 'BAJA') badgePrioridad = 'info';
        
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
    console.log(' Configurando búsqueda de órdenes...');
    const selectEstado = document.getElementById('estadoBuscar');
    const btnBuscar = document.getElementById('btnBuscarOrden');
    
    console.log('Select encontrado:', selectEstado ? 'SÍ' : 'NO');
    console.log('Botón encontrado:', btnBuscar ? 'SÍ' : 'NO');
    
    if (btnBuscar) {
        btnBuscar.addEventListener('click', function() {
            const estado = selectEstado ? selectEstado.value : '';
            console.log(' Click en buscar, estado seleccionado:', estado);
            buscarOrdenPorEstado(estado);
        });
        console.log(' Event listener agregado al botón');
    } else {
        console.error(' Botón btnBuscarOrden no encontrado');
    }
    
    // Buscar automáticamente al cambiar el select
    if (selectEstado) {
        selectEstado.addEventListener('change', function() {
            if (this.value) {
                console.log(' Cambio en select, estado seleccionado:', this.value);
                buscarOrdenPorEstado(this.value);
            } else {
                limpiarResultadoOrden();
            }
        });
    }
}

// Inicializar cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', configurarBusquedaOrden);