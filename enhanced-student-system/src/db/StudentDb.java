package db;

import model.entities.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDb {

    private final List<Student> studentList;

    public StudentDb() {
        studentList = new ArrayList<>() {{
            add(new Student("Bidinmessi", Student.Gender.MALE, LocalDate.now().minusYears(21)));
            add(new Student("Kimlong", Student.Gender.MALE, LocalDate.of(2012, 5, 12)));
            add(new Student("Longfou", Student.Gender.MALE, LocalDate.of(2005, 1, 23)));
            add(new Student("Sokha", Student.Gender.FEMALE, LocalDate.of(2008, 3, 15)));
            add(new Student("Dara", Student.Gender.MALE, LocalDate.of(2006, 7, 22)));
            add(new Student("Channary", Student.Gender.FEMALE, LocalDate.of(2010, 11, 8)));
            add(new Student("Vanna", Student.Gender.FEMALE, LocalDate.of(2007, 1, 30)));
            add(new Student("Sovann", Student.Gender.MALE, LocalDate.of(2009, 9, 12)));
        }};
    }

    public List<Student> getStudentList() {
        return studentList;
    }
}
