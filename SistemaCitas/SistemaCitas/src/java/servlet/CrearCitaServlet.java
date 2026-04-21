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

@WebServlet("/crearCita")
public class CrearCitaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario paciente = (Usuario) request.getSession().getAttribute("usuario");

            if (paciente == null || !paciente.getRol().equals("paciente")) {
                response.sendRedirect("login.jsp");
                return;
            }

            int idHorario = Integer.parseInt(request.getParameter("idHorario"));
            int idMedico = Integer.parseInt(request.getParameter("idMedico"));
            String fecha = request.getParameter("fecha");
            String hora = request.getParameter("hora");

            Cita c = new Cita();
            c.setIdPaciente(paciente.getId());
            c.setIdMedico(idMedico);
            c.setFecha(fecha);
            c.setHora(hora);

            CitaDAO citaDAO = new CitaDAO();
            int idCita = citaDAO.crearCita(c);

            if (idCita > 0) {
                HorarioDAO horarioDAO = new HorarioDAO();
                horarioDAO.marcarNoDisponible(idHorario);

                UsuarioDAO usuarioDAO = new UsuarioDAO();
                Usuario medico = usuarioDAO.buscarPorId(idMedico);

                String mensajePaciente = "Cita creada con el Dr./Dra. " + medico.getNombre()
                        + " para el " + fecha + " a las " + hora + ".";
                String mensajeMedico = "Nueva cita solicitada por el paciente " + paciente.getNombre()
                        + " para el " + fecha + " a las " + hora + ".";

                NotificacionDAO notiDAO = new NotificacionDAO();
                notiDAO.registrar(paciente.getId(), idCita, "alta", mensajePaciente);
                notiDAO.registrar(idMedico, idCita, "alta", mensajeMedico);

                response.sendRedirect("crearCita.jsp?ok=1");
            } else {
                response.sendRedirect("crearCita.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("crearCita.jsp?error=1");
        }
    }
}