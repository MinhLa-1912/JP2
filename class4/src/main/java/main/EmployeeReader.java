package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class EmployeeReader {
    public List<Employee> read() {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("employee.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    Employee emp = new Employee();
                    data[0].trim();
                    data[1].trim();
                    Float.parseFloat(data[2].trim());
                    data[3].trim();
                    data[4].trim();

                    employees.add(emp);
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file" + e.getMessage());
        }
        return employees;
    }
}
