package algodat.oop;

public class Student extends Person {
    protected String nim;
    protected String major;

    public static void main(String[] args) {
        Student ario = new Student();
        ario.name = "Ario";

        ario.greet();
    }
}
