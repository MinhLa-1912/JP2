package main;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static void ghiVaoFile(List<HoDan> danhSach, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (HoDan hoDan : danhSach) {
                writer.write(hoDan.toString());
                writer.newLine();
            }
            System.out.println("Adding to file " + fileName);
        } catch (IOException e) {
            System.out.println("Error when adding to file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<HoDan> danhSachHoDan = new ArrayList<>();

        System.out.println("Nhap so luong ho dan");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin ho dan thu " + (i + 1) +":");
            System.out.println("Nhap ma ho dan: ");
            String number = scanner.nextLine().trim();

            System.out.println("Nhap ho ten ho dan: ");
            String name = scanner.nextLine().trim();

            System.out.println("Nhap thang: ");
            int month = scanner.nextInt();

            System.out.println("Nhap so dien tieu thu: ");
            int electricUsed = scanner.nextInt();

            HoDan hoDan = new HoDan(number, name, month, electricUsed);
            danhSachHoDan.add(hoDan);
        }

        System.out.println("Danh sach cac ho dan: ");
        for (HoDan hoDan : danhSachHoDan) {
            System.out.println(hoDan);
        }

        ghiVaoFile(danhSachHoDan, "danhsach.bat");

        HoDan minHoDan = danhSachHoDan.stream().min(Comparator.comparingInt(HoDan::getElectricUsed)).orElse(null);
        if (minHoDan != null) {
            List<HoDan> minList = new ArrayList<>();
            minList.add(minHoDan);
            ghiVaoFile(minList, "min.bat");
            System.out.println("Ho dan tieu thu it dien nhat da duoc luu vao file min.bat");
        }

        HoDan maxHoDan = danhSachHoDan.stream().max(Comparator.comparingInt(HoDan::getElectricUsed)).orElse(null);
        if (maxHoDan != null) {
            List<HoDan> maxList = new ArrayList<>();
            maxList.add(maxHoDan);
            ghiVaoFile(maxList, "max.bat");
            System.out.println("Ho dan tieu thu nhieu dien nhat da duoc luu vao file max.bat");
        }

        scanner.close();
    }
}