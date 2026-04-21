package servlet;

import dao.HorarioDAO;
import modelo.Horario;
import modelo.Usuario;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/guardarHorario")
public class GuardarHorarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario u = (Usuario) request.getSession().getAttribute("usuario");

            if (u == null || !u.getRol().equals("medico")) {
                response.sendRedirect("login.jsp");
                return;
            }

            String fecha = request.getParameter("fecha");
            String hora = request.getParameter("hora");

            Horario h = new Horario();
            h.setIdMedico(u.getId());
            h.setFecha(fecha);
            h.setHora(hora);

            HorarioDAO dao = new HorarioDAO();
            boolean ok = dao.agregarHorario(h);

            if (ok) {
                response.sendRedirect("horariosMedico.jsp?ok=1");
            } else {
                response.sendRedirect("horariosMedico.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("horariosMedico.jsp?error=1");
        }
    }
}
