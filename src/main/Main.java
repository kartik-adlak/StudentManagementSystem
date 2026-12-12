package main;

import java.util.Scanner;

import model.Student;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    Student student = new Student(
                        id, name, age, course, marks, phone
                    );

                    service.addStudent(student);

                    break;

                case 2:

                    service.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    Student found = service.searchStudent(searchId);

                    if (found != null) {
                        System.out.println("\nStudent Found!");
                        System.out.println(found);
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    boolean updated = service.updateStudent(
                        updateId, newName, newAge,
                        newCourse, newMarks, newPhone
                    );

                    if (updated) {
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    boolean deleted = service.deleteStudent(deleteId);

                    if (deleted) {
                        System.out.println("Student deleted successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using SMS!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}

