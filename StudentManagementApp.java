package studentmanagementapp;

import DataAccessObject.StudentDAO;
import entity.Student;
import java.util.Scanner;

/**
 * Main class for testing Student management operations
 * @author Sovon Roy
 */
public class StudentManagementApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op = 0;
        
        // Initialize database first
        StudentDAO.initializeDatabase();
        
        while(true) {
            System.out.println("\n=========================================");
            System.out.println("   📚 STUDENT MANAGEMENT SYSTEM");
            System.out.println("=========================================");
            System.out.println("1. Display all Students");
            System.out.println("2. Insert Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("=========================================");
            System.out.print("Enter your choice: ");
            
            op = sc.nextInt();
            sc.nextLine(); // consume newline
            
            switch(op) {
                case 1:
                    // Display all Students
                    displayAllStudents(sc);
                    break;
                    
                case 2:
                    // Insert Student
                    insertStudent(sc);
                    break;
                    
                case 3:
                    // Update Student
                    updateStudent(sc);
                    break;
                    
                case 4:
                    // Delete Student
                    deleteStudent(sc);
                    break;
                    
                case 5:
                    // Exit
                    System.out.println("\n🎉 Thank you for using Student Management System!");
                    System.out.println("👋 Goodbye!");
                    sc.close();
                    return;
                    
                default:
                    System.out.println("❌ Invalid choice! Please enter 1-5.");
            }
        }
    }
    
    // Method to display all students
    private static void displayAllStudents(Scanner sc) {
        System.out.println("\n📋 Displaying all students...");
        StudentDAO.displayStudent();
        
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }
    
    // Method to insert new student
    private static void insertStudent(Scanner sc) {
        System.out.println("\n➕ Insert New Student");
        System.out.println("-------------------");
        
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        
        System.out.print("Enter City: ");
        String city = sc.nextLine();
        
        Student student = new Student(name, phone, city);
        boolean isInserted = StudentDAO.insertStudentToDB(student);
        
        if (isInserted) {
            System.out.println("✅ Student added successfully!");
        } else {
            System.out.println("❌ Failed to add student!");
        }
        
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }
    
    // Method to update student
    private static void updateStudent(Scanner sc) {
        System.out.println("\n✏️  Update Student");
        System.out.println("----------------");
        
        // First show all students
        StudentDAO.displayStudent();
        
        System.out.print("\nEnter Student ID to update: ");
        int sid = sc.nextInt();
        sc.nextLine(); // consume newline
        
        // Check if student exists
        Student existingStudent = StudentDAO.getStudentById(sid);
        if (existingStudent == null) {
            System.out.println("❌ Student with ID " + sid + " not found!");
            System.out.print("\nPress Enter to continue...");
            sc.nextLine();
            return;
        }
        
        System.out.println("\nWhat do you want to update?");
        System.out.println("1. Name");
        System.out.println("2. Phone Number");
        System.out.println("3. City");
        System.out.print("Enter your choice (1-3): ");
        
        int option = sc.nextInt();
        sc.nextLine(); // consume newline
        
        String newValue = "";
        switch(option) {
            case 1:
                System.out.print("Enter new Name: ");
                newValue = sc.nextLine();
                break;
            case 2:
                System.out.print("Enter new Phone Number: ");
                newValue = sc.nextLine();
                break;
            case 3:
                System.out.print("Enter new City: ");
                newValue = sc.nextLine();
                break;
            default:
                System.out.println("❌ Invalid option!");
                System.out.print("\nPress Enter to continue...");
                sc.nextLine();
                return;
        }
        
        boolean isUpdated = StudentDAO.updateStudent(sid, option, newValue);
        if (isUpdated) {
            System.out.println("✅ Student updated successfully!");
        }
        
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }
    
    // Method to delete student
    private static void deleteStudent(Scanner sc) {
        System.out.println("\n🗑️  Delete Student");
        System.out.println("----------------");
        
        // First show all students
        StudentDAO.displayStudent();
        
        System.out.print("\nEnter Student ID to delete: ");
        int sid = sc.nextInt();
        sc.nextLine(); // consume newline
        
        // Confirm deletion
        System.out.print("Are you sure you want to delete student ID " + sid + "? (y/n): ");
        String confirm = sc.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            boolean isDeleted = StudentDAO.deleteStudent(sid);
            if (isDeleted) {
                System.out.println("✅ Student deleted successfully!");
            } else {
                System.out.println("❌ Failed to delete student!");
            }
        } else {
            System.out.println("❌ Deletion cancelled.");
        }
        
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }
}