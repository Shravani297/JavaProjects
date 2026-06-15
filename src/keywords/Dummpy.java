package keywords;

class Parent{
    int a=10;
    Parent(int number){
        System.out.println("Parent class constructor called...."+number);
    }
    int calculateSquare(int number){
        return number*number;
    }
}

public class Dummpy extends Parent{
    int number;
    Dummpy(int n){
        //Parent class constructor is called using super keyword
        super(n);
        //Parent class method is called using keyword
        System.out.println("Parent class Method called:"+super.calculateSquare(n));

        this.number = n;
        System.out.println("this is cuuurent class variable :"+this.number);
        System.out.println("this is Parent class variable :"+super.a);
    }

    public static void main(String[] args) {
        Dummpy dummpy=new Dummpy(20);
    }
}
