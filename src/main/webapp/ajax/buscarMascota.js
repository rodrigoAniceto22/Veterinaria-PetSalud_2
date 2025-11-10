/**
 * AJAX 2 - Búsqueda de Mascota por Nombre
 * Veterinaria PetSalud
 */

// Función para buscar mascota por nombre
function buscarMascotaPorNombre(nombre) {
    console.log(' Iniciando búsqueda de mascotas por nombre:', nombre);
    
    // Validar nombre
    if (!nombre || nombre.trim() === '') {
        console.warn(' Nombre vacío');
        mostrarMensaje('Por favor ingrese un nombre', 'warning');
        return;
    }
    
    // Limpiar nombre
    nombre = nombre.trim();
    console.log(' Nombre válido, mostrando loading...');
    
    // Mostrar loading
    mostrarLoading('resultadoBusquedaMascota');
    
    const url = 'buscarMascotaPorNombre?nombre=' + encodeURIComponent(nombre);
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
        ocultarLoading('resultadoBusquedaMascota');
        
        // Intentar con data.datos primero, luego data.mascotas
        const mascotas = data.datos || data.mascotas || [];
        
        if (data.success && mascotas.length > 0) {
            console.log(' Mascotas encontradas:', mascotas.length);
            mostrarResultadosMascotas(mascotas);
        } else {
            console.warn(' No se encontraron mascotas o error:', data.message);
            mostrarMensaje(data.message || 'No se encontraron mascotas', 'info');
            limpiarResultadoMascota();
        }
    })
    .catch(error => {
        console.error(' Error en la petición:', error);
        ocultarLoading('resultadoBusquedaMascota');
        mostrarMensaje('Error al buscar mascota: ' + error.message, 'danger');
    });
}

// Función para mostrar resultados de mascotas (puede haber múltiples)
function mostrarResultadosMascotas(mascotas) {
    const contenedor = document.getElementById('resultadoBusquedaMascota');
    
    if (!contenedor) {
        console.error('Contenedor resultadoBusquedaMascota no encontrado');
        return;
    }
    
    let html = `
        <div class="card">
            <div class="card-header bg-info text-white">
                <i class="fas fa-paw"></i> Mascotas Encontradas (${mascotas.length})
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-sm table-hover">
                        <thead>
                            <tr>
                                <th>Nombre</th>
                                <th>Especie</th>
                                <th>Raza</th>
                                <th>Edad</th>
                                <th>Dueño</th>
                                <th>Acción</th>
                            </tr>
                        </thead>
                        <tbody>
    `;
    
    mascotas.forEach(mascota => {
        html += `
            <tr>
                <td><strong>${mascota.nombre}</strong></td>
                <td>${mascota.especie}</td>
                <td>${mascota.raza || 'N/A'}</td>
                <td>${mascota.edad} año(s)</td>
                <td>${mascota.nombreDueno || 'N/A'}</td>
                <td>
                    <button class="btn btn-primary btn-sm" 
                            onclick="seleccionarMascota(${mascota.idMascota}, '${mascota.nombre}', '${mascota.especie}')">
                        <i class="fas fa-check"></i> Seleccionar
                    </button>
                </td>
            </tr>
        `;
    });
    
    html += `
                        </tbody>
                    </table>
                </div>
                <button class="btn btn-secondary btn-sm mt-2" onclick="limpiarResultadoMascota()">
                    <i class="fas fa-times"></i> Limpiar Búsqueda
                </button>
            </div>
        </div>
    `;
    
    contenedor.innerHTML = html;
}

// Función para limpiar resultado de búsqueda
function limpiarResultadoMascota() {
    const contenedor = document.getElementById('resultadoBusquedaMascota');
    if (contenedor) {
        contenedor.innerHTML = '';
    }
}

// Función para seleccionar mascota
function seleccionarMascota(idMascota, nombre, especie) {
    // Rellenar campo oculto con ID
    const inputId = document.getElementById('idMascota');
    if (inputId) {
        inputId.value = idMascota;
    }
    
    // Rellenar campo visible con nombre
    const inputNombre = document.getElementById('nombreMascota');
    if (inputNombre) {
        inputNombre.value = nombre + ' (' + especie + ')';
    }
    
    console.log('Mascota seleccionada correctamente');
    mostrarMensaje('Mascota seleccionada correctamente', 'success');
}

// Event listener para búsqueda
function configurarBusquedaMascota() {
    console.log(' Configurando búsqueda de mascotas...');
    const inputNombre = document.getElementById('nombreBuscar');
    const btnBuscar = document.getElementById('btnBuscarMascota');
    
    console.log('Input encontrado:', inputNombre ? 'SÍ' : 'NO');
    console.log('Botón encontrado:', btnBuscar ? 'SÍ' : 'NO');
    
    if (btnBuscar) {
        btnBuscar.addEventListener('click', function() {
            const nombre = inputNombre ? inputNombre.value : '';
            console.log(' Click en buscar, nombre:', nombre);
            buscarMascotaPorNombre(nombre);
        });
        console.log(' Event listener agregado al botón');
    } else {
        console.error(' Botón btnBuscarMascota no encontrado');
    }
    
    // Buscar con Enter
    if (inputNombre) {
        inputNombre.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                buscarMascotaPorNombre(this.value);
            }
        });
        
        // Búsqueda en tiempo real (opcional, con debounce)
        let timeout = null;
        inputNombre.addEventListener('input', function() {
            clearTimeout(timeout);
            timeout = setTimeout(() => {
                if (this.value.length >= 3) {
                    buscarMascotaPorNombre(this.value);
                }
            }, 500);
        });
    }
}

// Inicializar cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', configurarBusquedaMascota);