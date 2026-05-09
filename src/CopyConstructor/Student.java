package CopyConstructor;

public class Student {
    private int id;
    private String name;
    private int age;
    private double psp;
    private double attendance;

    // this is like injection the object same like of spring ioc
    private Batch batch;
    private Exam  enrollmentExam;
    public  Student(int id, String name, int age, Exam exam){
        this.id = id;
        this.name = name;
        this.age = age;
        psp = 100.0;
        attendance = 100.0;
        enrollmentExam = exam;
    }
    public Student(Student other){
        this.id = other.id;
        this.name =other.name;
        this.age = other.age;
        this.psp = other.psp;
        this.attendance = other.attendance;
        this.batch = other.batch;
        this.enrollmentExam = new Exam(other.enrollmentExam);
    }
    public int getId() {
        return id;
    }

    public void setBatch(Batch batch) {
        this.batch = batch;
    }

    public Exam getEnrollmentExam() {
        return enrollmentExam;
    }

    public void setEnrollmentExam(Exam enrollmentExam) {
        this.enrollmentExam = enrollmentExam;
    }
}
