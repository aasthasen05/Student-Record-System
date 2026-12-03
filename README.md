# Student Record & Attendance Management System

A console-based **Student Record & Attendance Management System** built with **Java**, **JDBC**, and **MySQL** using a layered **DAO (Data Access Object)** architecture. The application manages student records, course enrollments, daily attendance tracking, and relational attendance percentage reports.

## Tech Stack
* **Language:** Java (JDK 17+)
* **Database:** MySQL (`student_records_db`)
* **Connectivity:** JDBC (`MySQL Connector/J`)
* **Architecture:** Object-Oriented Programming (`model`, `dao`, `util`, `main`)
* **Version Control:** Git & GitHub

## Project Structure
```text
Student-Record-System/
├── sql/
│   └── schema.sql              # Normalized MySQL database schema and sample data
├── src/
│   ├── model/
│   │   └── Student.java        # Encapsulated OOP Student entity class
│   ├── util/
│   │   └── DBConnection.java   # JDBC connection manager with environment variable support
│   ├── dao/
│   │   ├── StudentDAO.java     # Parameterized PreparedStatement CRUD operations
│   │   └── AttendanceDAO.java  # Course enrollment, attendance marking, and JOIN reports
│   └── main/
│       └── Main.java           # Interactive CLI menu and input validation
├── .gitignore                  # Excludes compiled .class files, out/, and .jar binaries
└── README.md
```

## Database Schema Design
The MySQL database (`student_records_db`) uses four normalized tables with foreign key constraints, cascading deletes, and composite uniqueness rules:
* **`students`**: Stores `roll_no` (Primary Key), `full_name`, `branch`, and `semester`.
* **`courses`**: Stores `course_code` (Primary Key), `course_name`, and `credits`.
* **`enrollments`**: Junction table mapping `roll_no` to `course_code` (`UNIQUE (roll_no, course_code)`, `ON DELETE CASCADE`).
* **`attendance`**: Tracks `attendance_id`, `enrollment_id`, `attendance_date`, and `status` (`ENUM('Present', 'Absent')`) with `UNIQUE (enrollment_id, attendance_date)` to prevent duplicate entries on the same date.

## Key Features
* **Student CRUD Management:** Add new students, view all enrolled records, search by roll number, update semester details, and delete student records safely.
* **SQL Injection Prevention:** All database queries use parameterized `PreparedStatement` placeholders (`?`).
* **Upsert Attendance Marking:** Uses `INSERT ... ON DUPLICATE KEY UPDATE` so re-marking attendance on the same date updates the existing record cleanly.
* **Relational Attendance Reporting:** Executes multi-table `JOIN` and `LEFT JOIN` queries with `COUNT` and conditional `SUM(CASE WHEN ...)` aggregations to calculate real-time attendance percentages per subject.

## Setup & Execution

### 1. Initialize the MySQL Database
Run the schema script in MySQL Workbench or the MySQL CLI:
```sql
SOURCE sql/schema.sql;
```

### 2. Add the MySQL JDBC Driver
1. Download **MySQL Connector/J** (Platform Independent `.jar`).
2. Create a `lib/` folder in the project root and place `mysql-connector-j-*.jar` inside it.

### 3. Compile & Run (Windows PowerShell)
```powershell
mkdir -Force out
javac -cp "lib\*" -d out src\model\*.java src\util\*.java src\dao\*.java src\main\*.java

$env:DB_PASSWORD="your_mysql_password"
java -cp "out;lib\*" main.Main
```

## Sample Console Output
```text
=== Student Record & Attendance Management System ===
1. Add New Student
2. View All Students
3. Search Student by Roll No
4. Update Student Semester
5. Delete Student
6. Enroll Student in Course
7. Mark Daily Attendance
8. View Student Attendance Report
0. Exit
Enter your choice: 8
Enter Student Roll No: 24155521

--- Attendance Report for 24155521 ---
CS3001 (Database Management Systems) | Attended: 4/5 | Percentage: 80.00%
CS3002 (Operating Systems) | Attended: 3/3 | Percentage: 100.00%
```