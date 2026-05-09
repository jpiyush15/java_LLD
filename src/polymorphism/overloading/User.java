package polymorphism.overloading;

public class User {
    private int id;
    private String name;
    // these are the examples of function overloading which is also know as compile time polymorphism
    public User(){
        id =1;
        name = "Piyush";
    }
    public void User(int id){
        this.id =id;
        name  = "Piyush 1";
    }
    public void User(String name){
        id = 1;
        this.name = name;
    }
    public void User(int id, String name){
        this.id = id;
        this.name = name;
    }
    public User(User other){
        this.id = other.id;
        this.name = other.name;
    }
}
