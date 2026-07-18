package exercise01_04;

import java.util.Scanner;
public class Main01_04 {
    public static void main(String[] args) {
        // Khởi tạo đối tượng quản lý và công cụ đọc dữ liệu từ bàn phím
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        // Sử dụng while(true) để menu lặp lại liên tục cho đến khi người dùng muốn thoát
        while (true) {
            System.out.println("\n========= QUẢN LÝ SINH VIÊN =========");
            System.out.println("1. Hiển thị toàn bộ danh sách sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo ID");
            System.out.println("4. Cập nhật thông tin sinh viên");
            System.out.println("5. Xóa sinh viên");
            System.out.println("0. Thoát chương trình");
            System.out.println("=====================================");
            System.out.print("👉 Vui lòng nhập lựa chọn của bạn: ");

            // Đọc lựa chọn của người dùng dưới dạng chuỗi (String) để tránh lỗi trôi lệnh
            String choice = sc.nextLine().trim();

            // Sử dụng switch-case để điều hướng các chức năng
            switch (choice) {
                case "1":
                    manager.getAllStudents();
                    break;

                case "2":
                    System.out.println("\n--- THÊM MỚI SINH VIÊN ---");
                    System.out.print("Nhập họ và tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập ngày sinh (Định dạng YYYY-MM-DD): ");
                    String dob = sc.nextLine();

                    System.out.print("Nhập email: ");
                    String email = sc.nextLine();

                    manager.addStudent(name, dob, email);
                    break;

                case "3":
                    System.out.println("\n--- TÌM KIẾM SINH VIÊN ---");
                    System.out.print("Nhập ID sinh viên cần tìm: ");
                    try {
                        int idSearch = Integer.parseInt(sc.nextLine().trim());
                        manager.findStudentById(idSearch);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    }
                    break;

                case "4":
                    System.out.println("\n--- CẬP NHẬT SINH VIÊN ---");
                    System.out.print("Nhập ID sinh viên cần cập nhật: ");
                    try {
                        int idUpdate = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Nhập họ và tên MỚI: ");
                        String newName = sc.nextLine();

                        System.out.print("Nhập ngày sinh MỚI (YYYY-MM-DD): ");
                        String newDob = sc.nextLine();

                        System.out.print("Nhập email MỚI: ");
                        String newEmail = sc.nextLine();

                        manager.updateStudent(idUpdate, newName, newDob, newEmail);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    }
                    break;

                case "5":
                    System.out.println("\n--- XÓA SINH VIÊN ---");
                    System.out.print("Nhập ID sinh viên cần xóa: ");
                    try {
                        int idDelete = Integer.parseInt(sc.nextLine().trim());
                        manager.deleteStudent(idDelete);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    }
                    break;

                case "0":
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                    sc.close(); // Đóng Scanner để giải phóng bộ nhớ
                    System.exit(0); // Lệnh kết thúc hoàn toàn chương trình Java
                    break;

                default:
                    // Bắt lỗi nếu người dùng nhập số linh tinh (VD: 9, 10, abc)
                    System.out.println("❌ Lựa chọn không hợp lệ. Vui lòng chỉ chọn từ 0 đến 5!");
                    break;
            }
        }
    }
}