package atm;

public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, double balance, int pin) {
        super(accountNumber, balance, pin);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }
}
