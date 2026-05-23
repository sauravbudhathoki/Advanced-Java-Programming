package jdbccontact;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/contact_db";

    private static final String USER = "postgres";
    private static final String PASS = "merostore";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(
                    URL, USER, PASS
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}