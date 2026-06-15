package keywords;

import org.w3c.dom.ls.LSOutput;

public class Demo {
    String name;
    int age;

Demo(){
    this("Code Crafters" , 9);
    System.out.println("Default constructor called......");
}

    Demo(String n,int a){
        this.name=n;
        this.age=a;
        this.show();
    }
    void show(){

        System.out.println("Name : "+this.name + "Age : "+this.age);
    }

    public static void main(String[] args) {
        Demo d=new Demo("Code Crafters" , 8);


    }
}
