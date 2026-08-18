import java.util.Scanner;

public class studentgrade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     STUDENT GRADE MANAGEMENT");
        System.out.println("=================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Number of Subjects: ");
        int n = sc.nextInt();

        String[] subjects = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = 0;
        int lowest = 100;

        // Taking subject names and marks
        for (int i = 0; i < n; i++) {

            sc.nextLine();

            System.out.print("\nEnter Subject " + (i + 1) + " Name: ");
            subjects[i] = sc.nextLine();

            // Marks validation
            while (true) {
                System.out.print("Enter Marks (0-100): ");
                marks[i] = sc.nextInt();

                if (marks[i] >= 0 && marks[i] <= 100) {
                    break;
                }

                System.out.println("Invalid marks! Please enter between 0 and 100.");
            }

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        // Calculations
        double average = (double) total / n;
        double percentage = average;

        // Grade
        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else if (percentage >= 40) {
            grade = "E";
        } else {
            grade = "F";
        }

        // Pass / Fail
        boolean pass = true;

        for (int mark : marks) {
            if (mark < 40) {
                pass = false;
                break;
            }
        }

        // Display Result
        System.out.println("\n\n=================================");
        System.out.println("          STUDENT RESULT");
        System.out.println("=================================");

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNo);

        System.out.println("---------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.println(subjects[i] + " : " + marks[i]);
        }

        System.out.println("---------------------------------");

        System.out.println("Total Marks  : " + total + "/" + (n * 100));
        System.out.printf("Average      : %.2f%n", average);
        System.out.printf("Percentage   : %.2f%%%n", percentage);
        System.out.println("Highest Mark : " + highest);
        System.out.println("Lowest Mark  : " + lowest);
        System.out.println("Grade        : " + grade);

        if (pass) {
            System.out.println("Result       : PASS");
        } else {
            System.out.println("Result       : FAIL");
        }

        System.out.println("=================================");

        sc.close();
    }
}