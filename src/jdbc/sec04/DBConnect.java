package jdbc.sec04;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnect {

    public Connection getDBConnect() {
        // DB와 연결하는 인터페이스 Connection 사용
        Connection dbConnect = null;

        try {
            String url = "jdbc:oracle:thin:@localhost:1521:sdb";
            String user = "SQL_USER";
            String pwd = "1234";

            dbConnect = DriverManager.getConnection(url, user, pwd);
            if (dbConnect != null) {
                System.out.println("DB 연결 성공");
            } else {
                System.out.println("DB 연결 실패");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dbConnect;
    }

    public static void close(Connection con, PreparedStatement stmt, ResultSet rs) {

        try {
            if (rs != null) {
                rs.close();
                rs = null;
            }

            if (stmt != null) {
                stmt.close();
                stmt = null;
            }

            if (con != null) {
                con.close();
                con = null;
            }

        } catch (Exception e) {

        }
    }


    public static void close(Connection con, PreparedStatement stmt) {

        try {
            if (stmt != null) {
                stmt.close();
                stmt = null;
            }

            if (con != null) {
                con.close();
                con = null;
            }

        } catch (Exception e) {

        }
    }

    public static void close(PreparedStatement stmt, ResultSet rs) {

        try {
            if (rs != null) {
                rs.close();
                rs = null;
            }

            if (stmt != null) {
                stmt.close();
                stmt = null;
            }

        } catch (Exception e) {

        }
    }

    public static void close(Connection con) {
        try {

            if (con != null) {
                con.close();
                con = null;
            }

        } catch (Exception e) {

        }
    }

    public static void close(PreparedStatement pstmt) {
        try {

            if (pstmt != null) {
                pstmt.close();
                pstmt = null;
            }

        } catch (Exception e) {

        }
    }


}
