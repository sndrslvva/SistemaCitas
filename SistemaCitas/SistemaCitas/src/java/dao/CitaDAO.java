package dao;

import modelo.Cita;
import util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {
public int crearCita(Cita c) {
    int idGenerado = 0;

    try {
        Connection con = Conexion.getConexion();

        String sql = "INSERT INTO citas (id_paciente, id_medico, fecha, hora, estado) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

        ps.setInt(1, c.getIdPaciente());
        ps.setInt(2, c.getIdMedico());
        ps.setString(3, c.getFecha());
        ps.setString(4, c.getHora());
        ps.setString(5, "pendiente");

        int filas = ps.executeUpdate();

        if (filas > 0) {
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return idGenerado;
}
    public List<Cita> listarPorPaciente(int idPaciente) {

        List<Cita> lista = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM citas WHERE id_paciente = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idPaciente);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita c = new Cita();
                c.setId(rs.getInt("id_cita"));
                c.setIdPaciente(rs.getInt("id_paciente"));
                c.setIdMedico(rs.getInt("id_medico"));
                c.setFecha(rs.getString("fecha"));
                c.setHora(rs.getString("hora"));
                c.setEstado(rs.getString("estado"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
    public List<Cita> listarPorMedico(int idMedico) {
    List<Cita> lista = new ArrayList<>();

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM citas WHERE id_medico = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idMedico);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Cita c = new Cita();
            c.setId(rs.getInt("id_cita"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setIdMedico(rs.getInt("id_medico"));
            c.setFecha(rs.getString("fecha"));
            c.setHora(rs.getString("hora"));
            c.setEstado(rs.getString("estado"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

public boolean actualizarEstado(int idCita, String estado) {
    boolean ok = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "UPDATE citas SET estado = ? WHERE id_cita = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, estado);
        ps.setInt(2, idCita);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            ok = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ok;
}

public boolean reprogramarCita(int idCita, String nuevaFecha, String nuevaHora) {
    boolean ok = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "UPDATE citas SET fecha = ?, hora = ?, estado = 'reprogramada' WHERE id_cita = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nuevaFecha);
        ps.setString(2, nuevaHora);
        ps.setInt(3, idCita);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            ok = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ok;
}
public List<Cita> listarHistorialPaciente(int idPaciente) {
    List<Cita> lista = new ArrayList<>();

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT c.id_cita, c.fecha, c.hora, c.estado, "
                   + "u.nombre AS nombre_medico, u.especialidad "
                   + "FROM citas c "
                   + "INNER JOIN usuarios u ON c.id_medico = u.id_usuario "
                   + "WHERE c.id_paciente = ? "
                   + "ORDER BY c.fecha DESC, c.hora DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idPaciente);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Cita c = new Cita();
            c.setId(rs.getInt("id_cita"));
            c.setFecha(rs.getString("fecha"));
            c.setHora(rs.getString("hora"));
            c.setEstado(rs.getString("estado"));
            c.setNombreMedico(rs.getString("nombre_medico"));
            c.setEspecialidad(rs.getString("especialidad"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
public List<Cita> listarPendientesPorMedico(int idMedico) {
    List<Cita> lista = new ArrayList<>();

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM citas WHERE id_medico = ? AND estado = 'pendiente'";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idMedico);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Cita c = new Cita();
            c.setId(rs.getInt("id_cita"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setIdMedico(rs.getInt("id_medico"));
            c.setFecha(rs.getString("fecha"));
            c.setHora(rs.getString("hora"));
            c.setEstado(rs.getString("estado"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
public List<Cita> listarGestionadasPorMedico(int idMedico) {
    List<Cita> lista = new ArrayList<>();

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM citas WHERE id_medico = ? AND estado <> 'pendiente'";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idMedico);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Cita c = new Cita();
            c.setId(rs.getInt("id_cita"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setIdMedico(rs.getInt("id_medico"));
            c.setFecha(rs.getString("fecha"));
            c.setHora(rs.getString("hora"));
            c.setEstado(rs.getString("estado"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
public Cita buscarPorId(int idCita) {
    Cita c = null;

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM citas WHERE id_cita = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idCita);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            c = new Cita();
            c.setId(rs.getInt("id_cita"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setIdMedico(rs.getInt("id_medico"));
            c.setFecha(rs.getString("fecha"));
            c.setHora(rs.getString("hora"));
            c.setEstado(rs.getString("estado"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return c;
}
}


