package polymorphism;

public class Circle {

    int cal(int r ){
        return 2*r;
    }
    double cal(double r ){
        return 3.14*r*r;
    }

    public static void main(String[] args) {
        Circle c=new Circle();
        System.out.println("Diameter of circle  "+c.cal(5));
        System.out.println("Area of Circle"+c.cal(5));


    }
}
