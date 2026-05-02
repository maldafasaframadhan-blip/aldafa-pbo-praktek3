public class BankAccount {

    // atribut private
    private String accountNumber;
    private String ownerName;
    private double balance;

    // constructor
    public BankAccount(String accountNumber, String ownerName) {

        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    // getter ownerName
    public String getOwnerName() {
        return ownerName;
    }

    // getter balance
    public double getBalance() {
        return balance;
    }

    // method deposit
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit gagal! Jumlah harus lebih dari 0.");
        } else {
            balance += amount;
            System.out.println("Deposit berhasil sebesar: " + amount);
        }
    }

    // method withdraw
    public void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Withdraw gagal! Saldo tidak cukup.");
        } else {
            balance -= amount;
            System.out.println("Withdraw berhasil sebesar: " + amount);
        }
    }
}