package model.dao;

import db.StudentDb;
import model.entities.Student;

import java.util.List;
import java.util.Optional;

public class StudentDaoImpl implements StudentDao {

    private final StudentDb studentDb;

    public StudentDaoImpl(StudentDb studentDb) {
        this.studentDb = studentDb;
    }

    @Override
    public Student save(Student student) {
        studentDb.getStudentList().add(student);
        return student;
    }

    @Override
    public List<Student> getAll() {
        return studentDb.getStudentList();
    }


    @Override
    public List<Student> getAll(int offset, int limit) {
        List<Student> allStudents = studentDb.getStudentList();
        

        if (offset < 0 || limit <= 0) {
            return List.of();
        }
        
        if (offset >= allStudents.size()) {
            return List.of();
        }
        

        int endIndex = Math.min(offset + limit, allStudents.size());
        
        // Return sublist for pagination
        return allStudents.subList(offset, endIndex);
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentDb.getStudentList().stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    @Override
    public Boolean removeById(Long id) {
        return studentDb.getStudentList().removeIf(student -> student.getId().equals(id));
    }

    @Override
    public Student updateById(Long id, Student student) {
        for (int i = 0; i < studentDb.getStudentList().size(); i++) {
            Student existing = studentDb.getStudentList().get(i);
            if (existing.getId().equals(id)) {
                studentDb.getStudentList().set(i, student);
                return student;
            }
        }
        return null;
    }

    @Override
    public int getTotalCount() {
        return studentDb.getStudentList().size();
    }
}
