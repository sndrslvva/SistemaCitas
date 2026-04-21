package dao;

import modelo.Horario;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class HorarioDAO {

    public boolean agregarHorario(Horario h) {
        boolean ok = false;

        try {
            Connection con = Conexion.getConexion();

            String sql = "INSERT INTO horarios_medico (id_medico, fecha, hora, disponible) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, h.getIdMedico());
            ps.setString(2, h.getFecha());
            ps.setString(3, h.getHora());
            ps.setBoolean(4, true);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                ok = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ok;
    }

    public List<Horario> listarPorMedico(int idMedico) {
        List<Horario> lista = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM horarios_medico WHERE id_medico = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idMedico);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Horario h = new Horario();
                h.setIdHorario(rs.getInt("id_horario"));
                h.setIdMedico(rs.getInt("id_medico"));
                h.setFecha(rs.getString("fecha"));
                h.setHora(rs.getString("hora"));
                h.setDisponible(rs.getBoolean("disponible"));

                lista.add(h);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<Horario> listarDisponibles() {
    List<Horario> lista = new ArrayList<>();

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM horarios_medico WHERE disponible = true";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Horario h = new Horario();
            h.setIdHorario(rs.getInt("id_horario"));
            h.setIdMedico(rs.getInt("id_medico"));
            h.setFecha(rs.getString("fecha"));
            h.setHora(rs.getString("hora"));
            h.setDisponible(rs.getBoolean("disponible"));
            lista.add(h);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

public boolean marcarNoDisponible(int idHorario) {
    boolean ok = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "UPDATE horarios_medico SET disponible = false WHERE id_horario = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idHorario);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            ok = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ok;
}
public boolean marcarDisponible(int idMedico, String fecha, String hora) {
    boolean ok = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "UPDATE horarios_medico SET disponible = true WHERE id_medico = ? AND fecha = ? AND hora = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idMedico);
        ps.setString(2, fecha);
        ps.setString(3, hora);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            ok = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ok;
}
}
