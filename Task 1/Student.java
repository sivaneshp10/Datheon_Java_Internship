import java.util.HashMap;
import java.util.Map;

public class Student {

    private int id;
    private String name;
    private Map<String, Double> grades;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Double> getGrades() {
        return grades;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name;
    }

    public void addGrade(String subject, double score) {

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                "Score must be between 0 and 100."
            );
        }

        grades.put(subject, score);
    }

    public double calculateGPA() {

        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (double score : grades.values()) {
            total += score;
        }

        return total / grades.size();
    }
    @Override
public String toString() {
    return "Student ID: " + id +
           ", Name: " + name +
           ", GPA: " + String.format("%.2f", calculateGPA());
}
} 