CREATE DATABASE IF NOT EXISTS student_records_db;
USE student_records_db;

CREATE TABLE students (
    roll_no VARCHAR(15) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    semester INT CHECK (semester BETWEEN 1 AND 8)
);

CREATE TABLE courses (
    course_code VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL CHECK (credits > 0)
);

CREATE TABLE enrollments (
    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(15),
    course_code VARCHAR(10),
    classes_attended INT DEFAULT 0,
    total_classes INT DEFAULT 0,
    grade_point DECIMAL(4, 2) DEFAULT 0.00,
    UNIQUE (roll_no, course_code),
    FOREIGN KEY (roll_no) REFERENCES students(roll_no) ON DELETE CASCADE,
    FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE
);

INSERT INTO courses (course_code, course_name, credits) VALUES
('CS201', 'Data Structures & Algorithms', 4),
('CS202', 'Database Management Systems', 4),
('CS203', 'Operating Systems', 3);

INSERT INTO students (roll_no, full_name, branch, semester) VALUES
('2405101', 'Anita Roy', 'CSE (AI & ML)', 4),
('2405102', 'Rohan Sharma', 'CSE (DS)', 4);

INSERT INTO enrollments (roll_no, course_code, classes_attended, total_classes, grade_point) VALUES
('2405101', 'CS201', 28, 30, 9.00),
('2405101', 'CS202', 26, 30, 8.50),
('2405102', 'CS201', 21, 30, 7.50);