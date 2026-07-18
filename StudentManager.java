package exercise01_04;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentManager {

    // 1. Lấy tất cả sinh viên
    public void getAllStudents() {
        Connection conn = ConnectionDB01_04.openConnection();
        String sql = "{call get_all_students()}";

        try {
            CallableStatement call = conn.prepareCall(sql);
            ResultSet rs = call.executeQuery();
            System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Tên: %s | Ngày sinh: %s | Email: %s\n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getDate("date_of_birth"),
                        rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Lỗi lấy danh sách: " + e.getMessage());
        } finally {
            ConnectionDB01_04.closeConnection(conn);
        }
    }

    // 2. Thêm mới sinh viên
    public void addStudent(String fullName, String dob, String email) {
        Connection conn = ConnectionDB01_04.openConnection();
        String sql = "{call add_student(?, ?, ?)}"; // 3 dấu chấm hỏi tương ứng 3 tham số

        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setString(1, fullName);
            call.setDate(2, java.sql.Date.valueOf(dob)); // Chuyển chuỗi "YYYY-MM-DD" thành kiểu Date
            call.setString(3, email);

            int rowsAffected = call.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Thêm sinh viên thành công!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Lỗi thêm sinh viên: " + e.getMessage());
        } finally {
            ConnectionDB01_04.closeConnection(conn);
        }
    }

    // 3. Cập nhật thông tin sinh viên
    public void updateStudent(int id, String fullName, String dob, String email) {
        Connection conn = ConnectionDB01_04.openConnection();
        String sql = "{call update_student(?, ?, ?, ?)}"; // 4 tham số

        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setInt(1, id);
            call.setString(2, fullName);
            call.setDate(3, java.sql.Date.valueOf(dob));
            call.setString(4, email);

            int rowsAffected = call.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Cập nhật thành công sinh viên ID: " + id);
            } else {
                System.out.println(" Không tìm thấy sinh viên ID: " + id + " để cập nhật.");
            }
        } catch (SQLException e) {
            System.out.println(" Lỗi cập nhật: " + e.getMessage());
        } finally {
            ConnectionDB01_04.closeConnection(conn);
        }
    }

    // 4. Tìm sinh viên theo ID (Đã áp dụng Validate logic như bài học trước)
    public void findStudentById(int id) {
        Connection conn = ConnectionDB01_04.openConnection();
        String sql = "{call find_student_by_id(?)}";

        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setInt(1, id);
            ResultSet rs = call.executeQuery();

            if (rs.next()) { // Kỹ thuật validate: kiểm tra xem có dữ liệu trả về không
                System.out.println("\n✅ Đã tìm thấy sinh viên:");
                System.out.printf("ID: %d | Tên: %s | Ngày sinh: %s | Email: %s\n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getDate("date_of_birth"),
                        rs.getString("email"));
            } else {
                System.out.println("\n Không tìm thấy sinh viên nào mang ID số: " + id);
            }
        } catch (SQLException e) {
            System.out.println(" Lỗi tìm kiếm: " + e.getMessage());
        } finally {
            ConnectionDB01_04.closeConnection(conn);
        }
    }

    // 5. Xóa sinh viên
    public void deleteStudent(int id) {
        Connection conn = ConnectionDB01_04.openConnection();
        String sql = "{call delete_student(?)}";

        try {
            CallableStatement call = conn.prepareCall(sql);
            call.setInt(1, id);

            int rowsAffected = call.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Đã xóa thành công sinh viên ID: " + id);
            } else {
                System.out.println(" Xóa thất bại. Không tồn tại sinh viên ID: " + id);
            }
        } catch (SQLException e) {
            System.out.println(" Lỗi xóa sinh viên: " + e.getMessage());
        } finally {
            ConnectionDB01_04.closeConnection(conn);
        }
    }
}