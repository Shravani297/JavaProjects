package abstraction;
interface Demo{
    void show();
}
public  class A implements Demo {
    @Override
    public void show() {
        System.out.println("Interface is here....");
    }


    public static void main(String[] args) {
        A a = new A();
        a.show();
    }
}