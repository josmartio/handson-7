public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");
        Counter c1 = new Counter("Counter A");
        Counter c2 = new Counter("Counter B");
        Counter c3 = new Counter("Counter C");

        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        System.out.println("Total global count (static): " + Counter.getGlobalCount());
        Counter.displayAppInfo();

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");
        double area = MathUtils.calculateCircleArea(7);
        System.out.println("Luas lingkaran radius 7 = " + area);

        double distance = MathUtils.calculateDistance(0, 0, 3, 4);
        System.out.println("Jarak antara (0,0) dan (3,4) = " + distance);

        System.out.println("Apakah 13 bilangan prima? " + MathUtils.isPrime(13));
        System.out.println("Faktorial dari 5 = " + MathUtils.factorial(5));
        System.out.println("2 pangkat 8 = " + MathUtils.power(2, 8));

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");
        Counter c4 = new Counter("Counter D");
        c4.incrementInstance();
        c4.displayCounterInfo();
        System.out.println("Global count masih sama karena static: " + Counter.getGlobalCount());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");
        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        conn1.connect();
        conn1.executeQuery("SELECT * FROM students");

        DatabaseConnection conn2 = DatabaseConnection.getConnection();
        conn2.connect();
        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());

        DatabaseConnection.closeAllConnections();
        System.out.println("Active connections setelah ditutup: " + DatabaseConnection.getActiveConnectionCount());

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");
        Student.setUniversityName("Universitas Advent Indonesia");

        Student s1 = new Student("S001", "Josmartio Malau", "Sistem informasi", 3.8);
        Student s2 = new Student("S002", "Budi Santoso", "Manajemen", 3.2);
        Student s3 = new Student("S003", "Sinta Marpaung", "Keperawatan", 3.9);

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();

        System.out.println("Total mahasiswa: " + Student.getTotalStudents());
        System.out.println("Universitas: " + Student.getUniversityName());
    }
}

// ===== CLASS DEFINITIONS =====

// ===================== COUNTER CLASS =====================
class Counter {
    static int globalCount = 0;
    static final String APP_NAME = "Static Counter App";
    int instanceCount = 0;
    String counterName;

    static {
        System.out.println("[Static Block] Inisialisasi aplikasi: " + APP_NAME);
    }

    public Counter(String counterName) {
        this.counterName = counterName;
        globalCount++;
        instanceCount++;
    }

    static int getGlobalCount() {
        return globalCount;
    }

    static void resetGlobalCount() {
        globalCount = 0;
    }

    static void displayAppInfo() {
        System.out.println("Aplikasi: " + APP_NAME + " | Total objek dibuat: " + globalCount);
    }

    int getInstanceCount() {
        return instanceCount;
    }

    void incrementInstance() {
        instanceCount++;
    }

    void displayCounterInfo() {
        System.out.println("[" + counterName + "] Instance count: " + instanceCount + " | Global count: " + globalCount);
    }
}

// ===================== MATH UTILS CLASS =====================
class MathUtils {
    static final double PI = 3.14159;
    static final double E = 2.71828;

    private MathUtils() { }

    static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    static double power(double base, int exponent) {
        double result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }
}

// ===================== DATABASE CONNECTION CLASS =====================
class DatabaseConnection {
    static int maxConnections = 3;
    static int activeConnections = 0;
    static boolean isInitialized = false;

    String connectionId;
    boolean isConnected = false;
    String database = "MainDB";

    static {
        System.out.println("[Static Block] Inisialisasi pool koneksi database...");
        isInitialized = true;
    }

    private DatabaseConnection(String connectionId) {
        this.connectionId = connectionId;
    }

    static DatabaseConnection getConnection() {
        if (activeConnections < maxConnections) {
            activeConnections++;
            return new DatabaseConnection("Conn-" + activeConnections);
        } else {
            System.out.println("Tidak ada koneksi tersedia!");
            return null;
        }
    }

    static void closeAllConnections() {
        System.out.println("Menutup semua koneksi...");
        activeConnections = 0;
    }

    static int getActiveConnectionCount() {
        return activeConnections;
    }

    void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println(connectionId + " terhubung ke " + database);
        }
    }

    void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println(connectionId + " telah diputuskan.");
        }
    }

    void executeQuery(String query) {
        if (isConnected) {
            System.out.println(connectionId + " menjalankan query: " + query);
        } else {
            System.out.println("Koneksi belum aktif untuk " + connectionId);
        }
    }
}

// ===================== STUDENT CLASS =====================
class Student {
    static String universityName;
    static int totalStudents = 0;

    String studentId, name, major;
    double gpa;

    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    static int getTotalStudents() {
        return totalStudents;
    }

    static void setUniversityName(String name) {
        universityName = name;
    }

    static String getUniversityName() {
        return universityName;
    }

    void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }

    void displayStudentInfo() {
        System.out.println("ID: " + studentId + " | Nama: " + name + " | Jurusan: " + major + " | GPA: " + gpa +
                (isHonorStudent() ? "(Honors)" : ""));
    }

    boolean isHonorStudent() {
        return gpa >= 3.75;
    }
}
