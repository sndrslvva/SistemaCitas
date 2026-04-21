<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String idCita = request.getParameter("idCita");
    String fecha = request.getParameter("fecha");
    String hora = request.getParameter("hora");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Reprogramar Cita</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Reprogramar Cita</h2>

    <form action="reprogramarCita" method="post">

        <input type="hidden" name="idCita" value="<%= idCita %>">

        <input type="text" value="Fecha actual: <%= fecha %>" readonly>
        <input type="text" value="Hora actual: <%= hora %>" readonly>

        <input type="date" name="nuevaFecha" required>
        <input type="time" name="nuevaHora" required>

        <button type="submit">Guardar cambios</button>
    </form>
</div>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">No se pudo reprogramar la cita</p>
    <% } %>
</div>

</body>
</html>
