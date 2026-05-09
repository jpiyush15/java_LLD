package Inhertiance;

public class User {
    private int id;
    private String name;
    public User(){
        System.out.println("user() constructor is called");
        this.id = 1;
        this.name = "New User";
    }
    public User(int id, String name){
        this.id = id;
        this.name = name;
    }
    public void login(){
        System.out.println("User : " + name + " is logged successfully");
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
