package dao;

import modelo.Notificacion;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NotificacionDAO {

    public boolean registrar(int idUsuario, int idCita, String accion, String mensaje) {
        boolean ok = false;

        try {
            Connection con = Conexion.getConexion();

            String sql = "INSERT INTO notificaciones (id_usuario, id_cita, accion, mensaje, fecha_hora) VALUES (?, ?, ?, ?, NOW())";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idUsuario);
            ps.setInt(2, idCita);
            ps.setString(3, accion);
            ps.setString(4, mensaje);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                ok = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ok;
    }

    public List<Notificacion> listarPorUsuario(int idUsuario) {
        List<Notificacion> lista = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM notificaciones WHERE id_usuario = ? ORDER BY fecha_hora DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuario);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Notificacion n = new Notificacion();
                n.setIdNotificacion(rs.getInt("id_notificacion"));
                n.setIdUsuario(rs.getInt("id_usuario"));
                n.setIdCita(rs.getInt("id_cita"));
                n.setAccion(rs.getString("accion"));
                n.setMensaje(rs.getString("mensaje"));
                n.setFechaHora(rs.getString("fecha_hora"));

                lista.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
