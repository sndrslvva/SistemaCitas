<%@page import="java.util.List"%>
<%@page import="dao.NotificacionDAO"%>
<%@page import="modelo.Notificacion"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario u = (Usuario) session.getAttribute("usuario");

    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    NotificacionDAO dao = new NotificacionDAO();
    List<Notificacion> lista = dao.listarPorUsuario(u.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Notificaciones</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container" style="width: 95%; max-width: 1100px;">
    <h2>Mis Notificaciones</h2>

    <table>
        <tr>
          
            <th>Acción</th>
            <th>Mensaje</th>
            <th>Fecha y hora</th>
        </tr>

        <%
            for(Notificacion n : lista){
        %>
        <tr>
         
            <td><%= n.getAccion() %></td>
            <td><%= n.getMensaje() %></td>
            <td><%= n.getFechaHora() %></td>
        </tr>
        <%
            }
        %>
    </table>

    <br>
    <% if ("medico".equals(u.getRol())) { %>
        <button onclick="location.href='medico.jsp'">Volver al Panel</button>
    <% } else { %>
        <button onclick="location.href='paciente.jsp'">Volver al Panel</button>
    <% } %>
</div>

</body>
</html>