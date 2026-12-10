
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExamples {

    static class Employee {
        int id;
        String name;
        String department;
        double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Arun", "IT", 45000),
            new Employee(2, "Priya", "HR", 30000),
            new Employee(3, "Kavin", "IT", 55000),
            new Employee(4, "Divya", "HR", 40000),
            new Employee(5, "Ravi", "Sales", 25000)
        );

        // Pipeline 1: Filter employees with salary above 30000
        List<Employee> highSalary = employees.stream()
            .filter(e -> e.getSalary() > 30000)
            .collect(Collectors.toList());

        System.out.println("Employees with salary above 30000:");
        highSalary.forEach(e ->
            System.out.println(e.getName() + " - " + e.getSalary()));

        // Pipeline 2: Convert employee names to uppercase
        List<String> upperNames = employees.stream()
            .map(e -> e.getName().toUpperCase())
            .collect(Collectors.toList());

        System.out.println("\nUppercase Names:");
        upperNames.forEach(System.out::println);

        // Pipeline 3: Average salary by department
        Map<String, Double> averageSalary = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));

        System.out.println("\nAverage Salary by Department:");
        averageSalary.forEach((department, average) ->
            System.out.println(department + " - " + average));
    }
}
