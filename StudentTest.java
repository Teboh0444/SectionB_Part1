/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.secb_p1;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


import static org.junit.Assert.*;
import org.junit.Test;

public class StudentTest {

    @Test
    public void testTotalMarks() {
        int[] marks = {80, 90, 85};
        Student student = new Student("Alice", marks);
        assertEquals(255, student.getTotalMarks());
    }

    @Test
    public void testTotalPossible() {
        int[] marks = {80, 90, 85};
        Student student = new Student("Alice", marks);
        assertEquals(300, student.getTotalPossible()); // 3 marks × 100 each
    }

    @Test
    public void testAverage() {
        int[] marks = {80, 90, 85};
        Student student = new Student("Alice", marks);
        assertEquals(85.0, student.calculateAverage(), 0.01);
    }

    @Test
    public void testReport() {
        int[] marks = {80, 90, 85};
        Student student = new Student("Alice", marks);
        String expectedReport = "Student: Alice | Marks Obtained: 255 | Total Marks: 300 | Average: 85.00%";
        assertEquals(expectedReport, student.generateReport());
    }
}