package abstraction;

abstract class Bank1{
    void show(){
        System.out.println("Abstract Data");
    }

}

public class SBI extends Bank1 {
    void show()
    {
        System.out.println("Data Display");
    }

    public static void main(String[] args) {
        SBI sbi = new SBI();
        sbi.show();
    }
}
