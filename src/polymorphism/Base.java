package polymorphism;

class BaseParent{
    void show(){
        System.out.println("Base Parent class method called...");
    }
}
public class Base extends BaseParent {
     void show(){
        System.out.println("Base class method called");
    }

    public static void main(String[] args) {

        BaseParent parent = new BaseParent();
        parent.show();
        parent = new Base();
        parent.show();
    }
}
