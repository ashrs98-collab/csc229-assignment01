package org.example;
public class Course {
    private int id;  // Data fields
    private String name;
    private  String code;

    public  Course(){ // default
        this.id=0;
        this.name ="";
        this.code ="";
    }
    public Course(int id, String name, String code){ // Over load
        this.id= id;
        this.name = name;
        this.code = code;
    }

    public int getId(){  // Getter
        return id;
    }
    public String getName(){
        return name;
    }
    public String getCode(){
        return code;
    }

    public void setCode(String code) { // Setter
        this.code = code;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}

