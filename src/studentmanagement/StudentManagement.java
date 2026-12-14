
package studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<Student>();
    static Scanner sc = new Scanner(System.in);

    // Add student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Student s = new Student(id, name, department, email);
        students.add(s);

        System.out.println("Student added successfully!");
    }

    // View all students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            System.out.println("----------------------");
            s.displayDetails();
        }
    }

    // Search student
    static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found!");
                s.displayDetails();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Update student

static void updateStudent() {

    System.out.print("Enter Student ID to update: ");
    int id = sc.nextInt();
    sc.nextLine();

    for (Student s : students) {

        if (s.getId() == id) {

            System.out.println("\nWhat do you want to update?");
            System.out.println("1. Name");
            System.out.println("2. Department");
            System.out.println("3. Email");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter new name: ");
                    s.setName(sc.nextLine());
                    System.out.println("Name updated successfully!");
                    break;

                case 2:
                    System.out.print("Enter new department: ");
                    s.setDepartment(sc.nextLine());
                    System.out.println("Department updated successfully!");
                    break;

                case 3:
                    System.out.print("Enter new email: ");
                    s.setEmail(sc.nextLine());
                    System.out.println("Email updated successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            return;
        }
    }

    System.out.println("Student not found.");
}


    // Delete student
    static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
