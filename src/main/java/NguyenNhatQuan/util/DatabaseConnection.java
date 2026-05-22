package NguyenNhatQuan.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/student_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456";

    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if(connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL,USER,PASSWORD);
                System.out.println("Kết nối thành công");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return connection;
    }

    public static void closeConnection() {
        try {
            if(connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Đóng kết nối");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
