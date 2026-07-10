import java.util.ArrayList;

// INHERITANCE — Student extends Person
public class Student extends Person {
    private static int nextId = 1001;      // auto-increment ID
    private int    studentId;
    private String department;
    private ArrayList<Double> marksList;   // marks for multiple subjects

    public Student(String name, int age, String email, String department) {
        super(name, age, email);           // call Person constructor
        this.studentId  = nextId++;
        this.department = department;
        this.marksList  = new ArrayList<>();
    }

    // Add subject mark
    public void addMark(double mark) {
        if (mark >= 0 && mark <= 100) marksList.add(mark);
        else System.out.println("Invalid mark! Must be 0-100.");
    }

    // Calculate average
    public double getAverage() {
        if (marksList.isEmpty()) return 0;
        double sum = 0;
        for (double m : marksList) sum += m;
        return sum / marksList.size();
    }

    // Calculate grade based on average
    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "S - Outstanding";
        if (avg >= 80) return "A - Excellent";
        if (avg >= 70) return "B - Good";
        if (avg >= 60) return "C - Average";
        if (avg >= 50) return "D - Pass";
        return "F - Fail";
    }

    public boolean hasPassed() { return getAverage() >= 50; }

    // Getters
    public int    getStudentId()  { return studentId; }
    public String getDepartment() { return department; }
    public ArrayList<Double> getMarksList() { return marksList; }

    // POLYMORPHISM — overrides Person's abstract display()
    @Override
    public void display() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.printf("│  Student ID : %-27d│%n", studentId);
        System.out.printf("│  Name       : %-27s│%n", getName());
        System.out.printf("│  Age        : %-27d│%n", getAge());
        System.out.printf("│  Email      : %-27s│%n", getEmail());
        System.out.printf("│  Department : %-27s│%n", department);
        System.out.printf("│  Marks      : %-27s│%n", marksList.toString());
        System.out.printf("│  Average    : %-27.2f│%n", getAverage());
        System.out.printf("│  Grade      : %-27s│%n", getGrade());
        System.out.printf("│  Status     : %-27s│%n", hasPassed() ? "PASSED ✓" : "FAILED ✗");
        System.out.println("└─────────────────────────────────────────┘");
    }
}
