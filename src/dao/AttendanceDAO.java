package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public boolean enrollStudent(String rollNo, String courseCode) {
        String sql = "INSERT INTO enrollments (roll_no, course_code) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNo);
            stmt.setString(2, courseCode);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Database Error (Enroll Student): " + e.getMessage());
            return false;
        }
    }

    public boolean markAttendance(int enrollmentId, Date attendanceDate, String status) {
        String sql = "INSERT INTO attendance (enrollment_id, attendance_date, status) VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE status = VALUES(status)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, enrollmentId);
            stmt.setDate(2, attendanceDate);
            stmt.setString(3, status);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Database Error (Mark Attendance): " + e.getMessage());
            return false;
        }
    }

    public Integer getEnrollmentId(String rollNo, String courseCode) {
        String sql = "SELECT enrollment_id FROM enrollments WHERE roll_no = ? AND course_code = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNo);
            stmt.setString(2, courseCode);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("enrollment_id");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error (Fetch Enrollment ID): " + e.getMessage());
        }

        return null;
    }

    public List<String> getAttendanceReport(String rollNo) {
        List<String> report = new ArrayList<>();
        String sql = "SELECT c.course_code, c.course_name, " +
                     "COUNT(a.attendance_id) AS total_classes, " +
                     "SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) AS classes_attended " +
                     "FROM enrollments e " +
                     "JOIN courses c ON e.course_code = c.course_code " +
                     "LEFT JOIN attendance a ON e.enrollment_id = a.enrollment_id " +
                     "WHERE e.roll_no = ? " +
                     "GROUP BY c.course_code, c.course_name " +
                     "ORDER BY c.course_code ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rollNo);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String courseCode = rs.getString("course_code");
                    String courseName = rs.getString("course_name");
                    int total = rs.getInt("total_classes");
                    int attended = rs.getInt("classes_attended");
                    double percentage = (total > 0) ? (attended * 100.0 / total) : 0.0;

                    String line = String.format("%s (%s) | Attended: %d/%d | Percentage: %.2f%%",
                            courseCode, courseName, attended, total, percentage);
                    report.add(line);
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error (Attendance Report): " + e.getMessage());
        }

        return report;
    }
}