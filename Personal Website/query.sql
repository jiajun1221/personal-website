--  DATA INSERTED DEMO
CREATE DATABASE School;

USE School;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    grade DECIMAL(4, 2),
    enrollment_date DATE
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100),
    credits INT
);

CREATE TABLE enrollments (
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

-- Insert sample data
INSERT INTO students (name, age, grade, enrollment_date) VALUES
('Alice', 20, 85.5, '2022-01-15'),
('Bob', 22, 92.0, '2022-01-16'),
('Charlie', 19, 75.0, '2023-01-10'),
('Diana', 21, 88.0, '2023-01-11');

INSERT INTO courses (course_name, credits) VALUES
('Mathematics', 3),
('Physics', 4),
('Computer Science', 3);

INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES
(1, 1, '2022-02-01'),
(1, 2, '2022-02-01'),
(2, 2, '2022-02-15'),
(3, 1, '2023-01-15'),
(4, 3, '2023-01-20');


-- TUTORIALS START

-- Basic Queries
-- 1. Retrieve all students and their details:
SELECT * FROM students;

-- 2. Get all courses with more than 3 credits:
SELECT * FROM courses WHERE credits > 3;

-- 3. Find students who enrolled after January 1, 2023:
SELECT * FROM students WHERE enrollment_date > '2023-01-01';

-- 4. Retrieve the names and grades of students whose grades are above 80:
SELECT names, grades FROM student WHERE grade > 80;

-- Aggregate Functions
-- 5. Find the total number of students:
SELECT COUNT(*) AS total_students FROM students;

-- 6. Calculate the average grade of all students:
SELECT AVG(*) AS total_grade FROM students;

-- 7. Find the highest and lowest grades:
SELECT MAX(grade) AS highest_grade, MIN(grade) AS lowest_grade FROM students;

-- 8. Count how many students enrolled in each year:
SELECT YEAR(enrollment_date) AS enrollment_year, COUNT(*) AS total_students
FROM students
GROUP BY YEAR(enrollment_date);

-- Joins
-- 9. Get all students with their enrolled courses:
SELECT students.name, courses.course_name 
FROM students 
JOIN enrollments ON students.id = enrollments.students_id;
JOIN courses ON enrollments.course_id = courses.course_id;

-- 10. Find students who are enrolled in "Physics":
SELECT students.name FROM students
JOIN enrollment ON students.id = enrollments.student_id
JOIN courses ON enrollments.courses_id = courses_id;
WHERE course_name = "Physics"

-- 11. List all courses along with the number of students enrolled in each:
SELECT courses.course_name, COUNT(students.student_id) AS enrolled_students
FROM courses
LEFT JOIN enrollments ON courses.course_id = enrollment.course_id
GROUP BY courses.course_name;

-- Subqueries
-- 12. Find the names of students with the highest grade:
SELECT name
FROM students
WHERE grade = (SELECT MAX(grade) FROM students);

-- 13. List courses in which more than 1 student is enrolled:
SELECT course_name
FROM courses
WHERE course_id IN (
    SELECT course_id
    FROM enrollments
    GROUP BY course_id
    HAVING COUNT(student_id) > 1
);

-- 14. Find students who are not enrolled in any courses:
SELECT name
FROM students
WHERE id NOT IN (SELECT student_id FROM enrollments);


-- Advanced Queries
-- 15. Calculate the average grade of students enrolled in each course:
SELECT c.course_name, AVG(s.grade) AS average_grade
FROM students s
JOIN enrollments e ON s.id = e.student_id
JOIN courses c ON e.course_id = c.course_id
GROUP BY c.course_name;


-- 16. Find students enrolled in multiple courses:
SELECT s.name, COUNT(e.course_id) AS course_count
FROM students s
JOIN enrollments e ON s.id = e.student_id
GROUP BY s.name
HAVING course_count > 1;

-- 17. List students and their total credits:
SELECT s.name, SUM(c.credits) AS total_credits
FROM students s
JOIN enrollments e ON s.id = e.student_id
JOIN courses c ON e.course_id = c.course_id
GROUP BY s.name;


--Challenge Questions
-- 18. Find the course with the maximum number of enrollments:
SELECT c.course_name
FROM courses c
JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_name
ORDER BY COUNT(e.student_id) DESC
LIMIT 1;

-- 19. Retrieve the top 3 students by grade:
SELECT name, grade
FROM students
ORDER BY grade DESC
LIMIT 3;

-- 20. Get the number of students enrolled in each year along with their average grades:
SELECT YEAR(e.enrollment_date) AS year, COUNT(s.id) AS total_students, AVG(s.grade) AS avg_grade
FROM students s
JOIN enrollments e ON s.id = e.student_id
GROUP BY YEAR(e.enrollment_date);