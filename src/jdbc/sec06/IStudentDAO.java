package jdbc.sec06;

import java.util.ArrayList;

// DAO의 메소드 표준 정의
public interface IStudentDAO {

    // 1명 학생 정보 등록
    void insertStudent(StudentDTO dto);

    // 전체 학생 정보 조회
    ArrayList<StudentDTO> getAllStudent();

    //  상세 학생 정보 조회
    //StudentDTO detailStudent(String stdNo);
    StudentDTO detailStudent(String dptName);

    //1명 하생 정보 삭제
    void deleteStudent(String stdNo);

    //1명 학생 정보 수정
    void updateStudent(StudentDTO dto);

    //과별 학생 검색: 여러 학생 반환
    ArrayList<StudentDTO> searchStudent(String dptNo);


}
