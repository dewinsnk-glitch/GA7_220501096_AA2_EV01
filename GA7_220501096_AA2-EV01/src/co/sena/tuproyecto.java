package co.sena.tuproyecto.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
    private static final String URL = "jdbc:mysql://localhost:3306/ga7_ev01?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "Dewin302004#";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}