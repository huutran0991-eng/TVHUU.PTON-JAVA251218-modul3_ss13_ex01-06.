package exercise06;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskManagement {

    public void addTask(String taskName, String status) {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call add_task(?, ?)}");
            call.setString(1, taskName);
            call.setString(2, status);
            call.executeUpdate();
            System.out.println("✅ Đã thêm công việc thành công!");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi thêm công việc: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }

    public void listTasks() {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call list_tasks()}");
            ResultSet rs = call.executeQuery();
            System.out.println("\n--- DANH SÁCH CÔNG VIỆC ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("ID: %d | Tên: %s | Trạng thái: %s\n",
                        rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
            if (!hasData) System.out.println("Danh sách công việc đang trống!");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi lấy danh sách: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call update_task_status(?, ?)}");
            call.setInt(1, taskId);
            call.setString(2, status);
            int rows = call.executeUpdate();
            if (rows > 0) System.out.println("✅ Đã cập nhật trạng thái cho công việc ID " + taskId);
            else System.out.println("❌ Không tìm thấy công việc mang ID " + taskId);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi cập nhật: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }

    public void deleteTask(int taskId) {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call delete_task(?)}");
            call.setInt(1, taskId);
            int rows = call.executeUpdate();
            if (rows > 0) System.out.println("✅ Đã xóa công việc ID " + taskId);
            else System.out.println("❌ Không tìm thấy công việc mang ID " + taskId);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi xóa công việc: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }

    public void searchTaskByName(String taskName) {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call search_task_by_name(?)}");
            call.setString(1, taskName);
            ResultSet rs = call.executeQuery();
            System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("ID: %d | Tên: %s | Trạng thái: %s\n",
                        rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
            if (!hasData) System.out.println("Không tìm thấy công việc nào khớp với từ khóa: " + taskName);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi tìm kiếm: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }

    public void taskStatistics() {
        Connection conn = database_ToDoList.openConnection();
        try {
            CallableStatement call = conn.prepareCall("{call task_statistics()}");
            ResultSet rs = call.executeQuery();
            System.out.println("\n--- THỐNG KÊ CÔNG VIỆC ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("Trạng thái: %s | Số lượng: %d\n",
                        rs.getString("status"), rs.getInt("total"));
            }
            if (!hasData) System.out.println("Chưa có dữ liệu để thống kê.");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi thống kê: " + e.getMessage());
        } finally {
            database_ToDoList.closeConnection(conn);
        }
    }
}
