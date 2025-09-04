package main;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        EmployeeReader reader = new EmployeeReader();
        List<Employee> employees = reader.read();

        EmployeeWriter writer = new EmployeeWriter();

        for (Employee emp : employees) {
            EmployeeRunner runner = new EmployeeRunner(emp, writer);
            runner.start();
        }
    }
}
