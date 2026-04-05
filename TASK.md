### You're developing a registration system for a university. Everyone who logs into the system is first and foremost a person, and then potentially a student.

#### - Start by creating a Person class. Implement the Person(String humanName) constructor in it. When a Person object is created, it displays "Created person: " and the passed humanName.

#### - Now create a Student class that inherits from Person. A student, in addition to a name, also has a course number (class). Implement the Student(String studentName, int studentGrade) constructor in the Student class. This constructor should first call the parent Person class constructor using super(studentName) to initialize the "person" portion of the object. Then, on a new line, the Student constructor should display "Created student: <student name>, class: <class number>".

#### - In your main method, create a Student object, for example, named "Anna" and class 3. The registration system should print two lines in sequence: first about the person creation, and then about the student registration.

**Expected output:**

```
Person created: Anna
Student created: Anna, class: 3
```

```java
public class Solution {
    public static void main(String[] args) {
        // Create a student: upon creation, the Person constructor will be called first, then the Student constructor
        Student anna = new Student("Anna", 3);
    }
}
```
