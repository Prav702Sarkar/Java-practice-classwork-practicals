// Program 15: WAP to demonstrate Single, Multilevel, and Hierarchical Inheritance.

// e) Create objects of Student, Result, and Teacher and call their respective methods.

public class InheritanceDemo {
    public static void main(String[] args) {
        // Single Inheritance: Student -> Person
        Student student = new Student();
        student.setPerson("Alice", 20);
        student.setStudent(101);
        System.out.println("=== Student (Single Inheritance) ===");
        student.displayStudent();

        System.out.println();

        // Multilevel Inheritance: Result -> Student -> Person
        Result result = new Result();
        result.setPerson("Bob", 21);
        result.setStudent(102);
        result.setResult(85.5);
        System.out.println("=== Result (Multilevel Inheritance) ===");
        result.displayResult();

        System.out.println();

        // Hierarchical Inheritance: Teacher -> Person
        Teacher teacher = new Teacher();
        teacher.setPerson("Mr. Smith", 40);
        teacher.setTeacher("T001");
        System.out.println("=== Teacher (Hierarchical Inheritance) ===");
        teacher.displayTeacher();
    }
}
