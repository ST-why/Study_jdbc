package jdbc.sec04;

import java.util.ArrayList;
import java.util.Scanner;

public class BookMain {

    public static void main(String[] args) {

        BookDAO dao = new BookDAO();
        Scanner sc = new Scanner(System.in);
        ArrayList<BookDTO> bookList = null;

        String bookNo;

        System.out.println("번호를 입력하세요. 1.책 입력, 2.책 삭제, 3.책 정보 수정, 4. 책 전체 조회, 5. 책 한개 조회");
        String no = sc.nextLine();
        switch (no) {
            case "1":
                dao.InsertBook(ReadWrite.getBookInfo(sc));
                break;
            case "2":
                System.out.print("책 번호를 입력하세요: ");
                bookNo = sc.nextLine();
                dao.deleteBook(bookNo);
                break;
            case "3":
                System.out.println("책 정보 수정: ");
                dao.updateBook(ReadWrite.getBookInfo(sc));
                break;
            case "4":
                bookList = dao.GetAllBooks();
                ReadWrite.writeBookInfo(bookList);
                break;
            case "5":
                System.out.println(" 책 번호 입력하세요: ");
                bookNo = sc.nextLine();
                ReadWrite.writeBookInfo(dao.getDetailBook(bookNo));


        }
    }

}
