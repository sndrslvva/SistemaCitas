package servlet;

import dao.CitaDAO;
import dao.HistorialDAO;
import modelo.Cita;
import modelo.Historial;
import modelo.Usuario;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/guardarNota")
public class GuardarNotaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Usuario medico = (Usuario) request.getSession().getAttribute("usuario");

            if (medico == null || !medico.getRol().equals("medico")) {
                response.sendRedirect("login.jsp");
                return;
            }

            int idCita = Integer.parseInt(request.getParameter("idCita"));
            String notas = request.getParameter("notas");

            CitaDAO citaDAO = new CitaDAO();
            Cita cita = citaDAO.buscarPorId(idCita);

            Historial h = new Historial();
            h.setIdCita(idCita);
            h.setIdPaciente(cita.getIdPaciente());
            h.setIdMedico(medico.getId());
            h.setNotas(notas);

            HistorialDAO dao = new HistorialDAO();
            boolean ok = dao.guardarNota(h);

            if (ok) {
                response.sendRedirect("historialMedico.jsp?ok=1");
            } else {
                response.sendRedirect("agregarNota.jsp?idCita=" + idCita + "&error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("verCitas.jsp?error=1");
        }
    }
}