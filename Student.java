/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.secb_p1;

public class Student extends Person {
    private int[] marks;  // Array of marks

    // Constructor
    public Student(String name, int[] marks) {
        super(name);
        this.marks = marks;
    }

    // Calculate total marks obtained
    public int getTotalMarks() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    // Total possible marks (each mark is out of 100)
    public int getTotalPossible() {
        return marks.length * 100;
    }

    // Calculate average
    public double calculateAverage() {
        return ((double) getTotalMarks() / getTotalPossible()) * 100;
    }

    // Generate report
    public String generateReport() {
        return "Student: " + getName() +
               " | Marks Obtained: " + getTotalMarks() +
               " | Total Marks: " + getTotalPossible() +
               " | Average: " + String.format("%.2f", calculateAverage()) + "%";
    }
}