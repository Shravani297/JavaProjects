package encapsulation;

class Demo1 {
    private String bankName;
    private double interestRate;
    private String location;

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

class Bank extends Demo1 {

    Bank() {
        super.setBankName("SBI");
        super.setInterestRate(7);
        super.setLocation("Kolhapur");
    }

    void show() {
        System.out.println("Name: " + super.getBankName());
        System.out.println("Interest Rate: " + super.getInterestRate());
        System.out.println("Location: " + super.getLocation());
    }
}

public class Main {
    public static void main(String[] args) {

        Bank b1 = new Bank();
        b1.setBankName("SBI");
        b1.setInterestRate(7.0);
        b1.setLocation("Kolhapur");
        b1.show();



        Bank b2 = new Bank();
        b2.setBankName("HDFC");
        b2.setInterestRate(6.5);
        b2.setLocation("Pune");
        b2.show();

        
    }
}