-- Tạo cơ sở dữ liệu và sử dụng nó
CREATE DATABASE IF NOT EXISTS MovieDB;
USE MovieDB;

-- Tạo bảng movies
CREATE TABLE IF NOT EXISTS movies (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      title VARCHAR(255) NOT NULL,
    director VARCHAR(255) NOT NULL,
    release_year INT NOT NULL
    );

-- 1. Thủ tục thêm phim
DELIMITER //
CREATE PROCEDURE add_movie(IN p_title VARCHAR(255), IN p_director VARCHAR(255), IN p_year INT)
BEGIN
INSERT INTO movies (title, director, release_year) VALUES (p_title, p_director, p_year);
END //
DELIMITER ;

-- 2. Thủ tục lấy danh sách phim
DELIMITER //
CREATE PROCEDURE list_movies()
BEGIN
SELECT * FROM movies;
END //
DELIMITER ;

-- 3. Thủ tục cập nhật phim
DELIMITER //
CREATE PROCEDURE update_movie(IN p_id INT, IN p_title VARCHAR(255), IN p_director VARCHAR(255), IN p_year INT)
BEGIN
UPDATE movies
SET title = p_title, director = p_director, release_year = p_year
WHERE id = p_id;
END //
DELIMITER ;

-- 4. Thủ tục xóa phim
DELIMITER //
CREATE PROCEDURE delete_movie(IN p_id INT)
BEGIN
DELETE FROM movies WHERE id = p_id;
END //
DELIMITER ;