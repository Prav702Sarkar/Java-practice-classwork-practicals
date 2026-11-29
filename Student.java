// Program 15: WAP to demonstrate Single, Multilevel, and Hierarchical Inheritance.

// b) Create a class Student that inherits from Person and displays the roll number. (Single Inheritance)

class Student extends Person {
    int rollNumber;

    void setStudent(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll Number: " + rollNumber);
    }
}
