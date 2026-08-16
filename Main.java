import java.sql.DriverManager;
import java.util.Scanner;

import Controller.StudentController;
import Services.StudentService;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentController studentController = new StudentController(new StudentService());
        int choice;
        while (true) {
            System.out.println("Choice:\n\n1--Add \n2--Delete\n3--Update\n4-All Data\n5--exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();
            if(choice == 5){
                break;
            }
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Enter Student ID: ");
                    int Student_id = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    System.out.println("Enter Student Name: ");
                    String Name = scanner.nextLine();
                    System.out.println("Enter Student Course: ");
                    String Course = scanner.nextLine();
                    boolean isSaved = studentController.saveStudentController(Student_id, Name, Course);
                    if (isSaved) {
                        System.out.println("Student data saved successfully.");
                    } else {
                        System.out.println("Failed to save student data.");
                    }
                   // studentController.saveStudentController(Student_id, Name, Course);
                    break;
                case 2:
                    System.out.println("Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    studentController.deleteStudentController(deleteId);
                    break;
                case 3:
                    System.out.println("Enter Student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    System.out.println("Enter  Student Name: ");
                    String newName = scanner.nextLine();
                    System.out.println("Enter  Student Course: ");
                    String newCourse = scanner.nextLine();
                    studentController.updateStudentController(updateId, newName, newCourse);
                    break;
                case 4:
                    System.out.println("All Studetnts \n\n");
                    studentController.getAllStudentsController();
                    break;
              
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        
        }
        scanner.close();
    }
}
