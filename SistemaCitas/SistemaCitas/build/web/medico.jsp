<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Panel Médico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Panel del Médico</h2>

    <p>Bienvenido, aquí podrás gestionar tus citas.</p>

    <button onclick="location.href='horariosMedico.jsp'">Definir Horarios</button>
    
    <button onclick="location.href='verCitas.jsp'">Ver Citas</button>
    
    <button onclick="location.href='historialMedico.jsp'">Historial de Pacientes</button>
    
    <button onclick="location.href='notificaciones.jsp'">Notificaciones</button>
    
    <button class="btn-logout" onclick="location.href='logout'">Cerrar Sesión</button>
</div>

</body>
</html>
