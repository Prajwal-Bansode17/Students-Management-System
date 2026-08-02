package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentService {

    private StudentDAO dao = new StudentDAO();

    public boolean addStudent(Student student) {
        return dao.addStudent(student);
    }

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public Student searchStudentById(int id) {
        return dao.searchStudentById(id);
    }

    public boolean updateStudent(Student student) {
        return dao.updateStudent(student);
    }

    public boolean deleteStudent(int id) {
        return dao.deleteStudent(id);
    }

    public int getTotalStudents() {
        return dao.getTotalStudents();
    }

    public int getMaleStudents() {
        return dao.getMaleStudents();
    }

    public int getFemaleStudents() {
        return dao.getFemaleStudents();
    }
    public int getOtherStudents() {
        return dao.getOtherStudents();
    }
    public List<Student> searchStudentByName(String name) {
        return dao.searchStudentByName(name);
    }
}
