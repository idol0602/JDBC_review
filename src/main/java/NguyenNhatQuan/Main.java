package NguyenNhatQuan;

import NguyenNhatQuan.dao.StudentList;
import NguyenNhatQuan.model.Student;
import NguyenNhatQuan.util.DatabaseConnection;

import java.util.Scanner;

public class Main {
    private static StudentList studentList = new StudentList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("👉 Nhập lựa chọn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> System.out.println(studentList.getAll());
                case 2 -> addNewStudent();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> searchStudent();
                case 0 -> {
                    System.out.println("👋 Tạm biệt!");
                    DatabaseConnection.closeConnection();
                }
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   🎓 QUẢN LÝ SINH VIÊN - JDBC      ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║  1. Xem danh sách sinh viên        ║");
        System.out.println("║  2. Thêm sinh viên mới             ║");
        System.out.println("║  3. Cập nhật sinh viên             ║");
        System.out.println("║  4. Xóa sinh viên                  ║");
        System.out.println("║  5. Tìm kiếm sinh viên             ║");
        System.out.println("║  0. Thoát                          ║");
        System.out.println("╚════════════════════════════════════╝");
    }

    private static void addNewStudent() {
        System.out.println("\n➕ THÊM SINH VIÊN MỚI");
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập email: ");
        String email = scanner.nextLine();
        System.out.print("Nhập tuổi: ");
        int age = scanner.nextInt();
        System.out.print("Nhập GPA: ");
        double gpa = scanner.nextDouble();

        studentList.add(new Student(name, email, age, gpa));
    }

    private static void updateStudent() {
        System.out.println("\n✏️ CẬP NHẬT SINH VIÊN");
        System.out.print("Nhập ID sinh viên: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student existing = studentList.findById(id);
        if (existing == null) {
            System.out.println("❌ Không tìm thấy sinh viên với ID: " + id);
            return;
        }

        System.out.println("Sinh viên hiện tại: " + existing);
        System.out.print("Nhập tên mới: ");
        String name = scanner.nextLine();
        System.out.print("Nhập email mới: ");
        String email = scanner.nextLine();
        System.out.print("Nhập tuổi mới: ");
        int age = scanner.nextInt();
        System.out.print("Nhập GPA mới: ");
        double gpa = scanner.nextDouble();

        studentList.update(new Student(id, name, email, age, gpa));
    }

    private static void deleteStudent() {
        System.out.println("\n🗑️ XÓA SINH VIÊN");
        System.out.print("Nhập ID sinh viên cần xóa: ");
        int id = scanner.nextInt();
        studentList.delete(id);
    }

    private static void searchStudent() {
        System.out.print("Nhập ID sinh viên: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student existing = studentList.findById(id);
        if (existing == null) {
            System.out.println("❌ Không tìm thấy sinh viên với ID: " + id);
            return;
        }

        System.out.println("Sinh viên hiện tại: " + existing);
    }
}
