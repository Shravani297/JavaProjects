package polymorphism;

public class Demo {
    int cal(int a, int b){
        return a+b;
    }
    int cal(int a , int b, int c) {
        return a+b+c;
    }
    float cal (float a , float b){
        return a+b;
    }

    public static void main(String[] args) {

        Demo demo = new Demo();
        System.out.println("Addition of 2 "+demo.cal(10,20));
        System.out.println("Addition of 3 "+demo.cal(10,20,30));
        System.out.println("Addition of 2 "+demo.cal(10,20));



    }




}
