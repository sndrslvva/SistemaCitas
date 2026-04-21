package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema_citas",
                "root",
                "Admin$1234"
            );

            System.out.println("Conexion exitosa a sistema_citas");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}