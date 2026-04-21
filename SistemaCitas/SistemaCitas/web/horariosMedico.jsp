<%@page import="java.util.List"%>
<%@page import="dao.HorarioDAO"%>
<%@page import="modelo.Horario"%>
<%@page import="modelo.Usuario"%>
<%
    Usuario u = (Usuario) session.getAttribute("usuario");

    if (u == null || !u.getRol().equals("medico")) {
        response.sendRedirect("login.jsp");
        return;
    }

    HorarioDAO dao = new HorarioDAO();
    List<Horario> lista = dao.listarPorMedico(u.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Horarios del Médico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Definir Horarios</h2>

    <form action="guardarHorario" method="post">
        <input type="date" name="fecha" required>
        <input type="time" name="hora" required>
        <button type="submit">Guardar Horario</button>
    </form>

    <% if(request.getParameter("ok") != null){ %>
        <p style="color:green;">Horario guardado correctamente</p>
    <% } %>

    <% if(request.getParameter("error") != null){ %>
        <p style="color:red;">Error al guardar horario</p>
    <% } %>

    <h3>Mis horarios</h3>
    <table border="1" style="margin:auto; width:90%; background:white;">
        <tr>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Disponible</th>
        </tr>

        <% for(Horario h : lista){ %>
        <tr>
            <td><%= h.getFecha() %></td>
            <td><%= h.getHora() %></td>
            <td><%= h.isDisponible() ? "Sí" : "No" %></td>
        </tr>
        <% } %>
    </table>
</div>

</body>
</html>
