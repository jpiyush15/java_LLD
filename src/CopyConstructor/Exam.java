package CopyConstructor;

public class Exam {
    private int id;
    private String name;
    private int score;
    public Exam(int id, String name, int score){
        this.id=id;
        this.name=name;
        this.score=score;
    }
    public Exam(Exam other){
        this.id = other.id;
        this.name = other.name;
        this.score = other.score;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getScore() {
        return score;
    }
}
