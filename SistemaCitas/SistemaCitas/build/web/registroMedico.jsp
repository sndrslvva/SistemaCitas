<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro Médico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Información adicional del médico</h2>

    <form action="registroMedico" method="post">
        <input type="text" name="especialidad" placeholder="Especialidad" required>
        <input type="text" name="telefono" placeholder="Teléfono" required>
        <input type="text" name="direccion" placeholder="Dirección" required>

        <button type="submit">Finalizar registro</button>
    </form>

    <% if(request.getParameter("error") != null){ %>
        <p style="color:red;">Error al registrar médico</p>
    <% } %>
</div>

</body>
</html>