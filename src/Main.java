import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_NAME = "students.txt";
    private static List<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadStudents();

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Student Management Menu ---");
            System.out.println("1. Display all students");
            System.out.println("2. Display statistics");
            System.out.println("3. Display passed/failed students");
            System.out.println("4. Add new student");
            System.out.println("5. Update student score");
            System.out.println("6. Save and Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    displayAllStudents();
                    break;
                case "2":
                    displayStatistics();
                    break;
                case "3":
                    displayPassedFailed();
                    break;
                case "4":
                    addStudentInteractive();
                    break;
                case "5":
                    updateStudentInteractive();
                    break;
                case "6":
                    saveStudents();
                    exit = true;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Load students from file
    public static void loadStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            students.clear();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 4) continue;
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                int age = Integer.parseInt(parts[2].trim());
                int score = Integer.parseInt(parts[3].trim());
                students.add(new Student(id, name, age, score));
            }
            System.out.println("Loaded " + students.size() + " students from the file.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found! A new file will be created on save.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }

    // Display all students
    public static void displayAllStudents() {
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Display average, top, lowest
    public static void displayStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int sum = 0;
        Student top = students.get(0);
        Student low = students.get(0);

        for (Student s : students) {
            sum += s.getScore();
            if (s.getScore() > top.getScore()) top = s;
            if (s.getScore() < low.getScore()) low = s;
        }

        double average = (double) sum / students.size();
        System.out.printf("Average score: %.2f%n", average);
        System.out.println("Top student: " + top.getName() + " (" + top.getScore() + ")");
        System.out.println("Lowest student: " + low.getName() + " (" + low.getScore() + ")");
    }

    // Display passed and failed
    public static void displayPassedFailed() {
        System.out.println("\nStudents who passed (score >= 60):");
        boolean anyPassed = false;
        for (Student s : students) {
            if (s.getScore() >= 60) {
                System.out.println(s);
                anyPassed = true;
            }
        }
        if (!anyPassed) System.out.println("None");

        System.out.println("\nStudents who failed (score < 60):");
        boolean anyFailed = false;
        for (Student s : students) {
            if (s.getScore() < 60) {
                System.out.println(s);
                anyFailed = true;
            }
        }
        if (!anyFailed) System.out.println("None");
    }

    // Add new student (interactive)
    public static void addStudentInteractive() {
        try {
            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter age: ");
            int age = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter score: ");
            int score = Integer.parseInt(scanner.nextLine());
            students.add(new Student(id, name, age, score));
            System.out.println("Student added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Student not added.");
        }
    }

    // Update student score (interactive)
    public static void updateStudentInteractive() {
        try {
            System.out.print("Enter student ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            for (Student s : students) {
                if (s.getStudentId() == id) {
                    System.out.print("Enter new score: ");
                    int score = Integer.parseInt(scanner.nextLine());
                    s.setScore(score);
                    System.out.println("Score updated for " + s.getName());
                    return;
                }
            }
            System.out.println("Student not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    // Save students to file
    public static void saveStudents() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.getStudentId() + "," + s.getName() + "," + s.getAge() + "," + s.getScore());
                bw.newLine();
            }
            System.out.println("Data saved successfully to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
