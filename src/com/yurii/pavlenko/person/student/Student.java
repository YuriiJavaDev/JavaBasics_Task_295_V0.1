package com.yurii.pavlenko.person.student;

import com.yurii.pavlenko.person.Person;

/**
 * Specialized class representing a student, extending the Person base.
 */
public class Student extends Person {

    /**
     * Constructs a Student by first ensuring the Person base is initialized.
     * @param studentName the name of the student
     * @param studentGrade the current class/course number
     */
    public Student(String studentName, int studentGrade) {
        // Essential: must call the parent constructor first
        super(studentName);

        // Specific student-level initialization
        System.out.println("Student created: " + studentName + ", class: " + studentGrade);
    }
}