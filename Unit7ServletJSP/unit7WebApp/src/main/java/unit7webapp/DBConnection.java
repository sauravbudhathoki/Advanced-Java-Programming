package unit7webapp;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/portal_users",
                    "postgres",      // your username
                    "merostore"  // change this
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}