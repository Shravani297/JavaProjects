package abstraction;

abstract class ATM{
    abstract void withdraw(double out);
    abstract void Checkbalance();
}
public class BankATM extends ATM  {
    void withdraw(double out)
{
    if(out<=bal)
    {
        bal-=out;
        System.out.println("Withdraw :"+out);
    }
    else
    {
        System.out.println("Insufficient Balance");
    }

}

    private double bal=10000;

    @Override
    void Checkbalance() {

        System.out.println("Remaining Balance :"+bal);
    }

    public static void main(String[] args) {
        BankATM b = new BankATM();
        b.withdraw( 5000);
        b.Checkbalance();


    }


}
