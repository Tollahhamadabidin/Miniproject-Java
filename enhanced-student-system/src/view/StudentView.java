package view;

import model.dto.PaginatedStudentResponse;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class StudentView {

    public final static Scanner scanner = new Scanner(System.in);

    // ✅ REQUIREMENT 5: Input validation in View layer
    public StudentRequestDto displayStudenCreatetDto() {
        String fullName = getValidatedFullName();
        String gender = getValidatedGender();
        LocalDate dateOfBirth = getValidatedDateOfBirth();

        return new StudentRequestDto(fullName, gender, dateOfBirth);
    }

    // ✅ REQUIREMENT 5: Validate full name with retry loop
    private String getValidatedFullName() {
        while (true) {
            System.out.print("[+] Enter Full Name: ");
            String fullName = scanner.nextLine().trim();

            if (fullName.isEmpty()) {
                System.out.println("❌ Error: Name cannot be empty. Please try again.");
                continue;
            }

            if (fullName.length() < 2) {
                System.out.println("❌ Error: Name must be at least 2 characters long. Please try again.");
                continue;
            }

            if (fullName.length() > 100) {
                System.out.println("❌ Error: Name cannot exceed 100 characters. Please try again.");
                continue;
            }

            if (!fullName.matches("^[a-zA-Z\\s]+$")) {
                System.out.println("❌ Error: Name can only contain letters and spaces. Please try again.");
                continue;
            }

            return fullName;
        }
    }

    // ✅ REQUIREMENT 5: Validate gender with retry loop
    private String getValidatedGender() {
        while (true) {
            System.out.print("[+] Enter Gender (MALE/FEMALE): ");
            String gender = scanner.nextLine().trim().toUpperCase();

            if (gender.isEmpty()) {
                System.out.println("❌ Error: Gender cannot be empty. Please try again.");
                continue;
            }

            if (gender.equals("MALE") || gender.equals("FEMALE")) {
                return gender;
            }

            System.out.println("❌ Error: Gender must be either MALE or FEMALE. Please try again.");
        }
    }

    // ✅ REQUIREMENT 5: Validate date of birth with retry loop
    private LocalDate getValidatedDateOfBirth() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            System.out.print("[+] Enter Date of Birth (Format: YYYY-MM-DD): ");
            String dobInput = scanner.nextLine().trim();

            if (dobInput.isEmpty()) {
                System.out.println("❌ Error: Date of birth cannot be empty. Please try again.");
                continue;
            }

            try {
                LocalDate dateOfBirth = LocalDate.parse(dobInput, formatter);

                LocalDate today = LocalDate.now();
                if (dateOfBirth.isAfter(today)) {
                    System.out.println("❌ Error: Date of birth cannot be in the future. Please try again.");
                    continue;
                }

                LocalDate minAge = today.minusYears(4);
                if (dateOfBirth.isAfter(minAge)) {
                    System.out.println("❌ Error: Student must be at least 4 years old. Please try again.");
                    continue;
                }

                LocalDate maxAge = today.minusYears(100);
                if (dateOfBirth.isBefore(maxAge)) {
                    System.out.println("❌ Error: Invalid date - student cannot be more than 100 years old. Please try again.");
                    continue;
                }

                return dateOfBirth;

            } catch (DateTimeParseException e) {
                System.out.println("❌ Error: Invalid date format. Please use YYYY-MM-DD (e.g., 2010-05-15)");
            }
        }
    }

    public void displaySingleStudent(StudentResponseDto studentResponseDto) {
        Table table = new Table(4, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        table.addCell("Student Information", new CellStyle(CellStyle.HorizontalAlign.center), 4);
        table.addCell("ID");
        table.addCell(studentResponseDto.id().toString(), 3);
        table.addCell("Full Name");
        table.addCell(studentResponseDto.fullName(), 3);
        table.addCell("Gender");
        table.addCell(studentResponseDto.gender(), 3);
        table.addCell("Date of Birth");
        table.addCell(studentResponseDto.dateOfBirth().toString(), 3);

        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students) {
        if (students.isEmpty()) {
            System.out.println("\n📭 No students found.\n");
            return;
        }

        Table table = new Table(4, BorderStyle.CLASSIC);
        String[] columns = {"ID", "Full Name", "Gender", "Date of Birth"};
        for (String column : columns) {
            table.addCell(column);
        }

        students.forEach(student -> {
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dateOfBirth().toString());
        });

        System.out.println(table.render());
    }

    // Display paginated results with metadata
    public void displayPaginatedStudentList(PaginatedStudentResponse response) {
        if (response.students().isEmpty()) {
            System.out.println("\n📭 No students found on this page.\n");
            return;
        }

        displayStudentList(response.students());

        System.out.println("\n" + "=".repeat(60));
        System.out.println("📄 Pagination Info:");
        System.out.println("   Page: " + response.currentPage() + " of " + response.totalPages());
        System.out.println("   Showing: " + response.students().size() + " of " + response.totalRecords() + " total students");
        System.out.println("   Page Size: " + response.pageSize());
        
        if (response.hasPrevious()) {
            System.out.println("   ⬅️  Previous page available");
        }
        if (response.hasNext()) {
            System.out.println("   ➡️  Next page available");
        }
        System.out.println("=".repeat(60) + "\n");
    }

    // ✅ REQUIREMENT 5: Validate ID input with retry loop
    public Long showIdInput() {
        while (true) {
            System.out.print("Enter Student ID: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Error: ID cannot be empty. Please try again.");
                continue;
            }

            try {
                Long id = Long.parseLong(input);
                if (id <= 0) {
                    System.out.println("❌ Error: ID must be a positive number. Please try again.");
                    continue;
                }
                return id;
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: ID must be a valid number. Please try again.");
            }
        }
    }

    // ✅ REQUIREMENT 5: Validate offset input
    public int getValidatedOffset() {
        while (true) {
            System.out.print("Enter offset (starting position, 0 or higher): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Error: Offset cannot be empty. Please try again.");
                continue;
            }

            try {
                int offset = Integer.parseInt(input);
                if (offset < 0) {
                    System.out.println("❌ Error: Offset cannot be negative. Please try again.");
                    continue;
                }
                return offset;
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Offset must be a valid number. Please try again.");
            }
        }
    }

    // ✅ REQUIREMENT 5: Validate limit input
    public int getValidatedLimit() {
        while (true) {
            System.out.print("Enter limit (number of records, 1-100): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Error: Limit cannot be empty. Please try again.");
                continue;
            }

            try {
                int limit = Integer.parseInt(input);
                if (limit <= 0) {
                    System.out.println("❌ Error: Limit must be greater than 0. Please try again.");
                    continue;
                }
                if (limit > 100) {
                    System.out.println("❌ Error: Limit cannot exceed 100. Please try again.");
                    continue;
                }
                return limit;
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Limit must be a valid number. Please try again.");
            }
        }
    }

    // ✅ REQUIREMENT 5: Validate menu option with retry loop
    public int showMenuAndGetOption() {
        while (true) {
            System.out.println("""
                    ╔═══════════════════════════════════════╗
                    ║     STUDENT MANAGEMENT SYSTEM         ║
                    ╠═══════════════════════════════════════╣
                    ║  1. Create Student                    ║
                    ║  2. Show All Students                 ║
                    ║  3. Show Students (Paginated)         ║
                    ║  4. Search Student by ID              ║
                    ║  5. Update Student by ID              ║
                    ║  6. Delete Student by ID              ║
                    ║  0. Exit                              ║
                    ╚═══════════════════════════════════════╝
                   """);
            System.out.print("Choose an option: ");

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Error: Please enter a valid option.\n");
                continue;
            }

            try {
                int option = Integer.parseInt(input);
                if (option >= 0 && option <= 6) {
                    return option;
                } else {
                    System.out.println("❌ Error: Please choose a number between 0 and 6.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Please enter a valid number.\n");
            }
        }
    }

    public void displaySuccessMessage(String message) {
        System.out.println("✅ " + message);
    }

    public void displayErrorMessage(String message) {
        System.out.println("❌ Error: " + message);
    }
}
