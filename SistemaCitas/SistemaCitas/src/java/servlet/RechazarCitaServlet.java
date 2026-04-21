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

@WebServlet("/rechazarCita")
public class RechazarCitaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario medicoSesion = (Usuario) request.getSession().getAttribute("usuario");

            int idCita = Integer.parseInt(request.getParameter("idCita"));

            CitaDAO dao = new CitaDAO();
            boolean ok = dao.actualizarEstado(idCita, "Cancelada");

            if (ok) {
                Cita cita = dao.buscarPorId(idCita);
                UsuarioDAO usuarioDAO = new UsuarioDAO();
                Usuario paciente = usuarioDAO.buscarPorId(cita.getIdPaciente());

                String mensajePaciente = "Cita cancelada por el médico " + medicoSesion.getNombre() + ".";
                String mensajeMedico = "Has cancelado la cita del paciente " + paciente.getNombre() + ".";

                NotificacionDAO notiDAO = new NotificacionDAO();
                notiDAO.registrar(paciente.getId(), idCita, "Cancelación", mensajePaciente);
                notiDAO.registrar(medicoSesion.getId(), idCita, "Cancelación", mensajeMedico);

                response.sendRedirect("verCitas.jsp?ok=1");
            } else {
                response.sendRedirect("verCitas.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("verCitas.jsp?error=1");
        }
    }
}