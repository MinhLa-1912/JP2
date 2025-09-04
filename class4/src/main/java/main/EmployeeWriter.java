package main;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class EmployeeWriter {
    public void write(Employee emp) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(emp.getName() + ".bat"))) {
            writer.write(emp.toString());
            writer.newLine();
            System.out.println("Writing Employee " + emp.getName() + " in file " + emp.getName() + ".bat successfully");
        } catch (IOException e) {
            System.out.println("Error while write file " + e.getMessage());
        }
    }
}
