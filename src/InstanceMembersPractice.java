import java.util.Random;
import java.util.ArrayList;
import java.util.Date;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Instance Variables & Methods
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * instance variables, instance methods, dan perbedaannya dengan static.
         */

        // ===== INSTANCE VARIABLES BASICS =====
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Latihan 1: Memahami instance variables
        // Buat beberapa object dari class BankAccount
        // Tunjukkan bahwa setiap object memiliki data sendiri

        // Buat 3 object BankAccount dengan data berbeda
        BankAccount acc1 = new BankAccount("Andi", "Savings", 1500000);
        BankAccount acc2 = new BankAccount("Budi", "Checking", 500000);
        BankAccount acc3 = new BankAccount("Citra", "Savings", 2500000);

        // Tampilkan saldo masing-masing account
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Lakukan transaksi pada masing-masing account
        acc1.deposit(500000);
        acc2.withdraw(200000);
        acc3.deposit(1000000);

        // Tunjukkan bahwa perubahan pada satu object tidak mempengaruhi yang lain
        System.out.println("\nSetelah transaksi:");
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");

        // Demonstrasikan berbagai jenis instance methods
        acc1.calculateInterest(0.05);
        acc1.displayBalance();

        System.out.println(acc1.getAccountStatus());
        acc1.deactivateAccount();
        System.out.println(acc1.getAccountStatus());
        acc1.activateAccount();

        // ===== METHOD INTERACTION =====
        System.out.println("\n=== METHOD INTERACTION ===");

        // Demonstrasikan method chaining
        acc1.deposit(50000).withdraw(10000).displayBalance();

        // ===== OBJECT COLLABORATION =====
        System.out.println("\n=== OBJECT COLLABORATION ===");

        // Implementasikan transfer uang antar account
        acc1.transfer(acc2, 200000);
        acc1.displayBalance();
        acc2.displayBalance();

        // Buat history transaksi
        acc1.printStatement();
        acc2.printStatement();
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class BankAccount
class BankAccount {
    // Instance variables
    String accountNumber;
    String accountHolderName;
    double balance;
    String accountType;
    boolean isActive;
    ArrayList<Transaction> history = new ArrayList<>();

    // Constructor(s)
    public BankAccount(String holderName, String type, double initialBalance) {
        Random rand = new Random();
        this.accountNumber = "ACC" + (1000 + rand.nextInt(9000));
        this.accountHolderName = holderName;
        this.accountType = type;
        this.balance = initialBalance;
        this.isActive = true;
        history.add(new Transaction("OPEN", initialBalance, "Akun dibuka dengan saldo awal"));
    }

    // Instance methods untuk account operations
    public BankAccount deposit(double amount) {
        if (!isActive) {
            System.out.println(accountHolderName + ": Akun tidak aktif!");
            return this;
        }
        balance += amount;
        history.add(new Transaction("DEPOSIT", amount, "Setoran tunai"));
        System.out.println(accountHolderName + " menambah saldo: " + amount);
        return this;
    }

    public BankAccount withdraw(double amount) {
        if (!isActive) {
            System.out.println(accountHolderName + ": Akun tidak aktif!");
            return this;
        }
        if (canWithdraw(amount)) {
            balance -= amount;
            history.add(new Transaction("WITHDRAW", amount, "Penarikan tunai"));
            System.out.println(accountHolderName + " menarik: " + amount);
        } else {
            System.out.println(accountHolderName + ": saldo tidak cukup untuk menarik " + amount);
        }
        return this;
    }

    public void transfer(BankAccount target, double amount) {
        if (!isActive) {
            System.out.println("Akun " + accountHolderName + " tidak aktif, transfer gagal.");
            return;
        }
        if (canWithdraw(amount)) {
            this.balance -= amount;
            target.balance += amount;
            history.add(new Transaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountHolderName));
            target.history.add(new Transaction("TRANSFER_IN", amount, "Transfer dari " + this.accountHolderName));
            System.out.println("Transfer " + amount + " dari " + this.accountHolderName + " ke " + target.accountHolderName + " berhasil.");
        } else {
            System.out.println("Transfer gagal: saldo tidak cukup.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void getAccountInfo() {
        System.out.println("Account: " + accountNumber + " | Pemilik: " + accountHolderName + " | Tipe: " + accountType + " | Saldo: " + balance);
    }

    public void activateAccount() {
        isActive = true;
        System.out.println("Akun " + accountHolderName + " diaktifkan kembali.");
    }

    public void deactivateAccount() {
        isActive = false;
        System.out.println("Akun " + accountHolderName + " dinonaktifkan.");
    }

    // Instance methods untuk business logic
    public void calculateInterest(double rate) {
        if (isActive) {
            double interest = balance * rate;
            balance += interest;
            history.add(new Transaction("INTEREST", interest, "Bunga ditambahkan"));
            System.out.println("Bunga sebesar " + interest + " telah ditambahkan ke saldo " + accountHolderName);
        }
    }

    public boolean canWithdraw(double amount) {
        return balance >= amount && isActive;
    }

    public String getAccountStatus() {
        return "Akun " + accountHolderName + " saat ini " + (isActive ? "Aktif" : "Nonaktif");
    }

    // Instance methods untuk formatting/display
    public BankAccount displayBalance() {
        System.out.println("Saldo " + accountHolderName + ": " + balance);
        return this;
    }

    public void printStatement() {
        System.out.println("\n=== MUTASI REKENING: " + accountHolderName + " ===");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}

// Implementasikan class Transaction (untuk history)
class Transaction {
    static int counter = 100;
    String transactionId;
    String type;
    double amount;
    Date timestamp;
    String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = "TX" + (++counter);
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = new Date();
    }

    public String toString() {
        return transactionId + " | " + type + " | Rp" + amount + " | " + timestamp + " | " + description;
    }
}

// Implementasikan class Customer
class Customer {
    String customerId;
    String name;
    String phone;
    String email;
    ArrayList<BankAccount> accounts = new ArrayList<>();

    public Customer(String name, String phone, String email) {
        Random rand = new Random();
        this.customerId = "CUS" + (1000 + rand.nextInt(9000));
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public void showAccounts() {
        System.out.println("\nAkun milik " + name + ":");
        for (BankAccount a : accounts) {
            a.getAccountInfo();
        }
    }
}
