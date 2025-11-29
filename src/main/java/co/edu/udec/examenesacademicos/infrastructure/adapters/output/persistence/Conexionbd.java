package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexionbd {
    private final String url;
    private final String user;
    private final String password;
    public Conexionbd(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Connection getConexion() throws SQLException{
        return DriverManager.getConnection(url, user, password);

    }
}
