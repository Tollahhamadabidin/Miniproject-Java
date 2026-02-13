package model.dao;

import model.entities.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {

    Student save(Student student);

    List<Student> getAll();
    

    List<Student> getAll(int offset, int limit);

    Optional<Student> findById(Long id);

    Boolean removeById(Long id);

    Student updateById(Long id, Student student);

    int getTotalCount();
}
