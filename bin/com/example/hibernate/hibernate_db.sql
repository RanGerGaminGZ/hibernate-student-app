USE hibernate_db;

SHOW TABLES;

SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM enrollments;

SELECT s.id, s.name, c.name, c.dob
FROM students s
JOIN enrollments e ON s.id = e.student_id
JOIN courses c ON e.course_id = c.id;