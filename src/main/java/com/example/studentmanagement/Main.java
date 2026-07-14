package com.example.studentmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Management System ===");

        while (true) {
            showMenu();
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> addStudent(manager, scanner);
                case "2" -> listStudents(manager);
                case "3" -> updateStudent(manager, scanner);
                case "4" -> removeStudent(manager, scanner);
                case "5" -> searchStudent(manager, scanner);
                case "0" -> {
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Please choose a number from the menu.");
            }

            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add student");
        System.out.println("2. List all students");
        System.out.println("3. Update student");
        System.out.println("4. Remove student");
        System.out.println("5. Search student by ID");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent(StudentManager manager, Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter student age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter student grade: ");
        String grade = scanner.nextLine().trim();

        if (manager.findById(id).isPresent()) {
            System.out.println("A student with that ID already exists.");
            return;
        }

        manager.addStudent(new Student(id, name, age, grade));
        System.out.println("Student added successfully.");
    }

    private static void listStudents(StudentManager manager) {
        System.out.println("\nStudent list:");
        if (manager.getAllStudents().isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        manager.getAllStudents().forEach(System.out::println);
    }

    private static void updateStudent(StudentManager manager, Scanner scanner) {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        if (manager.findById(id).isEmpty()) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter new grade: ");
        String grade = scanner.nextLine().trim();

        manager.updateStudent(id, name, age, grade);
        System.out.println("Student updated successfully.");
    }

    private static void removeStudent(StudentManager manager, Scanner scanner) {
        System.out.print("Enter student ID to remove: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        if (manager.removeById(id)) {
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void searchStudent(StudentManager manager, Scanner scanner) {
        System.out.print("Enter student ID to search: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        manager.findById(id).ifPresentOrElse(
                student -> System.out.println("Found: " + student),
                () -> System.out.println("Student not found.")
        );
    }
}
