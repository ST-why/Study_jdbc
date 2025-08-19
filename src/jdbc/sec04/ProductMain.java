package jdbc.sec04;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductMain {

    public static void main(String[] args) {
        DBConnect dbConnect = new DBConnect();
        Connection con = dbConnect.getDBConnect();
        Statement st = null;
        ResultSet rs = null;

        try {
            st = con.createStatement();
            String sql = "select * from product";
            rs = st.executeQuery(sql);

            while (rs.next()) {
                String prdNo = rs.getString(1);
                String prdName = rs.getString(2);
                int prdPrice = rs.getInt(3);
                String prdMaker = rs.getString(4);
                String prdColor = rs.getString(5);
                int ctgNo = rs.getInt(6);

                System.out.println(
                    "제품번호 \t\t\t제품명 \t\t\t\t\t\t\t\t\t\t 가격 \t\t\t\t\t\t  브랜드 \t\t\t 색상  \t 넘버");
                System.out.format("%-10s\t %-20s\t %-10d %6s %13s \t%3d\n"
                    , prdNo, prdName, prdPrice, prdMaker, prdColor, ctgNo);
            }

            con.close();
            st.close();
            rs.close();

            System.out.println("----전체 도서 정보 조회----");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
