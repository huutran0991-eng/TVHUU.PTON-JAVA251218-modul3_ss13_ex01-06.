package exercise05;

import java.util.Scanner;

public class Main05 {
    public static void main(String[] args) {
        MovieManagement manager = new MovieManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ PHIM =========");
            System.out.println("1. Thêm Phim");
            System.out.println("2. Liệt Kê Phim");
            System.out.println("3. Sửa Phim");
            System.out.println("4. Xóa Phim");
            System.out.println("0. Thoát");
            System.out.println("================================");
            System.out.print("👉 Lựa chọn: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Nhập tiêu đề phim: ");
                        String title = sc.nextLine().trim();
                        if (title.isEmpty()) throw new IllegalArgumentException("Tiêu đề không được để trống!");

                        System.out.print("Nhập tên đạo diễn: ");
                        String director = sc.nextLine().trim();
                        if (director.isEmpty()) throw new IllegalArgumentException("Tên đạo diễn không được để trống!");

                        System.out.print("Nhập năm phát hành: ");
                        int year = Integer.parseInt(sc.nextLine().trim()); // Sẽ ném lỗi nếu nhập chữ

                        manager.addMovie(title, director, year);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: Năm phát hành phải là một số nguyên!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Lỗi: " + e.getMessage());
                    }
                    break;

                case "2":
                    manager.listMovies();
                    break;

                case "3":
                    try {
                        System.out.print("Nhập ID phim cần sửa: ");
                        int updateId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Nhập tiêu đề MỚI: ");
                        String newTitle = sc.nextLine().trim();
                        if (newTitle.isEmpty()) throw new IllegalArgumentException("Tiêu đề không được để trống!");

                        System.out.print("Nhập tên đạo diễn MỚI: ");
                        String newDirector = sc.nextLine().trim();
                        if (newDirector.isEmpty()) throw new IllegalArgumentException("Tên đạo diễn không được để trống!");

                        System.out.print("Nhập năm phát hành MỚI: ");
                        int newYear = Integer.parseInt(sc.nextLine().trim());

                        manager.updateMovie(updateId, newTitle, newDirector, newYear);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID và Năm phát hành phải là số nguyên!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Lỗi: " + e.getMessage());
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Nhập ID phim cần xóa: ");
                        int deleteId = Integer.parseInt(sc.nextLine().trim());
                        manager.deleteMovie(deleteId);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Lỗi: ID phải là một số nguyên!");
                    }
                    break;

                case "0":
                    System.out.println("Đang thoát chương trình...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }
}