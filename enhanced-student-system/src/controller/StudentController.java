package controller;

import exception.InvalidPaginationException;
import exception.InvalidStudentDataException;
import exception.StudentException;
import exception.StudentNotFoundException;
import model.dto.PaginatedStudentResponse;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.service.StudentService;
import view.StudentView;

public class StudentController {

    private final StudentView view;
    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
    }


    public void create() {
        System.out.println("\n=== CREATE NEW STUDENT ===\n");
        try {
            StudentRequestDto request = view.displayStudenCreatetDto();
            StudentResponseDto response = service.createStudent(request);
            System.out.println();
            view.displaySuccessMessage("Student created successfully!");
            view.displaySingleStudent(response);
        } catch (InvalidStudentDataException e) {
            view.displayErrorMessage("Invalid student data: " + e.getMessage());
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to create student: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void showAllStudent() {
        System.out.println("\n=== ALL STUDENTS ===\n");
        try {
            var students = service.getAllStudents();
            view.displayStudentList(students);
            System.out.println("\n✅ Total students: " + students.size() + "\n");
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to retrieve students: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }


    public void showStudentsWithPagination() {
        System.out.println("\n=== STUDENTS (PAGINATED) ===\n");
        try {
            int offset = view.getValidatedOffset();
            int limit = view.getValidatedLimit();

            PaginatedStudentResponse response = service.getAllStudents(offset, limit);
            
            System.out.println();
            view.displayPaginatedStudentList(response);

        } catch (InvalidPaginationException e) {
            view.displayErrorMessage("Invalid pagination parameters: " + e.getMessage());
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to retrieve students: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }


    public void searchStudentById() {
        System.out.println("\n=== SEARCH STUDENT BY ID ===\n");
        try {
            Long id = view.showIdInput();
            StudentResponseDto response = service.getStudentById(id);
            
            System.out.println();
            view.displaySuccessMessage("Student found!");
            view.displaySingleStudent(response);

        } catch (StudentNotFoundException e) {
            view.displayErrorMessage(e.getMessage());
        } catch (InvalidStudentDataException e) {
            view.displayErrorMessage("Invalid ID: " + e.getMessage());
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to find student: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }


    public void update() {
        System.out.println("\n=== UPDATE STUDENT ===\n");
        try {
            Long id = view.showIdInput();
            System.out.println("\nEnter new student information:");
            StudentRequestDto request = view.displayStudenCreatetDto();
            
            StudentResponseDto response = service.updateStudent(id, request);
            
            System.out.println();
            view.displaySuccessMessage("Student updated successfully!");
            view.displaySingleStudent(response);

        } catch (StudentNotFoundException e) {
            view.displayErrorMessage(e.getMessage());
        } catch (InvalidStudentDataException e) {
            view.displayErrorMessage("Invalid student data: " + e.getMessage());
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to update student: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }


    public void delete() {
        System.out.println("\n=== DELETE STUDENT ===\n");
        try {
            Long id = view.showIdInput();
            
            boolean removed = service.deleteById(id);
            
            if (removed) {
                view.displaySuccessMessage("Student deleted successfully!");
            } else {
                view.displayErrorMessage("Failed to delete student.");
            }

        } catch (StudentNotFoundException e) {
            view.displayErrorMessage(e.getMessage());
        } catch (InvalidStudentDataException e) {
            view.displayErrorMessage("Invalid ID: " + e.getMessage());
        } catch (StudentException e) {
            view.displayErrorMessage("Failed to delete student: " + e.getMessage());
        } catch (Exception e) {
            view.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void run() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║  Welcome to Student Management System v2.0    ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");

        while (true) {
            try {
                int option = view.showMenuAndGetOption();

                switch (option) {
                    case 1 -> create();
                    case 2 -> showAllStudent();
                    case 3 -> showStudentsWithPagination();  // New: Pagination
                    case 4 -> searchStudentById();           // New: Search by ID
                    case 5 -> update();
                    case 6 -> delete();
                    case 0 -> {
                        System.out.println("\n╔════════════════════════════════════════╗");
                        System.out.print("║  ");
                        for (char ch : "Thank you for using the system!".toCharArray()) {
                            System.out.print(ch);
                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        System.out.println("  ║");
                        System.out.println("╚════════════════════════════════════════╝\n");
                        return;
                    }
                }
                
                System.out.println();
                
            } catch (Exception e) {
                view.displayErrorMessage("An unexpected error occurred in the menu: " + e.getMessage());
            }
        }
    }
}
