public class AccessModifiersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Access Modifiers & Encapsulation
         */

        // ===== MASALAH DENGAN PUBLIC VARIABLES =====
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        // Demonstrasikan masalah public variables
        BadExample bad = new BadExample("Andi", 25, 3000.0, "andi@mail.com");
        System.out.println("Sebelum diubah: " + bad.name + ", " + bad.age + ", " + bad.salary + ", " + bad.email);

        // Data dapat diubah sembarangan dari luar
        bad.age = -10;
        bad.salary = -999;
        bad.email = "salah_format";
        System.out.println("Setelah diubah dari luar: " + bad.name + ", " + bad.age + ", " + bad.salary + ", " + bad.email);
        bad.showCorruptionExample();

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\n=== ENCAPSULATION SOLUTION ===");
        GoodExample good = new GoodExample("Budi", 30, 5000.0, "budi@mail.com");
        good.displayInfo();

        // Uji validasi setter
        good.setAge(70);
        good.setSalary(-1000);
        good.setEmail("salah_email");
        good.displayInfo();

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");
        AccessModifierDemo demo = new AccessModifierDemo();
        demo.testAccess();

        // ===== GETTER/SETTER BEST PRACTICES =====
        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");
        BankAccountSecure acc = new BankAccountSecure("12345", 1000.0, "1234");
        acc.deposit(500);
        acc.checkBalance("1234");
        acc.withdraw(300, "1234");
        acc.checkBalance("1234");
        acc.changePin("1234", "9999");
        acc.withdraw(200, "9999");
        acc.checkBalance("9999");
    }
}

// ===== CLASS DEFINITIONS =====

class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    public void showCorruptionExample() {
        System.out.println("Data rusak! Tidak ada perlindungan terhadap nilai negatif atau format salah.");
    }
}

// ===================== GOOD EXAMPLE (ENCAPSULATION) =====================
class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }

    // Setter dengan validasi
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Nama tidak boleh kosong");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("Usia harus antara 17 dan 65");
        } else {
            this.age = age;
        }
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Gaji harus positif");
        } else {
            this.salary = salary;
        }
    }

    public void setEmail(String email) {
        if (!validateEmail(email)) {
            System.out.println("Format email tidak valid");
        } else {
            this.email = email;
        }
    }

    private boolean validateEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.1;
    }

    public void displayInfo() {
        System.out.println("Nama: " + name + " | Usia: " + age + " | Gaji: " + salary + " | Email: " + email);
    }
}

// ===================== BANK ACCOUNT SECURE =====================
class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked = false;

    public BankAccountSecure(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        if (isValidAmount(balance)) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
        this.pin = pin;
    }

    public void deposit(double amount) {
        if (isLocked) {
            System.out.println("Akun terkunci.");
            return;
        }
        if (isValidAmount(amount)) {
            balance += amount;
            System.out.println("Deposit berhasil: " + amount);
        } else {
            System.out.println("Jumlah tidak valid.");
        }
    }

    public void withdraw(double amount, String pin) {
        if (!validatePin(pin)) {
            System.out.println("PIN salah!");
            lockAccount();
            return;
        }
        if (!isValidAmount(amount)) {
            System.out.println("Jumlah tidak valid.");
            return;
        }
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Penarikan berhasil: " + amount);
        } else {
            System.out.println("Saldo tidak cukup.");
        }
    }

    public void checkBalance(String pin) {
        if (validatePin(pin)) {
            System.out.println("Saldo saat ini: " + balance);
        } else {
            System.out.println("PIN salah, tidak bisa cek saldo.");
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin)) {
            this.pin = newPin;
            System.out.println("PIN berhasil diganti.");
        } else {
            System.out.println("PIN lama salah.");
        }
    }

    private boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    private void lockAccount() {
        isLocked = true;
        System.out.println("Akun terkunci karena kesalahan keamanan.");
    }

    private boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Locked" : "Active";
    }

    public void setSecurityLevel(int level) {
        System.out.println("Level keamanan diset ke: " + level);
    }
}

// ===================== ACCESS MODIFIER DEMO =====================
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    public void testAccess() {
        System.out.println("Mengakses semua field dari dalam class:");
        System.out.println(privateField + " | " + protectedField + " | " + defaultField + " | " + publicField);

        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
    }
}
