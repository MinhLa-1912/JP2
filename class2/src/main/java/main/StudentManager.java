package main;

import java.util.*;

public class StudentManager {
    private List<Student> studentList;

    public StudentManager() {
        studentList = new ArrayList<>();
    }

    public void addStudent() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter student rollNo: ");
            String rollNo = scanner.nextLine().trim();
            if (studentList.stream().anyMatch(s -> s.getRollNo().equals(rollNo))) {
                System.out.println("Student with roll number: '" + rollNo + "' is already exists");
                continue;
            }

            System.out.println("Enter class: ");
            String clazz = scanner.nextLine();

            System.out.println("Enter match score: ");
            float mathScore = getValidFloat(scanner);

            System.out.println("Enter physics score: ");
            float physicsScore = getValidFloat(scanner);

            System.out.println("Enter chemistry score: ");
            float chemistryScore = getValidFloat(scanner);

            System.out.println("Enter literature score: ");
            float literatureScore = getValidFloat(scanner);

            System.out.println("Enter english score: ");
            float englishScore = getValidFloat(scanner);

            Student student = new Student(rollNo, clazz, mathScore, physicsScore, chemistryScore, literatureScore, englishScore);
            studentList.add(student);
            System.out.println("Add new student with roll number '" + rollNo + "' successfully");
            break;
        }
    }

    public void displayAllStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No student in the list");
            return;
        }

        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public void searchStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter roll number to search: ");
        String rollNo = scanner.nextLine().trim();
        for (Student student : studentList) {
            if (student.getRollNo().equals(rollNo)) {
                System.out.println("Found" + student);
            }
        }
        System.out.println("Not found");
    }

    public Map<String, List<Student>> filterByRating() {
        Map<String, List<Student>> classificationMap = new HashMap<>();
        classificationMap.put("YEU", new ArrayList<>());
        classificationMap.put("TB", new ArrayList<>());
        classificationMap.put("KHA", new ArrayList<>());
        classificationMap.put("GIOI", new ArrayList<>());

        for (Student student : studentList) {
            String rating = student.getRating();
            if (rating.equals("YEU")) {
                classificationMap.get("YEU").add(student);
            } else if (rating.equals("TB")) {
                classificationMap.get("TB").add(student);
            } else if (rating.equals("KHA")) {
                classificationMap.get("KHA").add(student);
            } else if (rating.equals("GIOI")) {
                classificationMap.get("GIOI").add(student);
            }
        }
        return classificationMap;
    }

    public void displayClassification() {
        Map<String, List<Student>> classificationMap = filterByRating();
        boolean hasData = false;
        for (String rating : new String[]{"YEU", "TB", "KHA", "GIOI"}) {
            List<Student> students = classificationMap.get(rating);
            if (!students.isEmpty()) {
                hasData = true;
                System.out.println("Rating: " + rating);
            }
        }
    }

    private float getValidFloat(Scanner scanner) {
        while(!scanner.hasNextFloat()) {
            System.out.println("Invalid input, please enter a number");
            scanner.next();
        }
        float value = scanner.nextFloat();
        scanner.nextLine();
        return value;
    }
}
