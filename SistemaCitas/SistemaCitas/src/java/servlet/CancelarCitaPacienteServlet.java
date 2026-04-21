package servlet;

import dao.CitaDAO;
import dao.HorarioDAO;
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

@WebServlet("/cancelarCitaPaciente")
public class CancelarCitaPacienteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario pacienteSesion = (Usuario) request.getSession().getAttribute("usuario");

            if (pacienteSesion == null || !pacienteSesion.getRol().equals("paciente")) {
                response.sendRedirect("login.jsp");
                return;
            }

            int idCita = Integer.parseInt(request.getParameter("idCita"));

            CitaDAO citaDAO = new CitaDAO();
            Cita cita = citaDAO.buscarPorId(idCita);

            if (cita == null || cita.getIdPaciente() != pacienteSesion.getId()) {
                response.sendRedirect("historial.jsp?error=1");
                return;
            }

            boolean ok = citaDAO.actualizarEstado(idCita, "Cancelada");

            if (ok) {
                HorarioDAO horarioDAO = new HorarioDAO();
                horarioDAO.marcarDisponible(cita.getIdMedico(), cita.getFecha(), cita.getHora());

                UsuarioDAO usuarioDAO = new UsuarioDAO();
                Usuario medico = usuarioDAO.buscarPorId(cita.getIdMedico());

                String mensajePaciente = "Has cancelado tu cita con el Dr./Dra. "
                        + medico.getNombre() + " del " + cita.getFecha() + " a las " + cita.getHora() + ".";
                String mensajeMedico = "El paciente " + pacienteSesion.getNombre()
                        + " canceló la cita del " + cita.getFecha() + " a las " + cita.getHora() + ".";

                NotificacionDAO notiDAO = new NotificacionDAO();
                notiDAO.registrar(pacienteSesion.getId(), idCita, "Cancelación", mensajePaciente);
                notiDAO.registrar(medico.getId(), idCita, "Cancelación", mensajeMedico);

                response.sendRedirect("historial.jsp?ok=1");
            } else {
                response.sendRedirect("historial.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("historial.jsp?error=1");
        }
    }
}
