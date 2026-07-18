package exercise06;

import java.util.Scanner;

public class Main06 {
    public static void main(String[] args) {
        TaskManagement manager = new TaskManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ TO-DO LIST =========");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Liệt kê công việc");
            System.out.println("3. Cập nhật trạng thái");
            System.out.println("4. Xóa công việc");
            System.out.println("5. Tìm kiếm công việc");
            System.out.println("6. Thống kê công việc");
            System.out.println("0. Thoát");
            System.out.println("======================================");
            System.out.print("👉 Lựa chọn: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Nhập tên công việc: ");
                        String name = sc.nextLine().trim();
                        if (name.isEmpty()) throw new IllegalArgumentException("Tên công việc không được để trống!");

                        System.out.print("Nhập trạng thái (VD: Hoàn thành / Chưa hoàn thành): ");
                        String status = sc.nextLine().trim();
                        if (status.isEmpty()) throw new IllegalArgumentException("Trạng thái không được để trống!");

                        manager.addTask(name, status);
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Lỗi: " + e.getMessage());
                    }
                    break;
                case "2":
                    manager.listTasks();
                    break;
                case "3":
                    try {
                        System.out.print("Nhập ID công việc cần cập nhật: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Nhập trạng thái MỚI: ");
                        String newStatus = sc.nextLine().trim();
                        if (newStatus.isEmpty()) throw new IllegalArgumentException("Trạng thái không được để trống!");

                        manager.updateTaskStatus(id, newStatus);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Lỗi: " + e.getMessage());
                    }
                    break;
                case "4":
                    try {
                        System.out.print("Nhập ID công việc cần xóa: ");
                        int delId = Integer.parseInt(sc.nextLine().trim());
                        manager.deleteTask(delId);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    }
                    break;
                case "5":
                    try {
                        System.out.print("Nhập tên công việc cần tìm: ");
                        String searchName = sc.nextLine().trim();
                        if (searchName.isEmpty()) throw new IllegalArgumentException("Vui lòng nhập từ khóa tìm kiếm!");
                        manager.searchTaskByName(searchName);
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Lỗi: " + e.getMessage());
                    }
                    break;
                case "6":
                    manager.taskStatistics();
                    break;
                case "0":
                    System.out.println("Đang thoát chương trình. Tạm biệt!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }
}
