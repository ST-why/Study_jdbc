package jdbc.sec06;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnect {

    public static Connection getConnection() {
        Connection con = null;

        try {
            String url = "jdbc:oracle:thin:@localhost:1521:sdb";
            String user = "SQL_USER";
            String pwd = "1234";

            con = DriverManager.getConnection(url, user, pwd);
            if (con != null) {
                System.out.println("DB 연결 성공");
            } else {
                System.out.println("DB 연결 실패");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // 지원반환 메소드: close()
    // static으로 구성, 반환되는 자원에 따라 다르게 사용하도록 메소드 오버로딩
    // 1. Connection, PreparedStatement, ResultSet 자원 3개 반환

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
