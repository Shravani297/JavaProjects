package abstraction;

abstract class ShoppingApp{
    abstract void Checkstock(int quantity);
    abstract void Processespayment();
    abstract void Updatesinventory(int quantity);
    abstract void Generatesinvoice();

}
public class OnlineShoppingApp extends ShoppingApp{
    private int stock = 10;
    public void buyNow(int quantity){
        Checkstock(quantity);

        if(quantity <= stock){
            Processespayment();
            Updatesinventory(quantity);
            Generatesinvoice();
        }
        else
        {
            System.out.println("Insufficient stock");
        }
    }

    @Override
    void Checkstock(int quantity) {
        System.out.println("Checking Stock:"+stock);
    }

    @Override
    void Processespayment() {
        System.out.println("Payment Processed");
    }

    @Override
    void Updatesinventory(int quantity) {
        stock= stock-quantity;
        System.out.println("Remaining Stocks:"+stock);
    }

    @Override
    void Generatesinvoice() {

        System.out.println("Invoice Generated");
    }

    public static void main(String[] args) {
        OnlineShoppingApp app=new OnlineShoppingApp();
        app.buyNow(7);
    }
}

