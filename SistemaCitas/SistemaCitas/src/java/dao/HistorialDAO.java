package dao;

import modelo.Historial;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class HistorialDAO {

    public boolean guardarNota(Historial h) {
        boolean ok = false;

        try {
            Connection con = Conexion.getConexion();

            String verificar = "SELECT * FROM historial WHERE id_cita = ?";
            PreparedStatement psVerificar = con.prepareStatement(verificar);
            psVerificar.setInt(1, h.getIdCita());

            ResultSet rs = psVerificar.executeQuery();

            if (rs.next()) {
                String update = "UPDATE historial SET notas = ? WHERE id_cita = ?";
                PreparedStatement psUpdate = con.prepareStatement(update);
                psUpdate.setString(1, h.getNotas());
                psUpdate.setInt(2, h.getIdCita());

                ok = psUpdate.executeUpdate() > 0;
            } else {
                String insert = "INSERT INTO historial (id_cita, id_paciente, id_medico, notas) VALUES (?, ?, ?, ?)";
                PreparedStatement psInsert = con.prepareStatement(insert);
                psInsert.setInt(1, h.getIdCita());
                psInsert.setInt(2, h.getIdPaciente());
                psInsert.setInt(3, h.getIdMedico());
                psInsert.setString(4, h.getNotas());

                ok = psInsert.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ok;
    }

    public List<Historial> listarPorMedico(int idMedico) {
        List<Historial> lista = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();

            String sql = "SELECT h.*, u.nombre AS nombre_paciente, c.fecha, c.hora, c.estado "
                       + "FROM historial h "
                       + "INNER JOIN usuarios u ON h.id_paciente = u.id_usuario "
                       + "INNER JOIN citas c ON h.id_cita = c.id_cita "
                       + "WHERE h.id_medico = ? "
                       + "ORDER BY c.fecha DESC, c.hora DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idMedico);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Historial h = new Historial();
                h.setIdHistorial(rs.getInt("id_historial"));
                h.setIdCita(rs.getInt("id_cita"));
                h.setIdPaciente(rs.getInt("id_paciente"));
                h.setIdMedico(rs.getInt("id_medico"));
                h.setNotas(rs.getString("notas"));
                h.setNombrePaciente(rs.getString("nombre_paciente"));
                h.setFecha(rs.getString("fecha"));
                h.setHora(rs.getString("hora"));
                h.setEstado(rs.getString("estado"));

                lista.add(h);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
