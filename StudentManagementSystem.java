import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class StudentManagementSystem {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        loadDataFromFile(students);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Update Student Name"); // Naya Feature
            System.out.println("6. Exit & Save Data");    // Naya Feature
            System.out.print("Enter Choice: ");

            int choice;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("Invalid Input! Please enter a number.");
                sc.nextLine(); 
                continue;
            }
// User ke choice ke hisaab se operations perform karenge
            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id;
                    if (sc.hasNextInt()) {
                        id = sc.nextInt();
                        sc.nextLine(); 
                    } else {
                        System.out.println("Invalid ID! ID must be an integer.");
                        sc.nextLine();
                        break;
                    }

                    boolean exists = false;
                    for (Student s : students) {
                        if (s.id == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Error: Student with ID " + id + " already exists!");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();
                        students.add(new Student(id, name));
                        System.out.println("Student Added Successfully!");
                    }
                    break;
                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        System.out.println("\n--- Student Records ---");
                        for (Student s : students) {
                            System.out.println("ID: " + s.id + ", Name: " + s.name);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            System.out.println("Student Found -> ID: " + s.id + ", Name: " + s.name);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    boolean removed = students.removeIf(s -> s.id == deleteId);

                    if (removed) {
                        System.out.println("Student Record Deleted Successfully!");
                    } else {
                        System.out.println("Student with ID " + deleteId + " not found.");
                    }
                    break;

                case 5:
                    // ===== 1. UPDATE FEATURE =====
                    System.out.print("Enter ID to Update Name: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean updated = false;

                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter New Name for ID " + updateId + ": ");
                            String newName = sc.nextLine();
                            s.name = newName; // Name update ho gaya
                            System.out.println("Name Updated Successfully!");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Student with ID " + updateId + " not found.");
                    }
                    break;

                case 6:
                    // ===== 0. FILE HANDLING (SAVE DATA) =====
                    saveDataToFile(students);
                    System.out.println("Data Saved Successfully. Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Please choose between 1 to 6.");
            }
        }
    }

    // File me data save karne ka function
    private static void saveDataToFile(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                // ID aur Name ko comma (,) se separate karke file me save karenge
                writer.write(s.id + "," + s.name);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file: " + e.getMessage());
        }
    }

    // File se data read karke ArrayList me dalne ka function
    private static void loadDataFromFile(ArrayList<Student> students) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // Agar file pehle se nahi bani, toh kuch mat karo
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // Comma se ID aur Name alag karo
                if (parts.length == 2) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    students.add(new Student(id, name));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data from file: " + e.getMessage());
        }
    }
}