import java.util.*;

class Student {
    int rollNumber;
    String name;
    String grade;

    Student(int rollNumber, String name, String grade) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return rollNumber + " - " + name + " (Grade: " + grade + ")";
    }
}

public class StudentApp {
    static List<Student> students = new ArrayList<>();

    static void addStudent(int roll, String name, String grade) {
        students.add(new Student(roll, name, grade));
    }

    static void removeStudent(int roll) {
        students.removeIf(s -> s.rollNumber == roll);
    }

    static Student searchStudent(int roll) {
        for (Student s : students) {
            if (s.rollNumber == roll) return s;
        }
        return null;
    }

    static void showAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Show All Students");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    addStudent(roll, name, grade);
                    System.out.println("Student Added!");
                    break;

                case 2:
                    System.out.print("Enter Roll Number to remove: ");
                    int removeRoll = sc.nextInt();
                    removeStudent(removeRoll);
                    System.out.println("Student Removed!");
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = sc.nextInt();
                    Student s = searchStudent(searchRoll);
                    if (s != null) {
                        System.out.println("Found: " + s);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    showAll();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
