/**
 * AJAX 1 - Búsqueda de Dueño por DNI
 * Veterinaria PetSalud
 */

// Función para buscar dueño por DNI
function buscarDuenoPorDNI(dni) {
    // Validar DNI
    if (!dni || dni.trim() === '') {
        mostrarMensaje('Por favor ingrese un DNI', 'warning');
        return;
    }
    
    // Limpiar DNI
    dni = dni.trim();
    
    // Mostrar loading
    mostrarLoading('resultadoBusquedaDueno');
    
    // Realizar petición AJAX
    fetch('buscarDuenoPorDNI?dni=' + encodeURIComponent(dni), {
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
        ocultarLoading('resultadoBusquedaDueno');
        
        if (data.success) {
            mostrarResultadoDueno(data.dueno);
        } else {
            mostrarMensaje(data.message || 'Dueño no encontrado', 'info');
            limpiarResultadoDueno();
        }
    })
    .catch(error => {
        ocultarLoading('resultadoBusquedaDueno');
        mostrarMensaje('Error al buscar dueño: ' + error.message, 'danger');
        console.error('Error:', error);
    });
}

// Función para mostrar resultado del dueño
function mostrarResultadoDueno(dueno) {
    const contenedor = document.getElementById('resultadoBusquedaDueno');
    
    if (!contenedor) {
        console.error('Contenedor resultadoBusquedaDueno no encontrado');
        return;
    }
    
    const html = `
        <div class="card">
            <div class="card-header bg-success text-white">
                <i class="fas fa-user-check"></i> Dueño Encontrado
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-6">
                        <p><strong>DNI:</strong> ${dueno.dni}</p>
                        <p><strong>Nombres:</strong> ${dueno.nombres}</p>
                        <p><strong>Apellidos:</strong> ${dueno.apellidos}</p>
                    </div>
                    <div class="col-md-6">
                        <p><strong>Teléfono:</strong> ${dueno.telefono || 'N/A'}</p>
                        <p><strong>Email:</strong> ${dueno.email || 'N/A'}</p>
                        <p><strong>Dirección:</strong> ${dueno.direccion || 'N/A'}</p>
                    </div>
                </div>
                <div class="mt-3">
                    <button class="btn btn-primary btn-sm" onclick="seleccionarDueno(${dueno.idDueno}, '${dueno.nombres} ${dueno.apellidos}')">
                        <i class="fas fa-check"></i> Seleccionar
                    </button>
                    <button class="btn btn-secondary btn-sm" onclick="limpiarResultadoDueno()">
                        <i class="fas fa-times"></i> Limpiar
                    </button>
                </div>
            </div>
        </div>
    `;
    
    contenedor.innerHTML = html;
}

// Función para limpiar resultado de búsqueda
function limpiarResultadoDueno() {
    const contenedor = document.getElementById('resultadoBusquedaDueno');
    if (contenedor) {
        contenedor.innerHTML = '';
    }
}

// Función para seleccionar dueño (puede ser customizada según el formulario)
function seleccionarDueno(idDueno, nombreCompleto) {
    // Rellenar campo oculto con ID
    const inputId = document.getElementById('idDueno');
    if (inputId) {
        inputId.value = idDueno;
    }
    
    // Rellenar campo visible con nombre
    const inputNombre = document.getElementById('nombreDueno');
    if (inputNombre) {
        inputNombre.value = nombreCompleto;
    }
    
    mostrarMensaje('Dueño seleccionado correctamente', 'success');
}

// Event listener para búsqueda en tiempo real (opcional)
function configurarBusquedaDueno() {
    const inputDNI = document.getElementById('dniBuscar');
    const btnBuscar = document.getElementById('btnBuscarDueno');
    
    if (btnBuscar) {
        btnBuscar.addEventListener('click', function() {
            const dni = inputDNI ? inputDNI.value : '';
            buscarDuenoPorDNI(dni);
        });
    }
    
    // Buscar con Enter
    if (inputDNI) {
        inputDNI.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                buscarDuenoPorDNI(this.value);
            }
        });
    }
}

// Inicializar cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', configurarBusquedaDueno);