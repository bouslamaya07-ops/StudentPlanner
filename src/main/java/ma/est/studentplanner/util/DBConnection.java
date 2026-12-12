package ma.est.studentplanner.util;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        try {
            Context context = new InitialContext();

            DataSource dataSource = (DataSource) context.lookup(
                "java:comp/env/jdbc/StudentPlannerDB"
            );

            return dataSource.getConnection();

        } catch (NamingException e) {
            throw new SQLException("Erreur de connexion à la base de données", e);
        }
    }
}