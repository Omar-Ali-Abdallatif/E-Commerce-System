package system.user;

public class Customer {
    private double balance;

    public Customer(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void pay(double amount){
        this.balance -= amount;
    }
}
