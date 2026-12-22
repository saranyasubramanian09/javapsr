import java.util.Scanner;

class BankAccount {

    private String customerName;
    private String accountNumber;
    private double balance;

    BankAccount(String customerName, String accountNumber, double balance) {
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
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        balance = balance - amount;
    }
}

class Payment {

    public boolean pay(BankAccount sender, BankAccount receiver,
                       double amount) {
        if (amount <= 0 || sender.getBalance() < amount) {
            return false;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        return true;
    }
}

class UPIPayment extends Payment {

    private String upiPin;

    UPIPayment(String upiPin) {
        this.upiPin = upiPin;
    }

    public boolean verifyPin(String enteredPin) {
        return upiPin.equals(enteredPin);
    }

    public void transfer(BankAccount sender, BankAccount receiver,
                         String enteredPin, double amount) {

        if (!verifyPin(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            System.out.println();
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
            return;
        }

        if (!pay(sender, receiver, amount)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance or Invalid Amount");
            return;
        }

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + sender.getCustomerName());
        System.out.println("Receiver: " + receiver.getCustomerName());
        System.out.println("Transferred Amount: " + amount);
        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());
    }
}

class DebitCardPayment extends Payment {

    public void cardPayment(BankAccount account, double amount) {

        if (pay(account, account, amount)) {
            System.out.println("Debit Card Payment Successful");
            System.out.println("Updated Balance: " + account.getBalance());
        } else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        String pin1 = sc.next();

        String name2 = sc.next();
        String acc2 = sc.next();
        double balance2 = sc.nextDouble();
        String pin2 = sc.next();

        String enteredPin = sc.next();
        double amount = sc.nextDouble();

        BankAccount b1 = new BankAccount(name1, acc1, balance1);
        BankAccount b2 = new BankAccount(name2, acc2, balance2);

        UPIPayment upi = new UPIPayment(pin1);

        upi.transfer(b1, b2, enteredPin, amount);

        sc.close();
    }
}