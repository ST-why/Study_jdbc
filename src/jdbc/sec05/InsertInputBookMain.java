package jdbc.sec05;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertInputBookMain {

    public static void main(String[] args) {
        DBConnect dbConnect = new DBConnect();
        Connection con = dbConnect.getConnection();
        PreparedStatement pst = null;

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("도서 번호 입력: ");
            String bookNo = sc.nextLine();

            System.out.print("도서명 입력: ");
            String bookName = sc.nextLine();

            System.out.print("도서저자 입력: ");
            String bookAuthor = sc.nextLine();

            System.out.print("도서가격 입력: ");
            int bookPrice = sc.nextInt(); // 값을 입력하고 enter 신호 들어오면 입력된 값만 정수 처리 반환
            // 다음 입력은 처리되지 않고 남아있는 enter가 입력 값으로 들어가게 됨
            sc.nextLine(); // 남아있는 엔터 처리

            System.out.print("출판일 입력: ");
            String bookDate = sc.nextLine();

            System.out.print("도서제고 입력: ");
            int bookStock = sc.nextInt();
            sc.nextLine(); // 남아있는 엔터 처리

            System.out.print("출판사 번호 입력: ");
            String pubNo = sc.nextLine();

            String sql = "insert into book values(?,?,?,?,?,?,?)";
            pst = con.prepareStatement(sql);

            pst.setString(1, bookNo);
            pst.setString(2, bookName);
            pst.setString(3, bookAuthor);
            pst.setInt(4, bookPrice);
            pst.setString(5, bookDate);
            pst.setInt(6, bookStock);
            pst.setString(7, pubNo);

            int result = pst.executeUpdate();
            if (result > 0) {
                System.out.println("도서 등록 성공");
            } else {
                System.out.println("도서 등록 실패");
            }

            //pst.close();
            //con.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 리소드 반환 진행 - 객체 자원 반환 처리 static method 통해서 진행
            DBConnect.close(con,pst);
        }
        sc.close();
    }
}
