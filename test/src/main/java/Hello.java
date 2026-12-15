
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Hello {

    public static void main(String[] values) {
        System.out.println("hello");

        String name = "this name";
        System.out.println("hello " + name);

//        String url = System.getenv("JDBC_URL");
//        String user = System.getenv("JDBC_USER");
//        String password = System.getenv("JDBC_PASSWORD");
//
//        if (url == null || user == null || password == null) {
//            System.err.println("Set JDBC_URL, JDBC_USER, and JDBC_PASSWORD.");
//            return;
//        }
//
//        try (Connection connection = DriverManager.getConnection(url, user, password);
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery("SELECT 1 FROM DUAL")) {
//
//            if (resultSet.next()) {
//                System.out.println("Oracle JDBC connection successful.");
//            }
//        } catch (SQLException exception) {
//            System.err.println("Oracle JDBC connection failed: " + exception.getMessage());
//        }
//
//        try (Connection connection = getMysqlconnect();
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery("SELECT 1")) {
//
//            if (resultSet.next()) {
//                System.out.println("MySQL JDBC connection successful.");
//            }
//        } catch (SQLException exception) {
//            System.err.println("MySQL JDBC connection failed: " + exception.getMessage());
//        }

        System.out.println("mysql sys_post count: " + getSysPostCount());
    }

    /**
     *
     * @return count
     */
    public static int getSysPostCount() {
        try (Connection conn = getMysqlconnect();
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT count(1) from mysql.sys_post";
            try (ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    /**
     *
     * @return connection
     * @throws SQLException exception
     */
    public static Connection getMysqlconnect() throws SQLException {
//        String url = System.getenv("localhost:3306/mysql");
//        String user = System.getenv("root");
//        String password = System.getenv("123456");
        String url = "jdbc:mysql://localhost:3306/mysql?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8";
        String user = "root";
        String password = "123456";

//        if (url == null || user == null || password == null) {
//            throw new SQLException("Set MYSQL_URL, MYSQL_USER, and MYSQL_PASSWORD.");
//        }

        return DriverManager.getConnection(url, user, password);
    }
}