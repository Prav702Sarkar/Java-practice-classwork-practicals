// Program 15: WAP to demonstrate Single, Multilevel, and Hierarchical Inheritance.

// a) Create a class Person with a method to display name and age.

class Person {
    String name;
    int age;

    void setPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
