package jdbc.sec04;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookDAO implements IBookDAO {

    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList<BookDTO> bookList = new ArrayList<>();
    BookDTO dto = null;
    DBConnect dbConnect;

    public BookDAO() {
        dbConnect = new DBConnect();
    }

    @Override
    public void InsertBook(BookDTO dto) {
        try {
            String sql = "insert into book values(?,?,?,?,?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, dto.getBookNo());
            pstmt.setString(2, dto.getBookName());
            pstmt.setInt(3, dto.getBookPrice());
            pstmt.setDate(4, new java.sql.Date(dto.getBookDate().getTime()));
            pstmt.setString(5, dto.getPubNo());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                System.out.println("입력 성공");
            } else {
                System.out.println("입력 실패");
            }

        } catch (SQLException e) {
            System.out.println("입력 실패");
            e.printStackTrace();

        } finally {
            dbConnect.close(pstmt);
        }

    }

    @Override
    public ArrayList<BookDTO> GetAllBooks() {
        bookList = new ArrayList<>();
        try {
            String sql = "select * from book order by bookNo = ?";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String bookNo = rs.getString("bookNo");
                String bookName = rs.getString("bookName");
                int bookPrice = rs.getInt("bookPrice");
                Date bookDate = rs.getDate("bookDate");
                String pubNo = rs.getString("pubNo");
                dto = new BookDTO(bookNo, bookName, bookPrice, bookDate, pubNo);
                bookList.add(dto);
            }

        } catch (SQLException e) {
            System.out.println("전체 조회 실패");
            e.printStackTrace();
        } finally {
            dbConnect.close(pstmt, rs);
        }
        return bookList;
    }

    @Override
    public BookDTO getDetailBook(String BookNo) {

        try {

            String sql = "select * from book where bookNo=?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, BookNo);
            rs = pstmt.executeQuery();
            rs.next();

            String bookNo = rs.getString("bookNo");
            String bookName = rs.getString("bookName");
            int bookPrice = rs.getInt("bookPrice");
            Date bookDate = rs.getDate("bookDate");
            String pubNo = rs.getString("pubNo");

            dto = new BookDTO(bookNo, bookName, bookPrice, bookDate, pubNo);
        } catch (SQLException e) {
            System.out.println("책 조회 실패");
            e.printStackTrace();
        } finally {
            dbConnect.close(pstmt, rs);
        }

        return dto;
    }

    @Override
    public void deleteBook(String BookNo) {

        try {
            String sql = "delete from book where bookNo=?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, BookNo);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                System.out.println("삭제 성공");
            }

        } catch (SQLException e) {
            System.out.println("삭제 실패");
            e.printStackTrace();
        } finally {
            dbConnect.close(pstmt);
        }

    }

    @Override
    public void updateBook(BookDTO dto) {
        try {
            String sql = "update book set bookName = ?, bookPrice = ?, bookDate = ?, pubNo = ? where bookNo = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, dto.getBookName());
            pstmt.setInt(2, dto.getBookPrice());
            pstmt.setDate(3, new java.sql.Date(dto.getBookDate().getTime()));
            pstmt.setString(4, dto.getPubNo());
            pstmt.setString(5, dto.getBookNo());

        } catch (SQLException e) {
            System.out.println("정보 수정 실패");
            e.printStackTrace();
        } finally {
            dbConnect.close(pstmt);
        }
    }
}
