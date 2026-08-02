package dao;

import database.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDAO handles all database operations
 * such as Add, Search, Update and Delete.
 */
public class StudentDAO {

    /**
     * Add a new student.
     */
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students(first_name, last_name, gender, dob, phone, email, address) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getGender());
            pstmt.setString(4, student.getDob());
            pstmt.setString(5, student.getPhone());
            pstmt.setString(6, student.getEmail());
            pstmt.setString(7, student.getAddress());

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();

            return false;
        }
    }

    /**
     * Get all students.
     */
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(rs.getString("gender"));
                student.setDob(rs.getString("dob"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                student.setAddress(rs.getString("address"));

                students.add(student);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch students.");
            e.printStackTrace();
        }

        return students;
    }
    /**
     * Search student by ID.
     */
    public Student searchStudentById(int studentId) {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(rs.getString("gender"));
                student.setDob(rs.getString("dob"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                student.setAddress(rs.getString("address"));

                return student;
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch student details.");
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Search students by first name or last name.
     */
    public List<Student> searchStudentByName(String name) {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students WHERE first_name LIKE ? OR last_name LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            pstmt.setString(2, "%" + name + "%");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(rs.getString("gender"));
                student.setDob(rs.getString("dob"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                student.setAddress(rs.getString("address"));

                students.add(student);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch students.");
            e.printStackTrace();
        }

        return students;
    }

    /**
     * Update student details.
     */
    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET first_name=?, last_name=?, gender=?, dob=?, phone=?, email=?, address=? WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getGender());
            pstmt.setString(4, student.getDob());
            pstmt.setString(5, student.getPhone());
            pstmt.setString(6, student.getEmail());
            pstmt.setString(7, student.getAddress());
            pstmt.setInt(8, student.getStudentId());

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();

            return false;
        }
    }

    /**
     * Delete student by ID.
     */
    public boolean deleteStudent(int studentId) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();

            return false;
        }
    }
    /**
     * Get total number of students.
     */
    public int getTotalStudents() {

        String sql = "SELECT COUNT(*) FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch statistics.");
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Get total male students.
     */
    public int getMaleStudents() {

        String sql = "SELECT COUNT(*) FROM students WHERE gender = 'Male'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch statistics.");
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Get total female students.
     */
    public int getFemaleStudents() {

        String sql = "SELECT COUNT(*) FROM students WHERE gender = 'Female'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch statistics.");
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Get total students with gender 'Other'.
     */
    public int getOtherStudents() {

        String sql = "SELECT COUNT(*) FROM students WHERE gender = 'Other'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println("Unable to fetch statistics.");
            e.printStackTrace();
        }

        return 0;
    }

}