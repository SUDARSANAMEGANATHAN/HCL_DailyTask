
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {

        // 1. Create student records
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", "CSE", 5, 88, 92, 85));
        students.add(new Student(102, "Priya", "IT", 5, 76, 81, 79));
        students.add(new Student(103, "Kavin", "CSE", 5, 95, 91, 94));
        students.add(new Student(104, "Divya", "ECE", 5, 82, 78, 86));
        students.add(new Student(105, "Ravi", "IT", 5, 65, 70, 68));
        students.add(new Student(106, "Meena", "ECE", 5, 91, 89, 93));
        students.add(new Student(107, "Vijay", "CSE", 5, 72, 74, 70));
        students.add(new Student(108, "Anu", "IT", 5, 84, 87, 82));
        students.add(new Student(109, "Surya", "ECE", 5, 69, 73, 71));
        students.add(new Student(110, "Nila", "CSE", 5, 80, 85, 83));

        // Immutable collection
        List<Student> studentList =
                Collections.unmodifiableList(students);

        // 2. Display all student details
        System.out.println("===== ALL STUDENT DETAILS =====");

        studentList.forEach(System.out::println);

        // 3. Filter students scoring above 75%
        System.out.println("\n===== STUDENTS ABOVE 75% =====");

        Predicate<Student> highPerformance =
                student -> student.getPercentage() > 75;

        studentList.stream()
                .filter(highPerformance)
                .forEach(System.out::println);

        // 4. Calculate class average
        System.out.println("\n===== CLASS AVERAGE =====");

        double average = studentList.stream()
                .mapToDouble(Student::getAverageMarks)
                .average()
                .orElse(0.0);

        System.out.printf("Class Average: %.2f%n", average);

        // 5. Find student with highest total marks
        System.out.println("\n===== TOPPER =====");

        Optional<Student> topper = studentList.stream()
                .max(Comparator.comparingDouble(
                        Student::getTotalMarks));

        if (topper.isPresent()) {
            System.out.println("Topper: " + topper.get());
        } else {
            System.out.println("No student records available.");
        }

        // 6. Group students by department
        System.out.println("\n===== DEPARTMENT-WISE GROUPING =====");

        Map<String, List<Student>> departmentGroups =
                studentList.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment));

        departmentGroups.forEach((department, records) -> {
            System.out.println("\nDepartment: " + department);

            records.forEach(System.out::println);
        });

        // 7. Sort students by total marks
        System.out.println("\n===== STUDENTS SORTED BY TOTAL MARKS =====");

        studentList.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getTotalMarks).reversed())
                .forEach(System.out::println);

        // 8. Optional - Search student by ID
        System.out.println("\n===== SEARCH STUDENT =====");

        int searchId = 999;

        Optional<Student> searchedStudent = studentList.stream()
                .filter(student -> student.getStudentId() == searchId)
                .findFirst();

        System.out.println(
                searchedStudent.orElse(null) == null
                        ? "Student not found!"
                        : searchedStudent.get()
        );

        // 9. Asynchronous department report
        System.out.println("\n===== DEPARTMENT PERFORMANCE REPORT =====");

        CompletableFuture<Void> report =
                CompletableFuture.supplyAsync(() -> {

                    StringBuilder result = new StringBuilder();

                    departmentGroups.forEach((department, records) -> {

                        double deptAverage = records.stream()
                                .mapToDouble(Student::getAverageMarks)
                                .average()
                                .orElse(0.0);

                        double highestMarks = records.stream()
                                .mapToDouble(Student::getTotalMarks)
                                .max()
                                .orElse(0.0);

                        long highPerformers = records.stream()
                                .filter(student ->
                                        student.getPercentage() > 75)
                                .count();

                        result.append("\nDepartment: ")
                                .append(department)
                                .append("\nTotal Students: ")
                                .append(records.size())
                                .append("\nAverage Marks: ")
                                .append(String.format("%.2f", deptAverage))
                                .append("\nHighest Total Marks: ")
                                .append(highestMarks)
                                .append("\nStudents Above 75%: ")
                                .append(highPerformers)
                                .append("\n------------------------\n");
                    });

                    return result.toString();

                }).thenAccept(System.out::println);

        // Wait for asynchronous report to complete
        report.join();

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
