package main;

public class EmployeeRunner extends Thread{
    private Employee employee;
    public EmployeeRunner(Employee employee, EmployeeWriter writer) {
        this.employee = employee;
    }
    public void run() {
        EmployeeWriter writer = new EmployeeWriter();
        writer.write(employee);
    }
}
