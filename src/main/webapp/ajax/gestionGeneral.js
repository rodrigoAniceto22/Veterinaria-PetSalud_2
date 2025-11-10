/**
 * Funciones comunes de AJAX - Gestión General
 * Veterinaria PetSalud
 */

// Función para mostrar loading
function mostrarLoading(contenedorId) {
    const contenedor = document.getElementById(contenedorId);
    if (contenedor) {
        contenedor.innerHTML = `
            <div class="text-center py-4">
                <div class="spinner-border text-primary" role="status">
                    <span class="sr-only">Cargando...</span>
                </div>
                <p class="mt-2">Buscando información...</p>
            </div>
        `;
    }
}

// Función para ocultar loading
function ocultarLoading(contenedorId) {
    // El contenido será reemplazado por los resultados
}

// Función para mostrar mensajes
function mostrarMensaje(mensaje, tipo = 'info') {
    // Tipos: success, danger, warning, info
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${tipo} alert-dismissible fade show`;
    alertDiv.role = 'alert';
    alertDiv.innerHTML = `
        ${mensaje}
        <button type="button" class="close" data-dismiss="alert" aria-label="Close">
            <span aria-hidden="true">&times;</span>
        </button>
    `;
    
    // Buscar contenedor de mensajes
    let contenedor = document.getElementById('mensajesContainer');
    
    // Si no existe, crear uno al inicio del body
    if (!contenedor) {
        contenedor = document.createElement('div');
        contenedor.id = 'mensajesContainer';
        contenedor.className = 'container mt-3';
        document.body.insertBefore(contenedor, document.body.firstChild);
    }
    
    // Agregar mensaje
    contenedor.appendChild(alertDiv);
    
    // Auto-cerrar después de 5 segundos
    setTimeout(() => {
        alertDiv.classList.remove('show');
        setTimeout(() => alertDiv.remove(), 150);
    }, 5000);
}

// Función para formatear fecha
function formatearFecha(fecha) {
    if (!fecha) return 'N/A';
    
    try {
        const f = new Date(fecha);
        const dia = String(f.getDate()).padStart(2, '0');
        const mes = String(f.getMonth() + 1).padStart(2, '0');
        const anio = f.getFullYear();
        return `${dia}/${mes}/${anio}`;
    } catch (e) {
        return fecha;
    }
}

// Función para formatear fecha con hora
function formatearFechaHora(fecha) {
    if (!fecha) return 'N/A';
    
    try {
        const f = new Date(fecha);
        const dia = String(f.getDate()).padStart(2, '0');
        const mes = String(f.getMonth() + 1).padStart(2, '0');
        const anio = f.getFullYear();
        const hora = String(f.getHours()).padStart(2, '0');
        const min = String(f.getMinutes()).padStart(2, '0');
        return `${dia}/${mes}/${anio} ${hora}:${min}`;
    } catch (e) {
        return fecha;
    }
}

// Función para confirmar eliminación
function confirmarEliminacion(mensaje = '¿Está seguro de eliminar este registro?') {
    return confirm(mensaje);
}

// Función para validar formulario
function validarFormulario(formId) {
    const form = document.getElementById(formId);
    if (!form) return false;
    
    const inputs = form.querySelectorAll('input[required], select[required], textarea[required]');
    let valido = true;
    
    inputs.forEach(input => {
        if (!input.value || input.value.trim() === '') {
            input.classList.add('is-invalid');
            valido = false;
        } else {
            input.classList.remove('is-invalid');
        }
    });
    
    return valido;
}

// Función para limpiar validación de formulario
function limpiarValidacion(formId) {
    const form = document.getElementById(formId);
    if (!form) return;
    
    const inputs = form.querySelectorAll('.is-invalid');
    inputs.forEach(input => {
        input.classList.remove('is-invalid');
    });
}

// Función para exportar tabla a CSV
function exportarTablaCSV(tableId, filename = 'export.csv') {
    const table = document.getElementById(tableId);
    if (!table) return;
    
    let csv = [];
    const rows = table.querySelectorAll('tr');
    
    rows.forEach(row => {
        const cols = row.querySelectorAll('td, th');
        const csvRow = [];
        cols.forEach(col => {
            csvRow.push('"' + col.innerText.replace(/"/g, '""') + '"');
        });
        csv.push(csvRow.join(','));
    });
    
    const csvString = csv.join('\n');
    const blob = new Blob([csvString], { type: 'text/csv' });
    const link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.download = filename;
    link.click();
}

// Función para imprimir sección
function imprimirSeccion(seccionId) {
    const seccion = document.getElementById(seccionId);
    if (!seccion) return;
    
    const ventana = window.open('', '', 'height=600,width=800');
    ventana.document.write('<html><head><title>Imprimir</title>');
    ventana.document.write('<link rel="stylesheet" href="css/bootstrap.min.css">');
    ventana.document.write('<link rel="stylesheet" href="css/estilos.css">');
    ventana.document.write('</head><body>');
    ventana.document.write(seccion.innerHTML);
    ventana.document.write('</body></html>');
    ventana.document.close();
    ventana.print();
}

// Función para refrescar página con mensaje
function refrescarConMensaje(mensaje, tipo = 'success') {
    sessionStorage.setItem('mensaje', mensaje);
    sessionStorage.setItem('tipoMensaje', tipo);
    location.reload();
}

// Mostrar mensaje guardado después de recargar
document.addEventListener('DOMContentLoaded', function() {
    const mensaje = sessionStorage.getItem('mensaje');
    const tipo = sessionStorage.getItem('tipoMensaje');
    
    if (mensaje) {
        mostrarMensaje(mensaje, tipo || 'info');
        sessionStorage.removeItem('mensaje');
        sessionStorage.removeItem('tipoMensaje');
    }
});

// Función para capitalizar texto
function capitalizar(texto) {
    if (!texto) return '';
    return texto.charAt(0).toUpperCase() + texto.slice(1).toLowerCase();
}

// Función para validar email
function validarEmail(email) {
    const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return regex.test(email);
}

// Función para validar DNI (Perú - 8 dígitos)
function validarDNI(dni) {
    const regex = /^\d{8}$/;
    return regex.test(dni);
}

// Función para validar teléfono (9 dígitos)
function validarTelefono(telefono) {
    const regex = /^\d{9}$/;
    return regex.test(telefono);
}