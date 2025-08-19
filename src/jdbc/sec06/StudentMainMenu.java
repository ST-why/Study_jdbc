package jdbc.sec06;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // System.in은 scanner 객체들끼리 공유해서 사용하는 stream
        int menuNum;
        StudentDAO dao = new StudentDAO();
        StudentDTO dto = new StudentDTO();

        while(true) {

            System.out.println("===============도서관리 프로그램=============");
            System.out.println("1. 학생 등록");
            System.out.println("2. 전체 학생 정보 조회");
            System.out.println("3. 학생 정보 수정");
            System.out.println("4. 학과번호를 통한 검색");
            System.out.println("5. 학생 정보 삭제");
            System.out.println("6. 종료");
            System.out.println("========================================");

            System.out.print("메뉴 번호 입력 : ");
            menuNum = sc.nextInt();


            switch (menuNum) {
                case 1:
                    dao.insertStudent(ReadWrite.getStdInfo(sc));
                    break;
                case 2:
                    ReadWrite.writeStdInfo(dao.getAllStudent());
                    break;
                case 3:
                    System.out.println("학번을 입력하세요");
                    ReadWrite.writeStdInfo(dao.detailStudent(sc.nextLine()));
                    dao.updateStudent(ReadWrite.getStdInfo(sc));
                    break;
                case 4:
                    System.out.println("학과명을 입력하세요");
                    ReadWrite.writeStdInfo(dao.searchStudent(sc.nextLine()));
                    break;
                case 5:
                    System.out.println("학번을 입력하세요");
                    dao.deleteStudent(sc.nextLine());
                    break;
                case 6:
                    System.out.println("-------------------------");
                    System.out.println("종료합니다");
                    System.out.println("-------------------------");
                    System.exit(0);
                    break;
                default:
                    System.out.println("잘못 된 입력입니다.");
            }


        }

    }

}
