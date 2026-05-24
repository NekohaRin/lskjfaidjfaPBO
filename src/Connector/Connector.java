
package Connector;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Connector {
    public static Connection konek() {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3306/ProjekPraktikumPbo";
        String user = "root";
        String password = "jaki";

        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return conn;
    }
}
