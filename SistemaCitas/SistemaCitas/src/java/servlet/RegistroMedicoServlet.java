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

@WebServlet("/registroMedico")
public class RegistroMedicoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession sesion = request.getSession();
            Usuario u = (Usuario) sesion.getAttribute("tempUsuario");

            System.out.println("Usuario en sesion: " + u);

            if (u == null) {
                response.sendRedirect("registro.jsp");
                return;
            }

            String especialidad = request.getParameter("especialidad");
            String telefono = request.getParameter("telefono");
            String direccion = request.getParameter("direccion");

            System.out.println("Especialidad: " + especialidad);
            System.out.println("Telefono: " + telefono);
            System.out.println("Direccion: " + direccion);

            u.setEspecialidad(especialidad);
            u.setTelefono(telefono);
            u.setDireccion(direccion);

            UsuarioDAO dao = new UsuarioDAO();
            boolean ok = dao.registrar(u);

            System.out.println("Se guardo? " + ok);

            if (ok) {
                sesion.removeAttribute("tempUsuario");
                response.sendRedirect("login.jsp?ok=1");
            } else {
                response.sendRedirect("registroMedico.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("registroMedico.jsp?error=1");
        }
    }
}