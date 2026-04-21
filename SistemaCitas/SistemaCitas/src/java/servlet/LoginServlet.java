package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = dao.login(correo, password);

        if (u != null) {

            request.getSession().setAttribute("usuario", u);

            if (u.getRol().equals("medico")) {
                response.sendRedirect("medico.jsp");
            } else {
                response.sendRedirect("paciente.jsp");
            }

        } else {
            response.sendRedirect("login.jsp?error=1");
        }
    }
}
