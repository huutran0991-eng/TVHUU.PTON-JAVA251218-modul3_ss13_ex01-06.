CREATE DATABASE Students;
use Students;

-- Tạo bảng Students theo đúng yêu cầu
CREATE TABLE Students (
                          student_id INT AUTO_INCREMENT PRIMARY KEY, -- Khóa chính, tự động tăng
                          full_name VARCHAR(100) NOT NULL,           -- Họ tên, không được để trống
                          date_of_birth DATE NOT NULL,               -- Ngày sinh, không được để trống
                          email VARCHAR(100) NOT NULL UNIQUE         -- Email, không được trống và không được trùng lặp
);
-- 1. Thủ tục lấy danh sách tất cả sinh viên
DELIMITER //
CREATE PROCEDURE get_all_students()
BEGIN
SELECT * FROM Students;
END //
DELIMITER ;

-- 2. Thủ tục thêm mới một sinh viên
DELIMITER //
CREATE PROCEDURE add_student(
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
INSERT INTO Students (full_name, date_of_birth, email)
VALUES (in_full_name, in_date_of_birth, in_email);
END //
DELIMITER ;

-- 3. Thủ tục cập nhật thông tin sinh viên
DELIMITER //
CREATE PROCEDURE update_student(
    IN in_id INT,
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
UPDATE Students
SET full_name = in_full_name,
    date_of_birth = in_date_of_birth,
    email = in_email
WHERE student_id = in_id;
END //
DELIMITER ;

-- 4. Thủ tục tìm kiếm sinh viên theo ID
DELIMITER //
CREATE PROCEDURE find_student_by_id(
    IN in_id INT
)
BEGIN
SELECT * FROM Students
WHERE student_id = in_id;
END //
DELIMITER ;

-- 5. Thủ tục xóa sinh viên theo ID
DELIMITER //
CREATE PROCEDURE delete_student(
    IN in_id INT
)
BEGIN
DELETE FROM Students
WHERE student_id = in_id;
END //
DELIMITER ;