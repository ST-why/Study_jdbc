package jdbc.sec04;

import java.util.ArrayList;

public interface IBookDAO {

    // 책 정보 입력
    void InsertBook(BookDTO dto);

    // 모든 책 정보 조회
    ArrayList<BookDTO> GetAllBooks();

    // 상세 책 정보 1개만 조회
    BookDTO getDetailBook(String BookNo);

    // 1명 책 삭제
    void deleteBook(String BookNo);

    // 1명 책 수정
    void updateBook(BookDTO dto);

}
