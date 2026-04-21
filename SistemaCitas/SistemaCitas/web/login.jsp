<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Sistema Médico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Sistema de Citas Médicas</h2>

    <form action="login" method="post">
        <input type="email" name="correo" placeholder="Correo electrónico" required>
        <input type="password" name="password" placeholder="Contraseña" required>

        <button type="submit">Ingresar</button>
        <br><br>
<a href="registro.jsp">Crear cuenta</a>
    </form>

    <% if(request.getParameter("error") != null){ %>
        <p class="error">Usuario o contraseña incorrectos</p>
    <% } %>
</div>

</body>
</html>