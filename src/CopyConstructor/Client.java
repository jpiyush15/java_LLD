package CopyConstructor;

public class Client {
    public static void main(String[] args) {
        Exam exam = new Exam( 1, "Pre-joining", 85);
        Student student = new Student(46, "Piyush", 23,exam);
        Batch batch = new Batch(1,"AcademyLLD","Intermediate");
        student.setBatch(batch);
        Student student1 = new Student(student);
        System.out.println("");

    }
}
