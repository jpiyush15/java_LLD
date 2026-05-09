package DesignPattern.Builder;

public class Client2 {
    public static void main(String[] args) {
        Student student =
                Student
                        .getBuilder()
                        .setId(1)
                        .setAge(5)
                        .setBatchName("Academy")
                        .build();


    }
}
