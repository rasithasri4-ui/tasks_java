
class BankAccount {
    private String customerName;
    private String accountNumber;
    private double balance;

    public BankAccount(String customerName, String accountNumber, double balance) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class UPIPayment {
    private String pin;

    public UPIPayment(String pin) {
        this.pin = pin;
    }

    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void transfer(BankAccount sender, BankAccount receiver,
                         String enteredPin, double amount) {

        if (!verifyPin(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            return;
        }

        if (amount <= 0 || sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance or Invalid Amount");
            return;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + sender.getCustomerName());
        System.out.println("Receiver: " + receiver.getCustomerName());
        System.out.println("Transferred Amount: " + (int)amount);
        System.out.println("Sender Balance: " + (int)sender.getBalance());
        System.out.println("Receiver Balance: " + (int)receiver.getBalance());
    }
}

class DebitCardPayment {
    public void pay(BankAccount account, double amount) {
        if (account.withdraw(amount)) {
            System.out.println("Debit Card Payment Successful");
            System.out.println("Customer: " + account.getCustomerName());
            System.out.println("Remaining Balance: " + account.getBalance());
        } else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class Bank {
    public static void main(String[] args) {

        BankAccount saran = new BankAccount("Saran", "ACC101", 20000);
        BankAccount arun = new BankAccount("Arun", "ACC102", 5000);

        UPIPayment upi = new UPIPayment("1111");

        upi.transfer(saran, arun, "1111", 3000);
    }
}
