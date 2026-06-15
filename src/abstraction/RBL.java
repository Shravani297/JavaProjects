package abstraction;

 abstract class Bank{
     int bal=10000;
     void withdraw(){
         System.out.println("Balance :"+bal);

     }
 }
public class RBL extends Bank {
    public static void main(String[] args) {
        RBL r =new RBL();
        r.withdraw();
    }
}
