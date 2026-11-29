// Program 15: WAP to demonstrate Single, Multilevel, and Hierarchical Inheritance.

// c) Create a class Result that inherits from Student and displays marks. (Multilevel Inheritance)

class Result extends Student {
    double marks;

    void setResult(double marks) {
        this.marks = marks;
    }

    void displayResult() {
        displayStudent();
        System.out.println("Marks: " + marks);
    }
}
