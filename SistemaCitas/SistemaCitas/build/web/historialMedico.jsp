<%@page import="java.util.List"%>
<%@page import="dao.HistorialDAO"%>
<%@page import="modelo.Historial"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario medico = (Usuario) session.getAttribute("usuario");

    if (medico == null || !medico.getRol().equals("medico")) {
        response.sendRedirect("login.jsp");
        return;
    }

    HistorialDAO dao = new HistorialDAO();
    List<Historial> lista = dao.listarPorMedico(medico.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Historial de Pacientes</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container" style="width: 95%; max-width: 1200px;">
    <h2>Historial de Pacientes</h2>

    <% if(request.getParameter("ok") != null){ %>
        <p class="success">Nota médica guardada correctamente</p>
    <% } %>

    <table>
        <tr>
            <th>Paciente</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Estado</th>
            <th>Notas</th>
        </tr>

        <%
            for(Historial h : lista){
        %>
        <tr>
            <td><%= h.getNombrePaciente() %></td>
            <td><%= h.getFecha() %></td>
            <td><%= h.getHora() %></td>
            <td>
                <span class="estado <%= h.getEstado() %>">
                    <%= h.getEstado() %>
                </span>
            </td>
            <td><%= h.getNotas() %></td>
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