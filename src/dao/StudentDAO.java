package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (roll_no, full_name, branch, semester) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getRollNo());
            stmt.setString(2, student.getFullName());
            stmt.setString(3, student.getBranch());
            stmt.setInt(4, student.getSemester());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Database Error (Add Student): " + e.getMessage());
            return false;
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT roll_no, full_name, branch, semester FROM students ORDER BY roll_no ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getString("roll_no"),
                        rs.getString("full_name"),
                        rs.getString("branch"),
                        rs.getInt("semester")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Database Error (Fetch All Students): " + e.getMessage());
        }

        return students;
    }

    public Student getStudentByRollNo(String rollNo) {
        String sql = "SELECT roll_no, full_name, branch, semester FROM students WHERE roll_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getString("roll_no"),
                            rs.getString("full_name"),
                            rs.getString("branch"),
                            rs.getInt("semester")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error (Search Student): " + e.getMessage());
        }

        return null;
    }

    public boolean updateStudentSemester(String rollNo, int newSemester) {
        String sql = "UPDATE students SET semester = ? WHERE roll_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, newSemester);
            stmt.setString(2, rollNo);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Database Error (Update Semester): " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(String rollNo) {
        String sql = "DELETE FROM students WHERE roll_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNo);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Database Error (Delete Student): " + e.getMessage());
            return false;
        }
    }
}