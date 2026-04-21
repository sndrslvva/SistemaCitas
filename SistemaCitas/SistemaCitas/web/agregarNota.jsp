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

    int idCita = Integer.parseInt(request.getParameter("idCita"));

    CitaDAO citaDAO = new CitaDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();

    Cita cita = citaDAO.buscarPorId(idCita);
    Usuario paciente = usuarioDAO.buscarPorId(cita.getIdPaciente());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Agregar Nota Médica</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Agregar Nota Médica</h2>

    <p><strong>Paciente:</strong> <%= paciente.getNombre() %></p>
    <p><strong>Fecha:</strong> <%= cita.getFecha() %></p>
    <p><strong>Hora:</strong> <%= cita.getHora() %></p>

    <form action="guardarNota" method="post">
        <input type="hidden" name="idCita" value="<%= cita.getId() %>">

        <textarea name="notas" placeholder="Escriba diagnóstico o recomendaciones" required
                  style="width:90%; height:120px; padding:10px; border:1px solid #90caf9; border-radius:8px;"></textarea>

        <br><br>
        <button type="submit">Guardar Nota</button>
    </form>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">No se pudo guardar la nota</p>
    <% } %>
</div>

</body>
</html>
