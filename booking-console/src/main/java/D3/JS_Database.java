package D3;
import java.sql.Connection;
import java.sql.SQLException;
public class JS_Database {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = Db.getConnection()) {
            System.out.println("✅ Kết nối OK tới database: " + conn.getCatalog());
        }
    }
}
