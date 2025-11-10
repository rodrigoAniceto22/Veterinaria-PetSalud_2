<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inicio - Veterinaria PetSalud</title>
    
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    
    <style>
        .hero-section {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 80px 0;
            margin-bottom: 40px;
            border-radius: 0 0 20px 20px;
        }
        
        .hero-section h1 {
            font-size: 3rem;
            font-weight: bold;
            margin-bottom: 20px;
        }
        
        .hero-section p {
            font-size: 1.3rem;
            opacity: 0.9;
        }
        
        .feature-card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            transition: all 0.3s ease;
            height: 100%;
            cursor: pointer;
        }
        
        .feature-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }
        
        .feature-card .card-body {
            padding: 30px;
            text-align: center;
        }
        
        .feature-icon {
            font-size: 3.5rem;
            margin-bottom: 20px;
            display: block;
        }
        
        .feature-card.duenos .feature-icon { color: #3498db; }
        .feature-card.mascotas .feature-icon { color: #e74c3c; }
        .feature-card.ordenes .feature-icon { color: #f39c12; }
        .feature-card.reportes .feature-icon { color: #2ecc71; }
        
        .feature-card h3 {
            font-size: 1.5rem;
            font-weight: bold;
            margin-bottom: 15px;
        }
        
        .feature-card p {
            color: #666;
            margin-bottom: 0;
        }
        
        .stats-section {
            background: #f8f9fa;
            padding: 40px 0;
            margin: 40px 0;
            border-radius: 15px;
        }
        
        .stat-box {
            text-align: center;
            padding: 20px;
        }
        
        .stat-box i {
            font-size: 2.5rem;
            margin-bottom: 15px;
        }
        
        .stat-box h4 {
            font-size: 2rem;
            font-weight: bold;
            margin-bottom: 5px;
        }
        
        .stat-box p {
            color: #666;
            margin: 0;
        }
        
        .quick-actions {
            margin-top: 40px;
        }
        
        .action-btn {
            width: 100%;
            padding: 15px;
            font-size: 1.1rem;
            border-radius: 10px;
            margin-bottom: 15px;
        }
        
        footer {
            background: #2c3e50;
            color: white;
            padding: 30px 0;
            margin-top: 60px;
            text-align: center;
        }
    </style>
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%=request.getContextPath()%>/index.jsp">
                <i class="fas fa-paw"></i> Veterinaria PetSalud
            </a>
            <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ml-auto">
                    <li class="nav-item active">
                        <a class="nav-link" href="<%=request.getContextPath()%>/index.jsp">
                            <i class="fas fa-home"></i> Inicio
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarDuenos">
                            <i class="fas fa-users"></i> Dueños
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarMascotas">
                            <i class="fas fa-dog"></i> Mascotas
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%>/listarOrdenes">
                            <i class="fas fa-clipboard-list"></i> Órdenes
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <div class="hero-section">
        <div class="container text-center">
            <h1><i class="fas fa-heartbeat"></i> Bienvenido a Veterinaria PetSalud</h1>
            <p>Sistema Integral de Gestión Veterinaria</p>
            <p class="mt-3">Cuidando la salud de tus mascotas con tecnología y profesionalismo</p>
        </div>
    </div>

    <div class="container">
        <!-- Feature Cards -->
        <div class="row mb-5">
            <div class="col-md-3 mb-4">
                <div class="card feature-card duenos" onclick="window.location.href='<%=request.getContextPath()%>/listarDuenos'">
                    <div class="card-body">
                        <i class="fas fa-users feature-icon"></i>
                        <h3>Dueños</h3>
                        <p>Gestión completa de propietarios de mascotas</p>
                        <a href="<%=request.getContextPath()%>/listarDuenos" class="btn btn-primary mt-3">
                            <i class="fas fa-arrow-right"></i> Acceder
                        </a>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3 mb-4">
                <div class="card feature-card mascotas" onclick="window.location.href='<%=request.getContextPath()%>/listarMascotas'">
                    <div class="card-body">
                        <i class="fas fa-dog feature-icon"></i>
                        <h3>Mascotas</h3>
                        <p>Registro y seguimiento de pacientes</p>
                        <a href="<%=request.getContextPath()%>/listarMascotas" class="btn btn-danger mt-3">
                            <i class="fas fa-arrow-right"></i> Acceder
                        </a>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3 mb-4">
                <div class="card feature-card ordenes" onclick="window.location.href='<%=request.getContextPath()%>/listarOrdenes'">
                    <div class="card-body">
                        <i class="fas fa-clipboard-list feature-icon"></i>
                        <h3>Órdenes</h3>
                        <p>Control de órdenes veterinarias</p>
                        <a href="<%=request.getContextPath()%>/listarOrdenes" class="btn btn-warning mt-3">
                            <i class="fas fa-arrow-right"></i> Acceder
                        </a>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3 mb-4">
                <div class="card feature-card reportes" onclick="window.location.href='<%=request.getContextPath()%>/reportes'">
                    <div class="card-body">
                        <i class="fas fa-chart-bar feature-icon"></i>
                        <h3>Reportes</h3>
                        <p>Estadísticas y exportaciones</p>
                        <a href="<%=request.getContextPath()%>/reportes" class="btn btn-success mt-3">
                            <i class="fas fa-arrow-right"></i> Acceder
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Stats Section -->
        <div class="stats-section">
            <div class="container">
                <h2 class="text-center mb-4"><i class="fas fa-chart-line"></i> Estadísticas del Sistema</h2>
                <div class="row">
                    <div class="col-md-3">
                        <div class="stat-box">
                            <i class="fas fa-users text-primary"></i>
                            <h4 class="text-primary">-</h4>
                            <p>Dueños Registrados</p>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="stat-box">
                            <i class="fas fa-paw text-danger"></i>
                            <h4 class="text-danger">-</h4>
                            <p>Mascotas Activas</p>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="stat-box">
                            <i class="fas fa-file-medical text-warning"></i>
                            <h4 class="text-warning">-</h4>
                            <p>Órdenes Pendientes</p>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="stat-box">
                            <i class="fas fa-check-circle text-success"></i>
                            <h4 class="text-success">-</h4>
                            <p>Órdenes Completadas</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Quick Actions -->
        <div class="quick-actions">
            <h2 class="text-center mb-4"><i class="fas fa-bolt"></i> Acciones Rápidas</h2>
            <div class="row">
                <div class="col-md-4 mb-3">
                    <a href="<%=request.getContextPath()%>/agregarDueno" class="btn btn-outline-primary action-btn">
                        <i class="fas fa-user-plus"></i> Registrar Nuevo Dueño
                    </a>
                </div>
                <div class="col-md-4 mb-3">
                    <a href="<%=request.getContextPath()%>/agregarMascota" class="btn btn-outline-danger action-btn">
                        <i class="fas fa-plus-circle"></i> Registrar Nueva Mascota
                    </a>
                </div>
                <div class="col-md-4 mb-3">
                    <a href="<%=request.getContextPath()%>/agregarOrden" class="btn btn-outline-warning action-btn">
                        <i class="fas fa-file-medical-alt"></i> Crear Nueva Orden
                    </a>
                </div>
            </div>
        </div>

        <!-- Features Info -->
        <div class="row mt-5 mb-5">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-body">
                        <h3 class="card-title"><i class="fas fa-info-circle"></i> Características del Sistema</h3>
                        <div class="row mt-4">
                            <div class="col-md-6">
                                <ul class="list-unstyled">
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Gestión completa de dueños y mascotas</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Control de órdenes veterinarias</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Búsquedas AJAX en tiempo real</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Exportación de datos (PDF, Excel, JSON)</li>
                                </ul>
                            </div>
                            <div class="col-md-6">
                                <ul class="list-unstyled">
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Interfaz moderna y responsiva</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Gestión de resultados de laboratorio</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Control de toma de muestras</li>
                                    <li class="mb-2"><i class="fas fa-check text-success"></i> Reportes y estadísticas</li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer>
        <div class="container">
            <p class="mb-2"><i class="fas fa-paw"></i> <strong>Veterinaria PetSalud</strong></p>
            <p class="mb-0">Sistema de Gestión Veterinaria &copy; 2024</p>
            <p class="mt-2">
                <small>
                    <i class="fas fa-code"></i> Desarrollado con Java EE, JSP, Servlets y MySQL
                </small>
            </p>
        </div>
    </footer>

    <!-- Scripts -->
    <script src="<%=request.getContextPath()%>/js/jquery-3.6.0.min.js"></script>
    <script src="<%=request.getContextPath()%>/js/bootstrap.bundle.min.js"></script>
    <script>
        // Animación suave al hacer scroll
        $(document).ready(function(){
            $('a[href^="#"]').on('click', function(event) {
                var target = $(this.getAttribute('href'));
                if( target.length ) {
                    event.preventDefault();
                    $('html, body').stop().animate({
                        scrollTop: target.offset().top - 70
                    }, 1000);
                }
            });
        });
    </script>
</body>
</html>