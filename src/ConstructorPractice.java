import java.time.LocalDate;
import java.time.Period;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * constructors, constructor overloading, dan keyword this.
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Latihan 1: Memahami default constructor
        // Buat class dengan dan tanpa custom constructor
        // Tunjukkan perbedaan penggunaan default constructor
        SimpleClass s1 = new SimpleClass();
        System.out.println("Object SimpleClass dibuat: " + s1);

        // Demonstrasikan penggunaan default constructor
        Product pDefault = new Product();
        pDefault.displayProductInfo();

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        // Latihan 2: Multiple constructors untuk berbagai skenario
        Product p1 = new Product("P001", "Laptop", "Laptop Gaming", 15000000, "Elektronik", 10, "Asus");
        Product p2 = new Product("P002", "Mouse", 200000);
        Product p3 = new Product(p1);

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();

        // ===== KEYWORD THIS =====
        System.out.println("\n=== KEYWORD THIS ===");

        // Demonstrasikan berbagai penggunaan this
        p2.updateStock(5);
        p2.applyDiscount(10);
        System.out.println("Ketersediaan produk p2: " + p2.isAvailable());

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        // Latihan 4: Constructor yang memanggil constructor lain
        Employee e1 = new Employee("E001", "Andi", "Saputra");
        Employee e2 = new Employee("E002", "Budi", "Santoso", "IT", "Programmer", 8000000);
        Employee e3 = new Employee("E003", "Citra", "Lestari", "HRD", "Manager", 10000000, LocalDate.of(2018, 3, 1));

        e1.getEmployeeInfo();
        e2.giveRaise(10);
        e2.getEmployeeInfo();
        e3.getEmployeeInfo();

        // ===== INITIALIZATION ORDER =====
        System.out.println("\n=== INITIALIZATION ORDER ===");
        InitializationDemo demo = new InitializationDemo();
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class SimpleClass (tanpa custom constructor)
class SimpleClass {
    // Hanya instance variables, tanpa constructor
    String message = "SimpleClass dibuat tanpa constructor custom";
}

// Implementasikan class Product dengan constructor overloading
class Product {
    // Instance variables
    String productId;
    String name;
    String description;
    double price;
    String category;
    int inStock;
    String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "Tidak ada deskripsi", price, "Umum", 0, "Tidak diketahui");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor with default values
    public Product() {
        this("0000", "Produk Default", "Belum ada deskripsi", 0.0, "Umum", 0, "Belum ditentukan");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("Produk: " + name + " (" + productId + ")");
        System.out.println("Deskripsi: " + description);
        System.out.println("Harga: Rp" + price);
        System.out.println("Kategori: " + category);
        System.out.println("Stok: " + inStock + " | Supplier: " + supplier);
        System.out.println("-----------------------------------");
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("Stok produk " + this.name + " diperbarui. Stok sekarang: " + this.inStock);
    }

    public void applyDiscount(double percentage) {
        double discount = this.price * (percentage / 100);
        this.price -= discount;
        System.out.println("Diskon " + percentage + "% diterapkan pada " + this.name + ". Harga baru: Rp" + this.price);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// Implementasikan class Employee dengan constructor chaining
class Employee {
    // Instance variables
    String employeeId;
    String firstName;
    String lastName;
    String department;
    String position;
    double salary;
    LocalDate hireDate;

    // Constructor chaining examples
    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "General", "Staff", 5000000, LocalDate.now());
    }

    public Employee(String employeeId, String firstName, String lastName, String department, String position, double salary) {
        this(employeeId, firstName, lastName, department, position, salary, LocalDate.now());
    }

    public Employee(String employeeId, String firstName, String lastName, String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Methods
    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public int calculateYearsOfService() {
        return Period.between(this.hireDate, LocalDate.now()).getYears();
    }

    public void getEmployeeInfo() {
        System.out.println("\nID: " + employeeId + " | Nama: " + getFullName());
        System.out.println("Departemen: " + department + " | Posisi: " + position);
        System.out.println("Gaji: Rp" + salary + " | Lama kerja: " + calculateYearsOfService() + " tahun");
    }

    public void giveRaise(double percentage) {
        double raise = this.salary * (percentage / 100);
        this.salary += raise;
        System.out.println("Gaji " + this.getFullName() + " naik " + percentage + "% menjadi Rp" + this.salary);
    }
}

// Implementasikan class InitializationDemo
class InitializationDemo {
    // Tunjukkan instance variable initialization
    int x = initializeX();
    String message = "Objek InitializationDemo dibuat";

    // Constructor
    public InitializationDemo() {
        System.out.println(">>> Constructor InitializationDemo dipanggil");
        System.out.println("Nilai x sekarang: " + x);
        System.out.println(message);
    }

    private int initializeX() {
        System.out.println(">>> Inisialisasi variabel x dilakukan sebelum constructor");
        return 42;
    }
}
