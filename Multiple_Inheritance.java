// Program 16: Create two interfaces, Student and Sports, and implement both in a class College to
// demonstrate multiple inheritance in Java.

interface Student {
    void study();
}

interface Sports {
    void play();
}

class College implements Student, Sports {

    public void study() {
        System.out.println("Student is studying.");
    }

    public void play() {
        System.out.println("Student is playing sports.");
    }
}

public class Multiple_Inheritance {
    public static void main(String[] args) {
        College c = new College();
        c.study();
        c.play();
    }
}
