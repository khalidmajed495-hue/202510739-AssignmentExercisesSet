class Student47 {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be below 0.");
        }
    }
}

public class Q47_StudentPrivateAttributes {
    public static void main(String[] args) {
        Student47 student = new Student47();
        student.setName("Ali");
        student.setAge(20);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());

        student.setAge(-3);
    }
}
