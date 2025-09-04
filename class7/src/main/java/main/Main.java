package main;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static KhoManager khoManager = new KhoManager();
    private static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ KHO ===");
            System.out.println("1. Nhập và thêm kho");
            System.out.println("2. Hiển thị tất cả kho");
            System.out.println("3. Tìm hàng có giá trị cao nhất");
            System.out.println("4. Tìm hàng có giá trị thấp nhất");
            System.out.println("5. Tìm tên hàng có cước chuyển trả cao nhất");
            System.out.println("6. Tìm tên hàng có cước chuyển trả thấp nhất");
            System.out.println("7. Thoát");
            System.out.print("Chọn chức năng (1-7): ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    insertKho();
                    break;
                case 2:
                    queryAll();
                    break;
                case 3:
                    findMaxTriGia();
                    break;
                case 4:
                    findMinTriGia();
                    break;
                case 5:
                    findMaxCuocChuyenTro();
                    break;
                case 6:
                    findMinCuocChuyenTro();
                    break;
                case 7:
                    System.out.println("Thoát chương trình...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Vui lòng nhập số nguyên!");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }

    private static void insertKho() {
        System.out.print("Nhập tên hàng: ");
        String tenHang = scanner.nextLine().trim();
        System.out.print("Nhập số lượng: ");
        int soLuong = getIntInput();
        System.out.print("Nhập đơn giá: ");
        double donGia = scanner.nextDouble();
        scanner.nextLine(); // Xóa bộ đệm

        Kho kho = new Kho(tenHang, soLuong, donGia);
        if (KhoManager.insertKho(kho)) {
            System.out.println("OK");
        } else {
            System.out.println("NO NO");
        }
    }

    private static void queryAll(){
        KhoManager.queryAll();
    }

    private static void findMaxTriGia() {
        String tenHang = KhoManager.findMaxTriGia();
        System.out.println(tenHang);
    }

    private static void findMinTriGia() {
        String tenHang = KhoManager.findMinTriGia();
        System.out.println(tenHang);
    }

    private static void findMaxCuocChuyenTro() {
        String tenHang = KhoManager.findMaxCuocChuyenTro();
        System.out.println(tenHang);
    }

    private static void findMinCuocChuyenTro() {
        String tenHang = KhoManager.findMinCuocChuyenTro();
        System.out.println(tenHang);
    }


}