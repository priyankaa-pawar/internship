import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public Student(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.studentId = studentId;
        this.contact = contact;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age > 0) this.age = age;
        else System.out.println("Age must be positive!");
    }

    public double getGrade() { return grade; }
    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) this.grade = grade;
        else System.out.println("Grade must be between 0 and 100!");
    }

    public String getStudentId() { return studentId; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}

public class StudentSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Safe integer input
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Enter number: ");
            }
        }
    }

    // Safe double input
    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Enter number: ");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n=== ADD STUDENT ===");

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = readInt();
        while (age <= 0) {
            System.out.print("Age must be positive! Enter again: ");
            age = readInt();
        }

        System.out.print("Enter Grade (0–100): ");
        double grade = readDouble();
        while (grade < 0 || grade > 100) {
            System.out.print("Grade must be between 0–100! Enter again: ");
            grade = readDouble();
        }

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        students.add(new Student(name, age, grade, id, contact));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        System.out.println("\n=== ALL STUDENTS ===");

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-12s %-18s %-5s %-7s %-15s\n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-12s %-18s %-5d %-7.2f %-15s\n",
                    s.getStudentId(), s.getName(), s.getAge(), s.getGrade(), s.getContact());
        }
    }

    private static void searchStudent() {
        System.out.println("\n=== SEARCH STUDENT ===");
        System.out.print("Enter Student ID or Name: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(keyword) ||
                s.getName().toLowerCase().contains(keyword)) {

                System.out.println("Student Found:");
                System.out.println("ID: " + s.getStudentId());
                System.out.println("Name: " + s.getName());
                System.out.println("Age: " + s.getAge());
                System.out.println("Grade: " + s.getGrade());
                System.out.println("Contact: " + s.getContact());
                found = true;
            }
        }

        if (!found) System.out.println("No matching student found.");
    }

    private static void updateStudent() {
        System.out.println("\n=== UPDATE STUDENT ===");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Student found! Enter new details.");

                System.out.print("New Name: ");
                s.setName(scanner.nextLine());

                System.out.print("New Age: ");
                int age = readInt();
                while (age <= 0) {
                    System.out.print("Age must be positive! Enter again: ");
                    age = readInt();
                }
                s.setAge(age);

                System.out.print("New Grade (0–100): ");
                double grade = readDouble();
                while (grade < 0 || grade > 100) {
                    System.out.print("Grade must be 0–100! Enter again: ");
                    grade = readDouble();
                }
                s.setGrade(grade);

                System.out.print("New Contact: ");
                s.setContact(scanner.nextLine());

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student ID not found.");
    }

    private static void deleteStudent() {
        System.out.println("\n=== DELETE STUDENT ===");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                students.remove(s);
                System.out.println("Student deleted!");
                return;
            }
        }

        System.out.println("Student ID not found.");
    }
}
