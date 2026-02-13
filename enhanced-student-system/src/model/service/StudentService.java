package model.service;

import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.dto.PaginatedStudentResponse;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto requestDto);

    List<StudentResponseDto> getAllStudents();
    

    PaginatedStudentResponse getAllStudents(int offset, int limit);

    StudentResponseDto getStudentById(Long id);

    boolean deleteById(Long id);

    StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto);
}
