import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {

    private ArrayList<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    // Add Student
    // Add a new student
public void addStudent(int id, String name) {

    // Check duplicate ID
    for (Student student : students) {

        if (student.getId() == id) {
            System.out.println("Error: Student ID already exists!");
            return;
        }
    }

    // Check empty name
    if (name == null || name.trim().isEmpty()) {
        System.out.println("Error: Student name cannot be empty!");
        return;
    }

    Student student = new Student(id, name);

    students.add(student);

    System.out.println("Student added successfully!");
}

    // Display Students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\nStudent List");
        System.out.println("-------------------------");

        for (Student student : students) {
            System.out.println(
                "ID: " + student.getId()
                + " | Name: " + student.getName()
            );
        }
    }
    // Record Marks
public void recordMarks(int studentId, String subject, double score) {

    for (Student student : students) {

        if (student.getId() == studentId) {

            try {
                student.addGrade(subject, score);
                System.out.println("Marks recorded successfully!");

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            return;
        }
    }

    System.out.println("Student not found!");
}
// Compute Class Average and Median
public void computeClassAverageAndMedian() {

    if (students.isEmpty()) {
        System.out.println("No students found!");
        return;
    }

    ArrayList<Double> gpas = new ArrayList<>();

    double total = 0;

    for (Student student : students) {

        double gpa = student.calculateGPA();

        gpas.add(gpa);
        total += gpa;
    }

    double average = total / gpas.size();

    // Sort GPAs for finding median
    gpas.sort(Double::compareTo);

    double median;

    int n = gpas.size();

    if (n % 2 == 1) {
        median = gpas.get(n / 2);
    } else {
        median = (gpas.get(n / 2 - 1) + gpas.get(n / 2)) / 2;
    }

    System.out.printf("Class Average GPA: %.2f%n", average);
    System.out.printf("Class Median GPA: %.2f%n", median);
}
// Generate Report Cards
public void generateReportCards() {

    if (students.isEmpty()) {
        System.out.println("No students found!");
        return;
    }

    System.out.println("\n========== REPORT CARDS ==========");

    for (Student student : students) {

        System.out.println("\nStudent ID : " + student.getId());
        System.out.println("Name       : " + student.getName());
        System.out.println("----------------------------------");

        if (student.getGrades().isEmpty()) {
            System.out.println("No marks recorded.");
        } else {

            for (String subject : student.getGrades().keySet()) {

                double score = student.getGrades().get(subject);

                System.out.printf(
                    "%-15s : %.2f%n",
                    subject,
                    score
                );
            }
        }

        System.out.println("----------------------------------");

        System.out.printf(
            "GPA        : %.2f%n",
            student.calculateGPA()
        );

        System.out.println("==================================");
    }
}

    // Main Menu
    public void showMenu() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Compute Class Average & Median");
            System.out.println("4. Generate Report Cards");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    addStudent(id, name);
                    break;

                case 2:
    System.out.print("Enter Student ID: ");
    int studentId = sc.nextInt();

    sc.nextLine();

    System.out.print("Enter Subject: ");
    String subject = sc.nextLine();

    System.out.print("Enter Score (0-100): ");
    double score = sc.nextDouble();

    recordMarks(studentId, subject, score);
    break;

                case 3:
                    computeClassAverageAndMedian();
                    break;

                case 4:
                    generateReportCards();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {

        GradeManager manager = new GradeManager();

        manager.showMenu();
    }
}