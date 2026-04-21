<%@page import="java.util.List"%>
<%@page import="dao.CitaDAO"%>
<%@page import="modelo.Cita"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario u = (Usuario) session.getAttribute("usuario");

    if (u == null || !u.getRol().equals("paciente")) {
        response.sendRedirect("login.jsp");
        return;
    }

    CitaDAO dao = new CitaDAO();
    List<Cita> lista = dao.listarHistorialPaciente(u.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Historial de Citas</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container" style="width: 95%; max-width: 1200px;">
    <h2>Mi Historial de Citas</h2>

    <% if(request.getParameter("ok") != null){ %>
        <p class="success">Cita cancelada correctamente</p>
    <% } %>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">No se pudo cancelar la cita</p>
    <% } %>

    <table>
        <tr>
            <th>Médico</th>
            <th>Especialidad</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Estado</th>
            <th>Acción</th>
        </tr>

        <%
            for(Cita c : lista){
        %>
        <tr>
            <td><%= c.getNombreMedico() %></td>
            <td><%= c.getEspecialidad() %></td>
            <td><%= c.getFecha() %></td>
            <td><%= c.getHora() %></td>
            <td>
                <span class="estado <%= c.getEstado() %>">
                    <%= c.getEstado() %>
                </span>
            </td>
            <td>
                <% if ("pendiente".equals(c.getEstado()) || "confirmada".equals(c.getEstado()) || "reprogramada".equals(c.getEstado())) { %>
                    <form action="cancelarCitaPaciente" method="post" style="margin:0;">
                        <input type="hidden" name="idCita" value="<%= c.getId() %>">
                        <button type="submit" class="btn-small btn-rechazar">Cancelar</button>
                    </form>
                <% } else { %>
                    <span style="color: gray;">No disponible</span>
                <% } %>
            </td>
        </tr>
        <%
            }
        %>
    </table>

    <br>
    <button onclick="location.href='paciente.jsp'">Volver al Panel</button>
</div>

</body>
</html>
