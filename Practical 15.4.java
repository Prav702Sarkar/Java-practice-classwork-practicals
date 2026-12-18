// Program 15: WAP to demonstrate Single, Multilevel, and Hierarchical Inheritance.

// d) Create a class Teacher that inherits from Person and displays teacher ID. (Hierarchical Inheritance)

class Teacher extends Person {
    String teacherId;

    void setTeacher(String teacherId) {
        this.teacherId = teacherId;
    }

    void displayTeacher() {
        displayPerson();
        System.out.println("Teacher ID: " + teacherId);
    }
}
