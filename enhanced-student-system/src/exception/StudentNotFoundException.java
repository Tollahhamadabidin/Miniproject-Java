package exception;


public class StudentNotFoundException extends StudentException {
    public StudentNotFoundException(Long id) {
        super("Student not found with ID: " + id);
    }
}
