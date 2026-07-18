package exercise05;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;


public class MovieManagement {

    public void addMovie(String title, String director, int year) {
        Connection conn = database_movies.openConnection();
        String sql = "{call add_movie(?, ?, ?)}";
        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setString(1, title);
            call.setString(2, director);
            call.setInt(3, year);
            call.executeUpdate();
            System.out.println("✅ Đã thêm phim thành công!");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi thêm phim: " + e.getMessage());
        } finally {
            database_movies.closeConnection(conn);
        }
    }

    public void listMovies() {
        Connection conn = database_movies.openConnection();
        String sql = "{call list_movies()}";
        try {
            CallableStatement call = conn.prepareCall(sql);
            ResultSet rs = call.executeQuery();
            System.out.println("\n--- DANH SÁCH PHIM ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("ID: %d | Tiêu đề: %s | Đạo diễn: %s | Năm SX: %d\n",
                        rs.getInt("id"), rs.getString("title"),
                        rs.getString("director"), rs.getInt("release_year"));
            }
            if (!hasData) System.out.println("Danh sách trống!");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi lấy danh sách: " + e.getMessage());
        } finally {
            database_movies.closeConnection(conn);
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        Connection conn = database_movies.openConnection();
        String sql = "{call update_movie(?, ?, ?, ?)}";
        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setInt(1, id);
            call.setString(2, title);
            call.setString(3, director);
            call.setInt(4, year);
            int rows = call.executeUpdate();
            if (rows > 0) System.out.println("✅ Đã cập nhật phim ID " + id);
            else System.out.println("❌ Không tìm thấy phim ID " + id);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi cập nhật phim: " + e.getMessage());
        } finally {
           database_movies.closeConnection(conn);
        }
    }

    public void deleteMovie(int id) {
        Connection conn = database_movies.openConnection();
        String sql = "{call delete_movie(?)}";
        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setInt(1, id);
            int rows = call.executeUpdate();
            if (rows > 0) System.out.println("✅ Đã xóa phim ID " + id);
            else System.out.println("❌ Không tìm thấy phim ID " + id);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi xóa phim: " + e.getMessage());
        } finally {
            database_movies.closeConnection(conn);
        }
    }
}