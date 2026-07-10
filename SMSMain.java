import java.util.ArrayList;
import java.util.Scanner;

// ═══════════════════════════════════════════════════════════════
//  STUDENT MANAGEMENT SYSTEM — Demo Main Class
//  OOP Concepts: Encapsulation, Inheritance, Polymorphism, Abstraction
// ═══════════════════════════════════════════════════════════════
public class SMSMain {
    private static Scanner sc      = new Scanner(System.in);
    private static StudentManager mgr = new StudentManager();

    public static void main(String[] args) {
        // Pre-load sample data for demo
        loadSampleData();

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     STUDENT MANAGEMENT SYSTEM (OOP Demo)     ║");
        System.out.println("║        Syasan's Career Analytics             ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        while (true) {
            printMenu();
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1: addNewStudent();      break;
                case 2: mgr.displayAll();     break;
                case 3: searchStudent();      break;
                case 4: viewStudentDetail();  break;
                case 5: mgr.displayRanking(); break;
                case 6: deptStats();          break;
                case 7: removeStudent();      break;
                case 8:
                    System.out.println("Thank you! Exiting SMS...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n┌─── MENU ───────────────────────┐");
        System.out.println("│  1. Add New Student            │");
        System.out.println("│  2. View All Students          │");
        System.out.println("│  3. Search Student (by name)   │");
        System.out.println("│  4. View Student Detail (by ID)│");
        System.out.println("│  5. Student Ranking            │");
        System.out.println("│  6. Department Statistics      │");
        System.out.println("│  7. Remove Student             │");
        System.out.println("│  8. Exit                       │");
        System.out.println("└────────────────────────────────┘");
    }

    static void addNewStudent() {
        System.out.println("\n── Add New Student ──");
        System.out.print("Name       : "); String name = sc.nextLine();
        int age = getInt("Age        : ");
        System.out.print("Email      : "); String email = sc.nextLine();
        System.out.print("Department : "); String dept  = sc.nextLine();

        Student s = new Student(name, age, email, dept);

        int n = getInt("How many subjects? : ");
        for (int i = 1; i <= n; i++) {
            double mark = getDouble("  Subject " + i + " marks: ");
            s.addMark(mark);
        }
        mgr.addStudent(s);
    }

    static void searchStudent() {
        System.out.print("Enter name to search: ");
        String kw = sc.nextLine();
        ArrayList<Student> results = mgr.searchByName(kw);
        if (results.isEmpty()) System.out.println("No students found.");
        else results.forEach(s -> System.out.println("  [" + s.getStudentId() + "] " + s.getName() + " - " + s.getDepartment()));
    }

    static void viewStudentDetail() {
        int id = getInt("Enter Student ID: ");
        Student s = mgr.searchById(id);
        if (s != null) s.display();
        else System.out.println("Student not found.");
    }

    static void deptStats() {
        System.out.print("Enter Department name: ");
        String dept = sc.nextLine();
        mgr.departmentStats(dept);
    }

    static void removeStudent() {
        int id = getInt("Enter Student ID to remove: ");
        mgr.removeStudent(id);
    }

    static void loadSampleData() {
        String[][] data = {
            {"Riya Sharma",   "21", "riya@mail.com",   "MCA"},
            {"Arjun Kumar",   "22", "arjun@mail.com",  "MCA"},
            {"Priya Devi",    "20", "priya@mail.com",  "MCA"},
            {"Dev Anand",     "23", "dev@mail.com",    "MBA"},
            {"Sneha Nair",    "21", "sneha@mail.com",  "MBA"},
            {"Karan Mehta",   "22", "karan@mail.com",  "MCA"},
        };
        double[][] marks = {
            {88, 92, 85, 90, 87},
            {74, 68, 72, 70, 76},
            {95, 98, 92, 96, 94},
            {80, 75, 82, 78, 84},
            {65, 70, 68, 72, 66},
            {55, 60, 58, 52, 61},
        };
        for (int i = 0; i < data.length; i++) {
            Student s = new Student(data[i][0], Integer.parseInt(data[i][1]), data[i][2], data[i][3]);
            for (double m : marks[i]) s.addMark(m);
            mgr.addStudent(s);
        }
        System.out.println("✓ Sample data loaded (6 students)\n");
    }

    static int getInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) { sc.next(); System.out.print("Enter number: "); }
        int val = sc.nextInt(); sc.nextLine();
        return val;
    }
    static double getDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) { sc.next(); System.out.print("Enter number: "); }
        double val = sc.nextDouble(); sc.nextLine();
        return val;
    }
}
