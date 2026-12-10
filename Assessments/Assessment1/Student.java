
public class Student {

    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;

    private final double subject1Marks;
    private final double subject2Marks;
    private final double subject3Marks;

    // Constructor
    public Student(int studentId, String studentName,
                   String department, int semester,
                   double subject1Marks,
                   double subject2Marks,
                   double subject3Marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;

        this.subject1Marks = subject1Marks;
        this.subject2Marks = subject2Marks;
        this.subject3Marks = subject3Marks;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    // Calculate total marks
    public double getTotalMarks() {
        return subject1Marks + subject2Marks + subject3Marks;
    }

    // Calculate average marks
    public double getAverageMarks() {
        return getTotalMarks() / 3;
    }

    // Calculate percentage
    public double getPercentage() {
        return (getTotalMarks() / 300) * 100;
    }

    // Display student details
    @Override
    public String toString() {
        return "ID: " + studentId
                + " | Name: " + studentName
                + " | Department: " + department
                + " | Semester: " + semester
                + " | Total Marks: " + getTotalMarks()
                + " | Percentage: "
                + String.format("%.2f", getPercentage()) + "%";
    }
}
