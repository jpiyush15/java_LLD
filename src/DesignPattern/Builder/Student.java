package DesignPattern.Builder;

public class Student {
    private int id;
    private String name;
    private String batchName;
    private int age;
    private int gradYear;

    private Student(StudentBuilder studentBuilder) {
        this.id = studentBuilder.getId();
        if(studentBuilder.getAge()<18){
            throw new IllegalArgumentException("you are too young");
        }
        this.age = studentBuilder.getAge();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBatchName() {
        return batchName;
    }

    public int getAge() {
        return age;
    }

    public int getGradYear() {
        return gradYear;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGradYear(int gradYear) {
        this.gradYear = gradYear;
    }

    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
    }
    public static class StudentBuilder {
        private int id;
        private String name;
        private String batchName;
        private int age;
        private int gradYear;

        public Student build()  {
            return new Student(this);
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getBatchName() {
            return batchName;
        }

        public int getAge() {
            return age;
        }

        public int getGradYear() {
            return gradYear;
        }

        public StudentBuilder setId(int id) {
            this.id = id;
            return this;
        }

        public StudentBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public StudentBuilder setBatchName(String batchName) {
            this.batchName = batchName;
            return this;
        }

        public StudentBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public StudentBuilder setGradYear(int gradYear) {
            this.gradYear = gradYear;
            return this;
        }
    }
}
