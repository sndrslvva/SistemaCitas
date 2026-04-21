<%@page import="java.util.List"%>
<%@page import="dao.CitaDAO"%>
<%@page import="dao.UsuarioDAO"%>
<%@page import="modelo.Cita"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario medico = (Usuario) session.getAttribute("usuario");

    if (medico == null || !medico.getRol().equals("medico")) {
        response.sendRedirect("login.jsp");
        return;
    }

    CitaDAO citaDAO = new CitaDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();

    List<Cita> pendientes = citaDAO.listarPendientesPorMedico(medico.getId());
    List<Cita> gestionadas = citaDAO.listarGestionadasPorMedico(medico.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Mis Citas</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container" style="width: 95%; max-width: 1200px;">
    <h2>Citas Pendientes</h2>

    <% if(request.getParameter("ok") != null){ %>
        <p class="success">Acción realizada correctamente</p>
    <% } %>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">Ocurrió un error</p>
    <% } %>

    <table>
        <tr>
            <th>Paciente</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Estado</th>
            <th>Aceptar</th>
            <th>Rechazar</th>
            <th>Reprogramar</th>
        </tr>

        <%
            for(Cita c : pendientes){
                Usuario paciente = usuarioDAO.buscarPorId(c.getIdPaciente());
        %>
        <tr>
            <td><%= paciente.getNombre() %></td>
            <td><%= c.getFecha() %></td>
            <td><%= c.getHora() %></td>
            <td>
                <span class="estado <%= c.getEstado() %>">
                    <%= c.getEstado() %>
                </span>
            </td>

            <td>
                <form action="aceptarCita" method="post" style="margin:0;">
                    <input type="hidden" name="idCita" value="<%= c.getId() %>">
                    <button type="submit" class="btn-small btn-aceptar">Aceptar</button>
                </form>
            </td>

            <td>
                <form action="rechazarCita" method="post" style="margin:0;">
                    <input type="hidden" name="idCita" value="<%= c.getId() %>">
                    <button type="submit" class="btn-small btn-rechazar">Rechazar</button>
                </form>
            </td>

            <td>
                <form action="reprogramarCita.jsp" method="get" style="margin:0;">
                    <input type="hidden" name="idCita" value="<%= c.getId() %>">
                    <input type="hidden" name="fecha" value="<%= c.getFecha() %>">
                    <input type="hidden" name="hora" value="<%= c.getHora() %>">
                    <button type="submit" class="btn-small btn-reprogramar">Reprogramar</button>
                </form>
            </td>
        </tr>
        <%
            }
        %>
    </table>

    <br><br>

    <h2>Citas Gestionadas</h2>

    <table>
        <tr>
            <th>Paciente</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Estado</th>
            <th>Notas</th>
        </tr>

        <%
            for(Cita c : gestionadas){
                Usuario paciente = usuarioDAO.buscarPorId(c.getIdPaciente());
        %>
        <tr>
            <td><%= paciente.getNombre() %></td>
            <td><%= c.getFecha() %></td>
            <td><%= c.getHora() %></td>
            <td>
                <span class="estado <%= c.getEstado() %>">
                    <%= c.getEstado() %>
                </span>
            </td>
            <td>
                <form action="agregarNota.jsp" method="get" style="margin:0;">
                    <input type="hidden" name="idCita" value="<%= c.getId() %>">
                    <button type="submit" class="btn-small btn-reprogramar">Notas</button>
                </form>
            </td>
        </tr>
        <%
            }
        %>
    </table>

    <br>
    <button onclick="location.href='medico.jsp'">Volver al Panel</button>
</div>

</body>
</html>