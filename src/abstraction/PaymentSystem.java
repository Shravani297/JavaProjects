package abstraction;

interface Payment{
    void pay();

}
class CreditCard implements Payment{

    @Override
    public void pay() {
        System.out.println("Payment is done by CreditCard ");
    }
}
class UPI implements Payment{

    @Override
    public void pay() {
        System.out.println("Payment is done by UPI mode");
    }
}
class DebitCard implements Payment{

    @Override
    public void pay() {
        System.out.println("Payment is done by DebitCard");
    }
}
public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 =new CreditCard();
        p1.pay();
        Payment p2 =new UPI();
        p2.pay();
        Payment p3 =new DebitCard();
        p3.pay();
    }



}

