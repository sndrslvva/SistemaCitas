package servlet;

import dao.CitaDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/aceptarCita")
public class AceptarCitaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idCita = Integer.parseInt(request.getParameter("idCita"));

            CitaDAO dao = new CitaDAO();
            boolean ok = dao.actualizarEstado(idCita, "Confirmada");

            if (ok) {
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