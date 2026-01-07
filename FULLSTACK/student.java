import java.util.Scanner;

class Student {

    String name;
    int rollNumber;
    int marks;

    void setDetails(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void displayDetails() {
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + rollNumber);
        System.out.println("Marks      : " + marks);
        System.out.println("Status     : " + (isPassed() ? "Passed" : "Failed"));
        System.out.println("-------------------------");
    }

    boolean isPassed() {
        return marks >= 40;
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            students[i] = new Student();

            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Name: ");
            sc.nextLine(); 
            String name = sc.nextLine();

            System.out.print("Roll Number: ");
            int rollNumber = sc.nextInt();

            System.out.print("Marks: ");
            int marks = sc.nextInt();

            students[i].setDetails(name, rollNumber, marks);
        }

        System.out.println("\n===== Student Details =====\n");

        for (Student s : students) {
            s.displayDetails();
        }
    }
}