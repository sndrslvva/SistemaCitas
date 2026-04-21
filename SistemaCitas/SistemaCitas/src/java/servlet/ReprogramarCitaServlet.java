package servlet;

import dao.CitaDAO;
import dao.NotificacionDAO;
import dao.UsuarioDAO;
import modelo.Cita;
import modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reprogramarCita")
public class ReprogramarCitaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario medicoSesion = (Usuario) request.getSession().getAttribute("usuario");

            int idCita = Integer.parseInt(request.getParameter("idCita"));
            String nuevaFecha = request.getParameter("nuevaFecha");
            String nuevaHora = request.getParameter("nuevaHora");

            CitaDAO dao = new CitaDAO();
            boolean ok = dao.reprogramarCita(idCita, nuevaFecha, nuevaHora);

            if (ok) {
                Cita cita = dao.buscarPorId(idCita);
                UsuarioDAO usuarioDAO = new UsuarioDAO();
                Usuario paciente = usuarioDAO.buscarPorId(cita.getIdPaciente());

                String mensajePaciente = "Tu cita fue reprogramada por el médico "
                        + medicoSesion.getNombre() + " para el " + nuevaFecha + " a las " + nuevaHora + ".";
                String mensajeMedico = "Has reprogramado la cita del paciente "
                        + paciente.getNombre() + " para el " + nuevaFecha + " a las " + nuevaHora + ".";

                NotificacionDAO notiDAO = new NotificacionDAO();
                notiDAO.registrar(paciente.getId(), idCita, "Modificación", mensajePaciente);
                notiDAO.registrar(medicoSesion.getId(), idCita, "Modificación", mensajeMedico);

                response.sendRedirect("verCitas.jsp?ok=1");
            } else {
                response.sendRedirect("reprogramarCita.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("reprogramarCita.jsp?error=1");
        }
    }
}