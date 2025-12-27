package main;

import dao.StudentDAO;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== STUDENT REGISTRATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Course");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            // Handle invalid menu input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // clear input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                // ADD STUDENT
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Age: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid age. Operation cancelled.");
                        sc.next();
                        break;
                    }
                    int age = sc.nextInt();

                    if (age <= 0) {
                        System.out.println("Age must be greater than 0.");
                        break;
                    }

                    Student student = new Student(name, email, course, age);
                    boolean added = dao.addStudent(student);

                    if (added) {
                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Failed to add student.");
                    }
                    break;

                // VIEW STUDENTS
                case 2:
                    List<Student> students = dao.getAllStudents();

                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\nID | Name | Email | Course | Age");
                        System.out.println("-----------------------------------");
                        for (Student s : students) {
                            System.out.println(
                                    s.getId() + " | " +
                                    s.getName() + " | " +
                                    s.getEmail() + " | " +
                                    s.getCourse() + " | " +
                                    s.getAge()
                            );
                        }
                    }
                    break;

                // UPDATE STUDENT
                case 3:
                    System.out.print("Enter Student ID to update: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        sc.next();
                        break;
                    }
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    boolean updated = dao.updateStudentCourse(updateId, newCourse);

                    if (updated) {
                        System.out.println("Student course updated successfully.");
                    } else {
                        System.out.println("No student found with ID: " + updateId);
                    }
                    break;

                // DELETE STUDENT
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        sc.next();
                        break;
                    }
                    int deleteId = sc.nextInt();

                    boolean deleted = dao.deleteStudent(deleteId);

                    if (deleted) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("No student found with ID: " + deleteId);
                    }
                    break;

                // EXIT
                case 5:
                    running = false;
                    System.out.println("Exiting system. Thank you!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1–5.");
            }
        }

        sc.close();
    }
}
