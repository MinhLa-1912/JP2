package main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static AssignmentDAO assignmentDAO = new AssignmentDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ ASSIGNMENT ===");
            System.out.println("1. View all assignments");
            System.out.println("2. Search by student name");
            System.out.println("3. Add new assignment");
            System.out.println("4. Update assignment");
            System.out.println("5. Delete assignment");
            System.out.println("6. Export data");
            System.out.println("7. Import data");
            System.out.println("8. Clear data");
            System.out.println("9. Exit");
            System.out.print("Chọn chức năng (1-6): ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    viewAllAssignments();
                    break;
                case 2:
                    searchByStudentName();
                    break;
                case 3:
                    addAssignment();
                    break;
                case 4:
                    updateAssignment();
                    break;
                case 5:
                    deleteAssignment();
                    break;
                case 6:
                    exportData();
                    break;
                case 7:
                    importData();
                    break;
                case 8:
                    clearData();
                    break;
                case 9:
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

    private static Date getDateInput(String prompt) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        while (true) {
            System.out.print(prompt);

            try {
                String dateStr = scanner.nextLine().trim();
                return sdf.parse(dateStr);
            } catch (ParseException e) {
                System.out.println("format: yyyy-MM-dd");
            }
        }
    }

    private static void viewAllAssignments() {
        List<Assignment> assignments = assignmentDAO.getAllAssignments();
        if (assignments.isEmpty()) {
            System.out.println("No assignment");
        }
        for (Assignment assignment : assignments) {
            System.out.println(assignment);
        }
    }

    private static void searchByStudentName() {
        System.out.print("Nhập tên học sinh để tìm kiếm: ");
        String studentName = scanner.nextLine().trim();
        List<Assignment> assignments = assignmentDAO.searchByStudentName(studentName);
        if (assignments.isEmpty()) {
            System.out.println("No student");
        }
        for (Assignment assignment : assignments) {
            System.out.println(assignment);
        }
    }

    private static void addAssignment() {
        System.out.print("Nhập ID: ");
        int id = getIntInput();

        System.out.print("Nhập tên assignment: ");
        String assignmentName = scanner.nextLine().trim();

        System.out.print("Nhập tên học sinh: ");
        String studentName = scanner.nextLine().trim();

        System.out.print("Nhập nội dung: ");
        String content = scanner.nextLine().trim();

        Date createAt = getDateInput("nhap ngay tao (yyyy-MM-dd): ");

        Assignment assignment = new Assignment(id, assignmentName, studentName, content, createAt);
        if(AssignmentDAO.addAssignMent(assignment)){
            System.out.println("add successfully");
        } else {
            System.out.println("add failed");
        }
    }

    private static void updateAssignment() {
        System.out.print("Nhập ID của assignment cần cập nhật: ");
        int id = getIntInput();

        Assignment existing = assignmentDAO.getAllAssignments().stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);

        if(existing == null) {
            System.out.println("NOT FOUND");
            return;
        }

        System.out.println("Tìm thấy assignment: " + existing);
        System.out.print("Nhập tên assignment mới: ");
        String assignmentName = scanner.nextLine().trim();
        System.out.print("Nhập tên học sinh mới: ");
        String studentName = scanner.nextLine().trim();
        System.out.print("Nhập nội dung mới: ");
        String content = scanner.nextLine().trim();
        Date createdAt = getDateInput("Nhập ngày tạo mới (yyyy-MM-dd): ");

        Assignment updated = new Assignment(id, assignmentName, studentName, content, createdAt);
        if (assignmentDAO.updateAssignment(id, updated)) {
            System.out.println("Update complete");
        } else {
            System.out.println("Failed");
        }
    }

    private static void deleteAssignment() {
        System.out.print("Nhập ID của assignment cần xóa: ");
        int id = getIntInput();
        if (assignmentDAO.deleteAssignment(id)) {
            System.out.println("complete");
        } else {
            System.out.println("failed");
        }
    }

    private static void exportData() {
        AssignmentDAO.exportData();
    }

    private static void importData() {
        AssignmentDAO.importData();
    }

    private static void clearData(){
        AssignmentDAO.clearData();
    }
}