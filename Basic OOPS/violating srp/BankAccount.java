class BankAccount {
    private String accountNo;
    private double balance;
    
    public BankAccount(String accountNo, double balance) {
        this.accountNo=accountNo;
        this.balance=balance;
    }
    
    public void deposit(double amount) {
        // if (accountNo = accountNo) {
            balance += amount;
        // }
    }
    
    public void withdrawl(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("insufficient balance");
        }
    }
    
    public void display() {
        System.out.println("balance" + balance);
    }

    public static void main(String[] args) {
    
        BankAccount acc = new BankAccount("123", 12345);
        acc.display();
        acc.deposit(1);
        acc.display();
        acc.withdrawl(2);
        acc.display();
    }
}