package abstraction;
interface Circle{
    void  area(double radius);
}
interface Triangle{
    void area(double radius,double height);
}
public class Shape implements Circle,Triangle {


    @Override
    public void area(double radius) {
        

    }

    @Override
    public void area(double radius, double height) {

    }
}
