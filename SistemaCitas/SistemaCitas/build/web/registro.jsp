<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<div class="container">
    <h2>Registro de Usuario</h2>

    <form action="registro" method="post">

        <input type="text" name="nombre" placeholder="Nombre completo" required>

        <input type="email" name="correo" placeholder="Correo electrónico" required>

        <input type="password" name="password" placeholder="Contraseña (mínimo 6 caracteres)" required>

        <select name="rol" id="rol" required onchange="mostrarCampos()">
            <option value="">Seleccione rol</option>
            <option value="paciente">Paciente</option>
            <option value="medico">Médico</option>
        </select>

        <div id="camposMedico" style="display:none;">
            <input type="text" name="codigoMedico" placeholder="Código de autorización">
        </div>

        <button type="submit">Registrarse</button>
    </form>

    <% if(request.getParameter("error") != null){ %>
        <p style="color:red;">El correo ya está registrado</p>
    <% } %>

    <% if(request.getParameter("pass") != null){ %>
        <p style="color:red;">La contraseña debe tener al menos 6 caracteres</p>
    <% } %>

    <% if(request.getParameter("codigo") != null){ %>
        <p style="color:red;">Código de médico incorrecto</p>
    <% } %>

    <% if(request.getParameter("ok") != null){ %>
        <p style="color:green;">Usuario registrado correctamente</p>
    <% } %>

</div>

<script>
function mostrarCampos() {
    var rol = document.getElementById("rol").value;
    var campos = document.getElementById("camposMedico");

    if (rol === "medico") {
        campos.style.display = "block";
    } else {
        campos.style.display = "none";
    }
}
</script>

</body>
</html>