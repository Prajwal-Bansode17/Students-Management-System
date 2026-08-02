package ui;

import service.StudentService;
import model.Student;

import java.util.List;
import java.util.Scanner;
import utils.InputValidator;
public class StudentManagement {

    private Scanner scanner = new Scanner(System.in);
    private StudentService service = new StudentService();

    public void start() {

        while (true) {

            showDashboard();
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Student by Name");
            System.out.println("7. Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    searchStudentByName();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void addStudent() {

        System.out.println("\n----- Add Student -----");

        String firstName;

        while (true) {

            System.out.print("First Name : ");

            firstName = scanner.nextLine();

            if (InputValidator.isValidName(firstName))
                break;

            System.out.println("❌ Invalid Name.");
        }

        String lastName;

        while (true) {

            System.out.print("Last Name : ");

            lastName = scanner.nextLine();

            if (InputValidator.isValidName(lastName))
                break;

            System.out.println("❌ Invalid Last Name.");
        }

        String gender;

        while (true) {

            System.out.print("Gender (Male/Female/Other): ");

            gender = scanner.nextLine();

            if (InputValidator.isValidGender(gender))
                break;

            System.out.println("❌ Invalid Gender.");
        }

        String dob;

        while (true) {

            System.out.print("DOB (YYYY-MM-DD): ");

            dob = scanner.nextLine();

            if (InputValidator.isValidDOB(dob))
                break;

            System.out.println("❌ Invalid Date Format.");
        }

        String phone;

        while (true) {

            System.out.print("Phone : ");

            phone = scanner.nextLine();

            if (InputValidator.isValidPhone(phone))
                break;

            System.out.println("❌ Phone must contain exactly 10 digits.");
        }

        String email;

        while (true) {

            System.out.print("Email : ");

            email = scanner.nextLine();

            if (InputValidator.isValidEmail(email))
                break;

            System.out.println("❌ Invalid Email.");
        }

        System.out.print("Address : ");
        String address = scanner.nextLine();

        Student student = new Student(
                firstName,
                lastName,
                gender,
                dob,
                phone,
                email,
                address
        );

        if (service.addStudent(student)) {
            System.out.println("\nStudent Added Successfully!");
        } else {
            System.out.println("\nFailed to Add Student!");
        }
    }

    private void viewStudents() {

        List<Student> students = service.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("\nNo Students Found.");
            return;
        }

        System.out.println("\n==============================================================================================================");
        System.out.printf("%-5s %-15s %-15s %-10s %-12s %-15s %-30s%n",
                "ID", "First Name", "Last Name", "Gender", "DOB", "Phone", "Email");
        System.out.println("==============================================================================================================");

        for (Student s : students) {

            System.out.printf("%-5d %-15s %-15s %-10s %-12s %-15s %-30s%n",
                    s.getStudentId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getGender(),
                    s.getDob(),
                    s.getPhone(),
                    s.getEmail());
        }

        System.out.println("==============================================================================================================");
        }

    private void searchStudent() {

        System.out.print("\nEnter Student ID: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = service.searchStudentById(id);

        if (student == null) {

            System.out.println("\nStudent Not Found!");
            return;
        }

        System.out.println("\n========== STUDENT DETAILS ==========");

        System.out.println("ID      : " + student.getStudentId());
        System.out.println("Name    : " + student.getFirstName() + " " + student.getLastName());
        System.out.println("Gender  : " + student.getGender());
        System.out.println("DOB     : " + student.getDob());
        System.out.println("Phone   : " + student.getPhone());
        System.out.println("Email   : " + student.getEmail());
        System.out.println("Address : " + student.getAddress());
    }
    private void updateStudent() {

        System.out.print("\nEnter Student ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = service.searchStudentById(id);

        if (student == null) {
            System.out.println("\nStudent Not Found!");
            return;
        }

        System.out.println("\n========== CURRENT DETAILS ==========");

        System.out.println("First Name : " + student.getFirstName());
        System.out.println("Last Name  : " + student.getLastName());
        System.out.println("Gender     : " + student.getGender());
        System.out.println("DOB        : " + student.getDob());
        System.out.println("Phone      : " + student.getPhone());
        System.out.println("Email      : " + student.getEmail());
        System.out.println("Address    : " + student.getAddress());

        System.out.println("\nPress ENTER to keep the current value.");

        System.out.print("New First Name: ");
        String input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setFirstName(input);
        }

        System.out.print("New Last Name: ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setLastName(input);
        }

        System.out.print("New Gender: ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setGender(input);
        }

        System.out.print("New DOB (YYYY-MM-DD): ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setDob(input);
        }

        System.out.print("New Phone: ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setPhone(input);
        }

        System.out.print("New Email: ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setEmail(input);
        }

        System.out.print("New Address: ");
        input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            student.setAddress(input);
        }

        if (service.updateStudent(student)) {
            System.out.println("\n✅ Student Updated Successfully!");
        } else {
            System.out.println("\n❌ Failed to Update Student!");
        }
    }
    private void deleteStudent() {

        System.out.print("\nEnter Student ID to Delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = service.searchStudentById(id);

        if (student == null) {

            System.out.println("\nStudent Not Found!");
            return;
        }

        System.out.println("\n========== STUDENT DETAILS ==========");
        System.out.println("ID      : " + student.getStudentId());
        System.out.println("Name    : " + student.getFirstName() + " " + student.getLastName());
        System.out.println("Email   : " + student.getEmail());

        System.out.print("\nAre you sure you want to delete this student? (Y/N): ");

        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("Y")) {

            if (service.deleteStudent(id)) {

                System.out.println("\n✅ Student Deleted Successfully!");

            } else {

                System.out.println("\n❌ Failed to Delete Student!");
            }

        } else {

            System.out.println("\nDelete Operation Cancelled.");
        }
    }

    private void showDashboard() {

        int total = service.getTotalStudents();
        int male = service.getMaleStudents();
        int female = service.getFemaleStudents();
        int other = service.getOtherStudents();

        double malePercent = total == 0 ? 0 : (male * 100.0) / total;
        double femalePercent = total == 0 ? 0 : (female * 100.0) / total;
        double otherPercent = total == 0 ? 0 : (other * 100.0) / total;

        System.out.println("\n====================================================");
        System.out.println("         STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================================");

        System.out.println("\n📊 DASHBOARD");
        System.out.println("----------------------------------------------------");

        System.out.printf("%-20s : %d%n", "Total Students", total);
        System.out.println();

        System.out.printf("%-20s : %d (%.1f%%)%n", "Male Students", male, malePercent);
        System.out.printf("%-20s : %d (%.1f%%)%n", "Female Students", female, femalePercent);
        System.out.printf("%-20s : %d (%.1f%%)%n", "Other Students", other, otherPercent);

        System.out.println("====================================================");
    }

    private void searchStudentByName() {

        System.out.print("\nEnter Student Name: ");

        String name = scanner.nextLine();

        List<Student> students = service.searchStudentByName(name);

        if (students.isEmpty()) {

            System.out.println("\nNo Student Found.");
            return;
        }

        System.out.println("\n==============================================================================================================");
        System.out.printf("%-5s %-15s %-15s %-10s %-12s %-15s %-30s%n",
                "ID", "First Name", "Last Name", "Gender", "DOB", "Phone", "Email");
        System.out.println("==============================================================================================================");

        for (Student s : students) {

            System.out.printf("%-5d %-15s %-15s %-10s %-12s %-15s %-30s%n",
                    s.getStudentId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getGender(),
                    s.getDob(),
                    s.getPhone(),
                    s.getEmail());
        }

        System.out.println("==============================================================================================================");
    }
    private void printStudents(List<Student> students) {

        System.out.println("\n==============================================================================================================");
        System.out.printf("%-5s %-15s %-15s %-10s %-12s %-15s %-30s%n",
                "ID", "First Name", "Last Name", "Gender", "DOB", "Phone", "Email");
        System.out.println("==============================================================================================================");

        for (Student s : students) {

            System.out.printf("%-5d %-15s %-15s %-10s %-12s %-15s %-30s%n",
                    s.getStudentId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getGender(),
                    s.getDob(),
                    s.getPhone(),
                    s.getEmail());
        }

        System.out.println("==============================================================================================================");
    }
}
