package inheritance;

class SuperParent{
    void show(){
        System.out.println("Super Parent");
    }
}

class Parent1 extends SuperParent{
    void demo(){
        System.out.println("Parent");
    }

}
public class Main extends Parent1{
    public static void main(String[] args) {
        Main main = new Main();
        main.show();
        main.demo();
    }
}
