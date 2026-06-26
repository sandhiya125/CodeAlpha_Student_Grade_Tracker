import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>();
        
        System.out.println("=== Student Grade Tracker ===");
        System.out.println("Enter student grades. Type -1 to finish entering.");
        
        // Loop to take inputs until user enters -1
        while (true) {
            System.out.print("Enter grade: ");
            if (scanner.hasNextDouble()) {
                double grade = scanner.nextDouble();
                
                // Exit condition
                if (grade == -1) {
                    break;
                }
                
                // Validation for valid marks (0 to 100)
                if (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade! Please enter a value between 0 and 100.");
                } else {
                    grades.add(grade);
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
        
        // Check if any grades were entered
        if (grades.isEmpty()) {
            System.out.println("\nNo grades were entered. Exiting program.");
        } else {
            // Calculations
            double total = 0;
            double highest = grades.get(0);
            double lowest = grades.get(0);
            
            for (double grade : grades) {
                total += grade;
                if (grade > highest) {
                    highest = grade;
                }
                if (grade < lowest) {
                    lowest = grade;
                }
            }
            
            double average = total / grades.size();
            
            // Display Results
            System.out.println("\n====== Summary Report ======");
            System.out.println("Total Students Entered: " + grades.size());
            System.out.printf("Average Grade: %.2f\n", average);
            System.out.println("Highest Grade: " + highest);
            System.out.println("Lowest Grade: " + lowest);
            System.out.println("============================");
        }
        
        scanner.close();
    }
}
