package Inhertiance;

public class Client {
    public static void main(String[] args) {
        D d = new D();
        User user = new User(1,"random");
        Student student = new Student();
        student.login();
        student.setId(1);
        student.setName("Piyush");
        student.login();
        Instructor intructor = new Instructor();
        intructor.login();
        intructor.setId(3);
        intructor.setName("Mohit");
        intructor.login();
        System.out.println();

    }
}
