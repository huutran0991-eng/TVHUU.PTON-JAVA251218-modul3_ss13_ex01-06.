package exercise01_04;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB01_04 {
    // static có thể gọi hàm bằng cú pháp mà không cần tạo đối tượng new vd: ConnectionDB.openConnection()
    public static Connection openConnection(){
        // Connection conn = null; tạo dữ liệu rỗng đề phòng dữ liệu database còn dư thừa và chuẩn bị thêm dữ liệu vào database
        Connection conn = null;
        // try catch để thực hiện xử lý lỗi khi kết nối database
        try {
            // Phân biệt kết nối đến cơ sở dữ liệu nào
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Students","root","12345678");
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;

    }
    // Truyền tham số Connection conn vào hàm close để nó biết đang thực hiện đống cái gì
    public static void closeConnection(Connection conn){
        try {
            // if để kiểm tra conn nó đang chứa dữ liệu và thực hiện đóng lại
            if(conn != null){
                conn.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        // bắt đầu gọi hàm openConnection gán vào biến conn
        Connection conn = openConnection();
        System.out.println("Kết nối thành công");
        // Gọi hàm đóng (static) truyền vào tham số conn
        ConnectionDB01_04.closeConnection(conn);

    }
}

