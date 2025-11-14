package app;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "students.dat";
    private List<Student> students;
    private Scanner scanner;

    public Main() {
        scanner = new Scanner(System.in);
        students = loadFromFile();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> saveToFileAndExit();
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll No");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Save & Exit");
    }

    private void addStudent() {
        int roll = readInt("Enter roll number: ");
        if (findByRoll(roll).isPresent()) {
            System.out.println("A student with this roll number already exists.");
            return;
        }
        String name = readNonEmptyString("Enter name: ");
        String dept = readNonEmptyString("Enter department: ");
        double gpa = readDoubleInRange("Enter GPA (0.0 - 10.0): ", 0.0, 10.0);

        Student s = new Student(roll, name, dept, gpa);
        students.add(s);
        System.out.println("Student added successfully.");
    }

    private void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        students.forEach(s -> System.out.println(s.toString()));
    }

    private void searchStudent() {
        int roll = readInt("Enter roll number to search: ");
        Optional<Student> opt = findByRoll(roll);
        if (opt.isPresent()) {
            System.out.println("Student found:");
            System.out.println(opt.get());
        } else {
            System.out.println("Student not found.");
        }
    }

    private void updateStudent() {
        int roll = readInt("Enter roll number to update: ");
        Optional<Student> opt = findByRoll(roll);
        if (opt.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student s = opt.get();
        System.out.println("Current record: " + s);

        String name = readNonEmptyString("Enter new name (or press Enter to keep current): ", true);
        if (!name.isEmpty()) s.setName(name);

        String dept = readNonEmptyString("Enter new department (or press Enter to keep current): ", true);
        if (!dept.isEmpty()) s.setDepartment(dept);

        String gpaInput = readString("Enter new GPA (or press Enter to keep current): ");
        if (!gpaInput.isBlank()) {
            try {
                double gpa = Double.parseDouble(gpaInput);
                if (gpa >= 0.0 && gpa <= 10.0) s.setGpa(gpa);
                else System.out.println("Invalid GPA; keeping existing value.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number; keeping existing GPA.");
            }
        }
        System.out.println("Student updated.");
    }

    private void deleteStudent() {
        int roll = readInt("Enter roll number to delete: ");
        Optional<Student> opt = findByRoll(roll);
        if (opt.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(opt.get());
        System.out.println("Student deleted.");
    }

    private void saveToFileAndExit() {
        saveToFile();
        System.out.println("Data saved. Exiting...");
        System.exit(0);
    }

    private Optional<Student> findByRoll(int roll) {
        return students.stream().filter(s -> s.getRollNo() == roll).findFirst();
    }

    @SuppressWarnings("unchecked")
    private List<Student> loadFromFile() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = ois.readObject();
            return (List<Student>) obj;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load data, starting with empty list.");
            return new ArrayList<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // --- Input helpers ---
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private double readDoubleInRange(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double v = Double.parseDouble(line);
                if (v < min || v > max) {
                    System.out.println("Value must be between " + min + " and " + max);
                } else return v;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        return readNonEmptyString(prompt, false);
    }

    private String readNonEmptyString(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine();
            if (allowEmpty) return s.trim();
            if (!s.trim().isEmpty()) return s.trim();
            System.out.println("Input cannot be empty.");
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
