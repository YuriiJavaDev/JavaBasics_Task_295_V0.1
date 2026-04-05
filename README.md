# University System: Hierarchical Registration (JavaBasics_Task_295_V0.1)

## 📖 Description
In enterprise identity management systems, objects are often defined by their roles. This project demonstrates **Constructor Chaining** within a University Registration context. When a `Student` is registered, the system must first initialize them as a `Person`. By explicitly calling `super(studentName)`, we ensure that the base attributes are set before adding student-specific data like the course number (class). This ensures that the object is fully formed according to its inheritance contract.

## 📋 Requirements Compliance
- **Constructor Chaining**: Used `super()` as the mandatory first statement in the subclass constructor.
- **Ordered Execution**: Validated that the `Person` initialization logic completes before the `Student` logic begins.
- **State Extension**: Successfully added and displayed the `studentGrade` property alongside inherited data.
- **Clean Architecture**: Followed a professional package structure to separate domain models from the main application.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Constructor Overloading, 'super' keyword)

## 🏗️ Implementation Details
- **Person**: The foundational class requiring a name for every human in the system.
- **Student**: The specialized class representing an enrolled student.
- **RegistrationLauncherApp**: The bootstrap class that initiates the registration process.

## 📋 Expected result
```text
Person created: Anna
Student created: Anna, class: 3
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_295/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── RegistrationLauncherApp.java
    │                 └── person/
    │                     ├── student/
    │                     │   └── Student.java
    │                     └── Person.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.Student;

public class RegistrationLauncherApp {

    public static void main(String[] args) {

        new Student("Anna", 3);
    }
}
```
```java
package com.yurii.pavlenko.person;

public class Person {

    public Person(String humanName) {
        System.out.println("Person created: " + humanName);
    }
}
```
```java
package com.yurii.pavlenko.person.student;

import com.yurii.pavlenko.person.Person;

public class Student extends Person {

    public Student(String studentName, int studentGrade) {

        super(studentName);

        System.out.println("Student created: " + studentName + ", class: " + studentGrade);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
