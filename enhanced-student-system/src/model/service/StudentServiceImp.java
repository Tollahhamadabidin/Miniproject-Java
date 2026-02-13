package model.service;

import exception.InvalidPaginationException;
import exception.InvalidStudentDataException;
import exception.StudentNotFoundException;
import mapper.StudentMapper;
import model.dao.StudentDao;
import model.dto.PaginatedStudentResponse;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;

import java.time.LocalDate;
import java.util.List;

public class StudentServiceImp implements StudentService {

    private final StudentDao dao;
    private final StudentMapper mapper;

    public StudentServiceImp(StudentDao dao, StudentMapper mapper) {
        this.dao = dao;
        this.mapper = mapper;
    }


    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {
        validateStudentData(requestDto);
        
        Student student = mapper.fromStudentRequestDto(requestDto);
        Student savedStudent = dao.save(student);

        return mapper.studentResponseDto(savedStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return dao.getAll().stream()
                .map(mapper::studentResponseDto)
                .toList();
    }


    @Override
    public PaginatedStudentResponse getAllStudents(int offset, int limit) {
        // Validate pagination parameters
        if (offset < 0) {
            throw new InvalidPaginationException("Offset cannot be negative. Provided: " + offset);
        }
        
        if (limit <= 0) {
            throw new InvalidPaginationException("Limit must be greater than 0. Provided: " + limit);
        }
        
        if (limit > 100) {
            throw new InvalidPaginationException("Limit cannot exceed 100. Provided: " + limit);
        }


        List<Student> students = dao.getAll(offset, limit);
        int totalRecords = dao.getTotalCount();


        List<StudentResponseDto> studentDtos = students.stream()
                .map(mapper::studentResponseDto)
                .toList();

        return PaginatedStudentResponse.of(studentDtos, offset, limit, totalRecords);
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidStudentDataException("Invalid student ID: " + id);
        }

        Student student = dao.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        return mapper.studentResponseDto(student);
    }


    @Override
    public boolean deleteById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidStudentDataException("Invalid student ID for deletion: " + id);
        }


        dao.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        return dao.removeById(id);
    }


    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto) {
        if (id == null || id <= 0) {
            throw new InvalidStudentDataException("Invalid student ID: " + id);
        }


        dao.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));


        validateStudentData(requestDto);

        Student updateStudent = mapper.fromStudentRequestDto(requestDto);
        updateStudent.setId(id);

        Student studentAfterUpdate = dao.updateById(id, updateStudent);

        if (studentAfterUpdate == null) {
            throw new StudentNotFoundException(id);
        }

        return mapper.studentResponseDto(studentAfterUpdate);
    }


    private void validateStudentData(StudentRequestDto requestDto) {

        if (requestDto.fullName() == null || requestDto.fullName().trim().isEmpty()) {
            throw new InvalidStudentDataException("Student name cannot be empty");
        }

        if (requestDto.fullName().trim().length() < 2) {
            throw new InvalidStudentDataException("Student name must be at least 2 characters long");
        }

        if (requestDto.fullName().length() > 100) {
            throw new InvalidStudentDataException("Student name cannot exceed 100 characters");
        }


        if (requestDto.gender() == null || requestDto.gender().trim().isEmpty()) {
            throw new InvalidStudentDataException("Gender cannot be empty");
        }

        String genderUpper = requestDto.gender().trim().toUpperCase();
        if (!genderUpper.equals("MALE") && !genderUpper.equals("FEMALE")) {
            throw new InvalidStudentDataException("Gender must be either MALE or FEMALE");
        }


        if (requestDto.dateOfBirth() == null) {
            throw new InvalidStudentDataException("Date of birth cannot be null");
        }

        LocalDate today = LocalDate.now();
        LocalDate minAge = today.minusYears(4);
        LocalDate maxAge = today.minusYears(100);

        if (requestDto.dateOfBirth().isAfter(minAge)) {
            throw new InvalidStudentDataException(
                    "Student must be at least 4 years old. Date of birth: " + requestDto.dateOfBirth()
            );
        }

        if (requestDto.dateOfBirth().isBefore(maxAge)) {
            throw new InvalidStudentDataException(
                    "Invalid date of birth. Student cannot be more than 100 years old"
            );
        }

        if (requestDto.dateOfBirth().isAfter(today)) {
            throw new InvalidStudentDataException(
                    "Date of birth cannot be in the future: " + requestDto.dateOfBirth()
            );
        }
    }
}
