package week4.java;

import java.sql.SQLOutput;

class professor{
    private int id;
    private String name;

//    public professor(int id, String name) {
//        this.id = id;
//        this.name = name;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class EncapsulationExample {
    public static void main(String[] args) {
        professor obj = new professor();
        obj.setId(1);
       obj.setName("mahesh");
        System.out.println(obj.getId());
        System.out.println(obj.getName());
    }
}
