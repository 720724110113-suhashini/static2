
class Bank {

    int accountNo;
    double balance;

    static double rate = 6.0;

    Bank(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    static double calculateInterest(double balance) {
        return balance * rate / 100;
    }

    void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }

    public static void main(String[] args) {

        Bank b1 = new Bank(101, 10000);
        Bank b2 = new Bank(102, 20000);

        System.out.println("Before Rate Change:");
        b1.display();
        b2.display();

        rate = 8.0;

        System.out.println("After Rate Change:");
        b1.display();
        b2.display();
    }
}

