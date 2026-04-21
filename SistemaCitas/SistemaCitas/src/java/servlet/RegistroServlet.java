package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo").trim();
        String password = request.getParameter("password");
        String rol = request.getParameter("rol");
        String codigoMedico = request.getParameter("codigoMedico");

        UsuarioDAO dao = new UsuarioDAO();

        if (password.length() < 6) {
            response.sendRedirect("registro.jsp?pass=1");
            return;
        }

        if (dao.existeCorreo(correo)) {
            response.sendRedirect("registro.jsp?error=1");
            return;
        }

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setCorreo(correo);
        u.setPassword(password);
        u.setRol(rol);

        if ("medico".equals(rol)) {

            if (!"med123".equals(codigoMedico)) {
                response.sendRedirect("registro.jsp?codigo=1");
                return;
            }

            HttpSession sesion = request.getSession();
            sesion.setAttribute("tempUsuario", u);

            response.sendRedirect("registroMedico.jsp");
            return;
        }

        boolean ok = dao.registrar(u);

        if (ok) {
            response.sendRedirect("registro.jsp?ok=1");
        } else {
            response.sendRedirect("registro.jsp?error=1");
        }
    }
}
