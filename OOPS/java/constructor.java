package OOPS.java;

class teacher{
    String name;
    String dept;
    int age;

    teacher(String name,String dept,int age){
        this.name=name;
        this.dept=dept;
        this.age=age;
    }
}

public class constructor {
    public static void main(String[] args) {
        teacher t1=new teacher("saad","maths",21);

    }

}
