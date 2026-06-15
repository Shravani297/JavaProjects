package inheritance;

class Parent{
    public int add(int a,int b){
        return a+b;

    }
}
public class Child extends Parent {
    public static void main(String[] args) {
        Child ch = new Child();
        System.out.println(ch.add(2,5));

    }
}

