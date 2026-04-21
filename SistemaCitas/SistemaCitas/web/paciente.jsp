<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Panel Paciente</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Panel del Paciente</h2>

    <p>Bienvenido, agenda tus citas fácilmente.</p>

    <button onclick="location.href='crearCita.jsp'">Ver Horarios y Agendar</button>
    
    <button onclick="location.href='historial.jsp'">Ver Historial</button>
    
    <button onclick="location.href='notificaciones.jsp'">Notificaciones</button>
    
    <button class="btn-logout" onclick="location.href='logout'">Cerrar Sesión</button>
</div>

</body>
</html>
