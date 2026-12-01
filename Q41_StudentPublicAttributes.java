class Student41 {
    public String name;
    public int age;
}

public class Q41_StudentPublicAttributes {
    public static void main(String[] args) {
        Student41 student = new Student41();
        student.name = "Ali";
        student.age = 20;

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}
