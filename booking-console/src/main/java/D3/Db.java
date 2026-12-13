package D3;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Db {
    public static Connection getConnection() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = Db.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (in == null) throw new IllegalStateException("Thiếu file db.properties trong src/main/resources");
            p.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Không đọc được db.properties", e);
        }
        return DriverManager.getConnection(
                p.getProperty("db.url"),
                p.getProperty("db.user"),
                p.getProperty("db.password"));
    }
}