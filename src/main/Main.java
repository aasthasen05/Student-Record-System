package main;

import dao.AttendanceDAO;
import dao.StudentDAO;
import model.Student;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();

        while (true) {
            System.out.println("\n=== Student Record & Attendance Management System ===");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Update Student Semester");
            System.out.println("5. Delete Student");
            System.out.println("6. Enroll Student in Course");
            System.out.println("7. Mark Daily Attendance");
            System.out.println("8. View Student Attendance Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number between 0 and 8.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    String rollNo = scanner.nextLine().trim();
                    System.out.print("Enter Full Name: ");
                    String fullName = scanner.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = scanner.nextLine().trim();
                    System.out.print("Enter Semester: ");
                    int semester = Integer.parseInt(scanner.nextLine().trim());

                    Student newStudent = new Student(rollNo, fullName, branch, semester);
                    if (studentDAO.addStudent(newStudent)) {
                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Failed to add student.");
                    }
                    break;

                case 2:
                    List<Student> students = studentDAO.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n--- Enrolled Students ---");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    String searchRoll = scanner.nextLine().trim();
                    Student found = studentDAO.getStudentByRollNo(searchRoll);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("No student found with Roll No: " + searchRoll);
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll No: ");
                    String updateRoll = scanner.nextLine().trim();
                    System.out.print("Enter New Semester: ");
                    int newSem = Integer.parseInt(scanner.nextLine().trim());

                    if (studentDAO.updateStudentSemester(updateRoll, newSem)) {
                        System.out.println("Semester updated successfully.");
                    } else {
                        System.out.println("Failed to update semester. Verify Roll No.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll No to delete: ");
                    String deleteRoll = scanner.nextLine().trim();
                    if (studentDAO.deleteStudent(deleteRoll)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Failed to delete student. Verify Roll No.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student Roll No: ");
                    String enrollRoll = scanner.nextLine().trim();
                    System.out.print("Enter Course Code (e.g., CS3001): ");
                    String courseCode = scanner.nextLine().trim().toUpperCase();

                    if (attendanceDAO.enrollStudent(enrollRoll, courseCode)) {
                        System.out.println("Student enrolled in " + courseCode + ".");
                    } else {
                        System.out.println("Enrollment failed. Check Roll No, Course Code, or duplicate enrollment.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Student Roll No: ");
                    String attRoll = scanner.nextLine().trim();
                    System.out.print("Enter Course Code: ");
                    String attCourse = scanner.nextLine().trim().toUpperCase();

                    Integer enrollmentId = attendanceDAO.getEnrollmentId(attRoll, attCourse);
                    if (enrollmentId == null) {
                        System.out.println("Student is not enrolled in " + attCourse + ".");
                        break;
                    }

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    Date attDate = Date.valueOf(scanner.nextLine().trim());
                    System.out.print("Enter Status (Present / Absent): ");
                    String statusInput = scanner.nextLine().trim();
                    String status = statusInput.equalsIgnoreCase("Present") ? "Present" : "Absent";

                    if (attendanceDAO.markAttendance(enrollmentId, attDate, status)) {
                        System.out.println("Attendance recorded as " + status + ".");
                    } else {
                        System.out.println("Failed to record attendance.");
                    }
                    break;

                case 8:
                    System.out.print("Enter Student Roll No: ");
                    String reportRoll = scanner.nextLine().trim();
                    List<String> report = attendanceDAO.getAttendanceReport(reportRoll);
                    if (report.isEmpty()) {
                        System.out.println("No enrollments found for Roll No: " + reportRoll);
                    } else {
                        System.out.println("\n--- Attendance Report for " + reportRoll + " ---");
                        for (String row : report) {
                            System.out.println(row);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting application.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Enter a number between 0 and 8.");
            }
        }
    }
}