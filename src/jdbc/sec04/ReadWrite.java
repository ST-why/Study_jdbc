package jdbc.sec04;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class ReadWrite {

    public static BookDTO getBookInfo(Scanner sc) {
        BookDTO dto = null;

        try {

            System.out.print("책 번호: ");
            String bookNo = sc.nextLine();

            System.out.print("책 이름: ");
            String bookName = sc.nextLine();

            System.out.print("책 가격:");
            int bookPrice = sc.nextInt();
            sc.nextLine();

            System.out.print("출판일: ");
            String bookDay = sc.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date bookdate = sdf.parse(bookDay);

            System.out.print("출판사 번호");
            String pubNo = sc.nextLine();

            dto = new BookDTO(bookNo, bookName, bookPrice, (java.sql.Date) bookdate, pubNo);

        } catch (Exception e) {
            System.out.println("입력오류");
            e.printStackTrace();
        }

        return dto;
    }

    public static void writeBookInfo(ArrayList<BookDTO> bookList) {
        System.out.println("----------전체 정보 조회------------");
        System.out.format("%-5s\t %-20s\t %-10d\t %-10d\t %10s\n", "책 번호", "책 이름", "책 가격", "출판일",
            "출판사 번호");

        for (BookDTO book : bookList) {
            String bookNo = book.getBookNo();
            String bookName = book.getBookName();
            int bookPrice = book.getBookPrice();
            Date bookdate = book.getBookDate();
            String pubNo = book.getPubNo();

            System.out.format("%-5s\t %-20s\t %-10d\t %-10d\t %10s\n", bookNo, bookName, bookPrice,
                bookdate, pubNo);

        }
    }

    public static void writeBookInfo(BookDTO book) {
        System.out.println("----------책 정보 조회------------");
        System.out.format("%-5s\t %-20s\t %-10d\t %-10d\t %10s\n", "책 번호", "책 이름", "책 가격", "출판일",
            "출판사 번호");

        String bookNo = book.getBookNo();
        String bookName = book.getBookName();
        int bookPrice = book.getBookPrice();
        Date bookdate = book.getBookDate();
        String pubNo = book.getPubNo();

        System.out.format("%-5s\t %-20s\t %-10d\t %-10d\t %10s\n", bookNo, bookName, bookPrice,
            bookdate, pubNo);
    }

}
