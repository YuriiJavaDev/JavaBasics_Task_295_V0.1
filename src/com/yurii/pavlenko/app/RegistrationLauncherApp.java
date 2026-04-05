package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.Student;

/**
 * Entry point for the University registration simulation.
 */
public class RegistrationLauncherApp {

    public static void main(String[] args) {
        // Instantiating the Student triggers the hierarchical constructor chain
        new Student("Anna", 3);
    }
}