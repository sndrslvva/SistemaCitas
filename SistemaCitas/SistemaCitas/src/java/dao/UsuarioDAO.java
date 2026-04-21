package dao;

import modelo.Usuario;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario login(String correo, String password) {
        Usuario u = null;

        try {
            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM usuarios WHERE correo=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, correo);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setId(rs.getInt("id_usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setRol(rs.getString("rol"));
                u.setEspecialidad(rs.getString("especialidad"));
                u.setTelefono(rs.getString("telefono"));
                u.setDireccion(rs.getString("direccion"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return u;
    }

public boolean existeCorreo(String correo) {
    boolean existe = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM usuarios WHERE correo = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, correo.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            existe = true;
        }

        System.out.println("Correo consultado: " + correo);
        System.out.println("Existe correo? " + existe);

    } catch (Exception e) {
        e.printStackTrace();
    }

    return existe;
}

public boolean registrar(Usuario u) {
    boolean resultado = false;

    try {
        Connection con = Conexion.getConexion();

        String sql = "INSERT INTO usuarios (nombre, correo, password, rol, especialidad, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, u.getNombre());
        ps.setString(2, u.getCorreo());
        ps.setString(3, u.getPassword());
        ps.setString(4, u.getRol());

        if ("medico".equals(u.getRol())) {
            ps.setString(5, u.getEspecialidad());
            ps.setString(6, u.getTelefono());
            ps.setString(7, u.getDireccion());
        } else {
            ps.setString(5, null);
            ps.setString(6, null);
            ps.setString(7, null);
        }

        int filas = ps.executeUpdate();

        if (filas > 0) {
            resultado = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return resultado;
}
public Usuario buscarPorId(int idUsuario) {
    Usuario u = null;

    try {
        Connection con = Conexion.getConexion();

        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idUsuario);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            u = new Usuario();
            u.setId(rs.getInt("id_usuario"));
            u.setNombre(rs.getString("nombre"));
            u.setCorreo(rs.getString("correo"));
            u.setRol(rs.getString("rol"));
            u.setEspecialidad(rs.getString("especialidad"));
            u.setTelefono(rs.getString("telefono"));
            u.setDireccion(rs.getString("direccion"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return u;
}

}


