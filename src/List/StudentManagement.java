package List;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    String course;

    Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList();
        LinkedList<Student> studentBackup = new LinkedList();
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
            case 1:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                boolean exists = false;
                for (Student s : students) {
                    if (s.id == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Student ID already exists!");
                } else {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    Student s = new Student(id, name, age, course);
                    students.add(s);
                    studentBackup.add(s);

                    System.out.println("Student added successfully!");
                }
                break;

            case 2:
                if (students.isEmpty()) {
                    System.out.println("No student records found!");
                } else {
                    System.out.println("\nStudent Details:");

                    for (Student s : students) {
                        s.display();
                    }
                }
                break;

            case 3:
                System.out.print("Enter ID to update: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                boolean found = false;

                for (Student s : students) {
                    if (s.id == updateId) {

                        System.out.print("Enter New Name: ");
                        s.name = sc.nextLine();

                        System.out.print("Enter New Age:  ");
                        s.age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Course: ");
                        s.course = sc.nextLine();

                        System.out.println("Student updated successfully!");
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found!");
                }
                break;

            case 4:
                System.out.print("Enter ID to delete: ");
                int deleteId = sc.nextInt();

                boolean removed = false;

                for (int i = 0; i < students.size(); i++) {

                    if (students.get(i).id == deleteId) {

                        Student deleted = students.remove(i);
                        studentBackup.remove(deleted);

                        System.out.println("Student deleted successfully!");
                        removed = true;
                        break;
                    }
                }

              if (!removed) {
                    System.out.println("Student not found!");
                }
                break;

            case 5:
                System.out.println("Exiting Student Management System!");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice!");
            }
        }
    }
}
