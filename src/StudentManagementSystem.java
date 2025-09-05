import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static StudentDAO studentDAO = new StudentDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseConnection.createTableIfNotExists();

        System.out.println("=== Student Management System ===");

        while (true) {
            showMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> findStudentById();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> searchStudentsByName();
                case 7 -> {
                    System.out.println("Thank you for using Student Management System!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Find Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Search Students by Name");
        System.out.println("7. Exit");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        String name = getStringInput("Enter name: ");
        String email = getStringInput("Enter email: ");
        int age = getIntInput("Enter age: ");
        String course = getStringInput("Enter course: ");

        if (validateInput(name, email, age, course)) {
            Student student = new Student(name, email, age, course);
            if (studentDAO.addStudent(student)) {
                System.out.println("Student added successfully!");
            } else {
                System.out.println("Failed to add student.");
            }
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("Total students: " + students.size());
            System.out.println("-".repeat(80));
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void findStudentById() {
        System.out.println("\n--- Find Student by ID ---");
        int id = getIntInput("Enter student ID: ");

        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println("Student found:");
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = getIntInput("Enter student ID to update: ");

        Student existingStudent = studentDAO.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        System.out.println("Current student data:");
        System.out.println(existingStudent);
        System.out.println("Enter new data (press Enter to keep current value):");

        String name = getStringInputWithDefault("Enter name: ", existingStudent.getName());
        String email = getStringInputWithDefault("Enter email: ", existingStudent.getEmail());
        int age = getIntInputWithDefault("Enter age: ", existingStudent.getAge());
        String course = getStringInputWithDefault("Enter course: ", existingStudent.getCourse());

        if (validateInput(name, email, age, course)) {
            Student updatedStudent = new Student(id, name, email, age, course);
            if (studentDAO.updateStudent(updatedStudent)) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Failed to update student.");
            }
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = getIntInput("Enter student ID to delete: ");

        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        System.out.println("Student to delete:");
        System.out.println(student);
        String confirm = getStringInput("Are you sure you want to delete this student? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Failed to delete student.");
            }
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }

    private static void searchStudentsByName() {
        System.out.println("\n--- Search Students by Name ---");
        String name = getStringInput("Enter name to search: ");

        List<Student> students = studentDAO.searchStudentsByName(name);
        if (students.isEmpty()) {
            System.out.println("No students found with name containing: " + name);
        } else {
            System.out.println("Found " + students.size() + " student(s):");
            System.out.println("-".repeat(80));
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static boolean validateInput(String name, String email, int age, String course) {
        if (name.trim().isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return false;
        }
        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Error: Invalid email format.");
            return false;
        }
        if (age < 1 || age > 149) {
            System.out.println("Error: Age must be between 1 and 149.");
            return false;
        }
        if (course.trim().isEmpty()) {
            System.out.println("Error: Course cannot be empty.");
            return false;
        }
        return true;
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static String getStringInputWithDefault(String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int getIntInputWithDefault(String prompt, int defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, keeping current value: " + defaultValue);
            return defaultValue;
        }
    }
}
