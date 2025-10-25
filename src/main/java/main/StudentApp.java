package main;


import dao.StudentDao;
import dao.StudentDaoImpl;
import model.Student;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {


            Scanner sc = new Scanner(System.in);
            StudentDao sm = new StudentDaoImpl();
            while (true) {
                IO.println("===========Student Management System===========");
                IO.println("1. Add Student");
                IO.println("2. Update Student");
                IO.println("3. Delete Student");
                IO.println("4. View Students Id");
                IO.println("5. View All Students");
                IO.println("6. Exit");
                IO.println("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> {
                        IO.println("Enter Id");
                        int id = sc.nextInt();
                        IO.println("Enter Name");
                        String name = sc.next();
                        IO.println("Enter Age");
                        int age = sc.nextInt();
                        IO.println("Enter course");
                        String course = sc.next();
                        boolean added = sm.addStudent(new Student(id, name, age, course));
                        IO.println(added ? "Student added!" : "Failed to add student");
                    }
                    case 2 -> {
                        IO.println("Enter Id");
                        int id = sc.nextInt();
                        IO.println("Enter Name");
                        String name = sc.next();
                        IO.println("Enter Age");
                        int age = sc.nextInt();
                        IO.println("Enter course");
                        String course = sc.next();
                        boolean updated = sm.updateStudent(new Student(id, name, age, course));
                        IO.println((updated) ? "Student updated!" : "Not updated");
                    }
                    case 3 -> {
                        IO.println("Enter Id");
                        int id = sc.nextInt();
                        boolean deleted = sm.deleteStudent(id);
                        IO.println((deleted) ? "Student deleted!" : "Not deleted");

                    }
                    case 4 -> {
                        IO.println("Enter Id");
                        int id = sc.nextInt();
                        IO.println(sm.getStudentById(id));
                    }
                    case 5 -> sm.getAllStudents().forEach(System.out::println);
                    case 6 -> System.exit(0);
                    default -> IO.println("Invalid choice!");
                }
            }
        }


    }




