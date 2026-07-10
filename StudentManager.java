import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// ENCAPSULATION — manages all student records
public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    // Add student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✓ Student added: " + s.getName() + " (ID: " + s.getStudentId() + ")");
    }

    // Remove student by ID
    public boolean removeStudent(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                System.out.println("✓ Student removed: " + s.getName());
                return true;
            }
        }
        System.out.println("✗ Student ID " + id + " not found.");
        return false;
    }

    // Search by name (partial match)
    public ArrayList<Student> searchByName(String keyword) {
        ArrayList<Student> results = new ArrayList<>();
        for (Student s : students)
            if (s.getName().toLowerCase().contains(keyword.toLowerCase()))
                results.add(s);
        return results;
    }

    // Search by ID
    public Student searchById(int id) {
        for (Student s : students)
            if (s.getStudentId() == id) return s;
        return null;
    }

    // Search by department
    public ArrayList<Student> searchByDept(String dept) {
        ArrayList<Student> results = new ArrayList<>();
        for (Student s : students)
            if (s.getDepartment().equalsIgnoreCase(dept)) results.add(s);
        return results;
    }

    // Display all students (summary)
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n╔══════╦══════════════════╦══════╦══════════════╦═══════╦═══════════════════╗");
        System.out.println("║  ID  ║ Name             ║ Age  ║ Department   ║  Avg  ║ Grade             ║");
        System.out.println("╠══════╬══════════════════╬══════╬══════════════╬═══════╬═══════════════════╣");
        for (Student s : students) {
            System.out.printf("║ %4d ║ %-16s ║ %4d ║ %-12s ║ %5.1f ║ %-17s ║%n",
                s.getStudentId(), s.getName(), s.getAge(),
                s.getDepartment(), s.getAverage(), s.getGrade());
        }
        System.out.println("╚══════╩══════════════════╩══════╩══════════════╩═══════╩═══════════════════╝");
        System.out.println("Total Students: " + students.size());
    }

    // Sort by average marks (descending)
    public void displayRanking() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort((a, b) -> Double.compare(b.getAverage(), a.getAverage()));
        System.out.println("\n🏆 STUDENT RANKING (by Average):");
        int rank = 1;
        for (Student s : sorted) {
            System.out.printf("  %2d. %-18s | Avg: %5.1f | %s%n",
                rank++, s.getName(), s.getAverage(), s.getGrade());
        }
    }

    // Department statistics
    public void departmentStats(String dept) {
        ArrayList<Student> deptStudents = searchByDept(dept);
        if (deptStudents.isEmpty()) { System.out.println("No students in " + dept); return; }
        double sum = 0, max = 0, min = 100;
        int passed = 0;
        for (Student s : deptStudents) {
            double avg = s.getAverage();
            sum += avg;
            if (avg > max) max = avg;
            if (avg < min) min = avg;
            if (s.hasPassed()) passed++;
        }
        System.out.println("\n📊 Stats for Department: " + dept);
        System.out.printf("  Total  : %d%n", deptStudents.size());
        System.out.printf("  Average: %.2f%n", sum / deptStudents.size());
        System.out.printf("  Highest: %.2f%n", max);
        System.out.printf("  Lowest : %.2f%n", min);
        System.out.printf("  Passed : %d / %d%n", passed, deptStudents.size());
    }

    public int getTotalStudents() { return students.size(); }
}
