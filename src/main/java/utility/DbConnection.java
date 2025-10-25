package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    static
    {
        try
        {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection getConnection()throws SQLException
    {
        return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","scott","tiger");
    }

}
