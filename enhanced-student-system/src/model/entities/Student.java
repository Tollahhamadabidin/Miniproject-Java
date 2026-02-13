package model.entities;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Random;

@ToString
@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor

public class Student {

    private Long id;
    private String fullName;
    private Gender gender;
    private LocalDate dateOfBirth;
    private LocalTime createAt;

    public Student(String fullName, Gender gender, LocalDate dateOfBirth){
        this.id = new Random().nextLong(999);
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.createAt = LocalTime.now();
    }

    public enum Gender{
        MALE, FEMALE
    }
}
