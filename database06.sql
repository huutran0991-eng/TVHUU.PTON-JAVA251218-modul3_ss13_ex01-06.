-- Tạo Database và sử dụng
CREATE DATABASE IF NOT EXISTS ToDoDB;
USE ToDoDB;

-- Tạo bảng tasks
CREATE TABLE IF NOT EXISTS tasks (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     task_name VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL
    );

-- 1. Thủ tục thêm công việc
DELIMITER //
CREATE PROCEDURE add_task(IN p_name VARCHAR(255), IN p_status VARCHAR(50))
BEGIN
INSERT INTO tasks (task_name, status) VALUES (p_name, p_status);
END //
DELIMITER ;

-- 2. Thủ tục liệt kê công việc
DELIMITER //
CREATE PROCEDURE list_tasks()
BEGIN
SELECT * FROM tasks;
END //
DELIMITER ;

-- 3. Thủ tục cập nhật trạng thái
DELIMITER //
CREATE PROCEDURE update_task_status(IN p_id INT, IN p_status VARCHAR(50))
BEGIN
UPDATE tasks SET status = p_status WHERE id = p_id;
END //
DELIMITER ;

-- 4. Thủ tục xóa công việc
DELIMITER //
CREATE PROCEDURE delete_task(IN p_id INT)
BEGIN
DELETE FROM tasks WHERE id = p_id;
END //
DELIMITER ;

-- 5. Thủ tục tìm kiếm công việc theo tên
DELIMITER //
CREATE PROCEDURE search_task_by_name(IN p_name VARCHAR(255))
BEGIN
    -- Sử dụng LIKE và CONCAT để tìm kiếm chuỗi có chứa từ khóa
SELECT * FROM tasks WHERE task_name LIKE CONCAT('%', p_name, '%');
END //
DELIMITER ;

-- 6. Thủ tục thống kê công việc
DELIMITER //
CREATE PROCEDURE task_statistics()
BEGIN
    -- Đếm số lượng công việc nhóm theo từng trạng thái
SELECT status, COUNT(*) as total FROM tasks GROUP BY status;
END //
DELIMITER ;