
package com.mycompany.secb_p1;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();
        sc.nextLine(); // consume newline

        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("How many marks for " + name + "? ");
            int numMarks = sc.nextInt();

            int[] marks = new int[numMarks];
            for (int j = 0; j < numMarks; j++) {
                System.out.print("Enter mark " + (j + 1) + " (out of 100): ");
                marks[j] = sc.nextInt();
            }
            sc.nextLine(); // consume newline

            students[i] = new Student(name, marks);
        }

        // Print student reports
        System.out.println("\n===== STUDENT REPORT =====");
        for (Student s : students) {
            System.out.println(s.generateReport());
        }
        System.out.println("==========================");

        sc.close();
    }
}