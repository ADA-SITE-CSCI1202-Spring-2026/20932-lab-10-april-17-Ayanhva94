import java.util.*;
import java.util.function.Function;

class Employee {
    private String firstName;
    private String lastName;
    private double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ali", "Mammadov", 1200));
        employees.add(new Employee("Ayan", "Hasanova", 900));
        employees.add(new Employee("Leyla", "Aliyeva", 1500));

        // Lambda (formatCard)
        Function<Employee, String> formatCard = e -> "Name: " + e.getLastName() + ", " + e.getFirstName()
                + " - Salary: $" + e.getSalary();

        // Method Reference
        Function<Employee, Double> salaryPicker = Employee::getSalary;

        // Print
        for (Employee e : employees) {
            System.out.println(formatCard.apply(e));
            System.out.println("Salary only: $" + salaryPicker.apply(e));
            System.out.println("------");
        }
    }
}