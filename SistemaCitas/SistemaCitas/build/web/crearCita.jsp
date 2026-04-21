<%@page import="java.util.List"%>
<%@page import="dao.HorarioDAO"%>
<%@page import="dao.UsuarioDAO"%>
<%@page import="modelo.Horario"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario paciente = (Usuario) session.getAttribute("usuario");

    if (paciente == null || !paciente.getRol().equals("paciente")) {
        response.sendRedirect("login.jsp");
        return;
    }

    HorarioDAO horarioDAO = new HorarioDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();

    List<Horario> lista = horarioDAO.listarDisponibles();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Agendar Cita</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container" style="width: 85%; max-width: 1000px;">
    <h2>Horarios Disponibles</h2>

    <% if(request.getParameter("ok") != null){ %>
        <p class="success">Cita creada correctamente</p>
    <% } %>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">Error al crear la cita</p>
    <% } %>

    <table>
        <tr>
            <th>Médico</th>
            <th>Especialidad</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Acción</th>
        </tr>

        <%
            for(Horario h : lista){
                Usuario medico = usuarioDAO.buscarPorId(h.getIdMedico());
        %>
        <tr>
            <td><%= medico.getNombre() %></td>
            <td><%= medico.getEspecialidad() %></td>
            <td><%= h.getFecha() %></td>
            <td><%= h.getHora() %></td>
            <td>
                <form action="crearCita" method="post" style="margin:0;">
                    <input type="hidden" name="idHorario" value="<%= h.getIdHorario() %>">
                    <input type="hidden" name="idMedico" value="<%= h.getIdMedico() %>">
                    <input type="hidden" name="fecha" value="<%= h.getFecha() %>">
                    <input type="hidden" name="hora" value="<%= h.getHora() %>">
                    <button type="submit" class="table-btn">Agendar</button>
                </form>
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
