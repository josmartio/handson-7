import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        // ===== SETUP LIBRARY SYSTEM =====
        Library library = new Library("UNAI Central Library");

        Book book1 = new Book("001", "Pemrograman Java", "Andi", "Informatika", 2020, BookCategory.SCIENCE);
        Book book2 = new Book("002", "Sejarah Dunia", "Taufik", "Gramedia", 2015, BookCategory.HISTORY);
        Book book3 = new Book("003", "Biografi Einstein", "Albert", "EduBooks", 2018, BookCategory.BIOGRAPHY);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        Member m1 = new Member("M001", "Josmartio Malau", "josmartio@unai.edu", "0812345678", "UNAI Dorm", MembershipType.STUDENT);
        Member m2 = new Member("M002", "Mam", "mam@unai.edu", "0823456789", "Bandung", MembershipType.FACULTY);
        library.registerMember(m1);
        library.registerMember(m2);

        // ===== BORROWING SYSTEM =====
        library.borrowBook("M001", "001");
        library.borrowBook("M001", "002");
        library.returnBook("M001", "001");

        // ===== REPORTING =====
        library.generatePopularBooksReport();
        library.generateActiveMembersReport();
        library.displayLibraryStats();
    }
}

// ===== CLASS DEFINITIONS =====
class Book {
    private String isbn, title, author, publisher;
    private int yearPublished, borrowCount;
    private BookCategory category;
    private boolean isAvailable = true;

    static int totalBooks = 0;

    public Book(String isbn, String title, String author, String publisher, int yearPublished, BookCategory category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = yearPublished;
        this.category = category;
        totalBooks++;
    }

    public boolean borrowBook() {
        if (!isAvailable) return false;
        isAvailable = false;
        borrowCount++;
        return true;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public int getPopularityScore() {
        return borrowCount;
    }

    public void displayBookInfo() {
        System.out.println("[" + isbn + "] " + title + " by " + author + " (" + yearPublished + ") | " + category);
    }

    public boolean isClassic() {
        return LocalDate.now().getYear() - yearPublished > 20;
    }

    public int getAgeInYears() {
        return LocalDate.now().getYear() - yearPublished;
    }

    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return isAvailable; }
    public String getTitle() { return title; }
}

class Member {
    private String memberId, name, email, phone, address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive = true;
    private int borrowedBooks = 0;

    static int totalMembers = 0;
    static final int MAX_BOOKS_ALLOWED = 3;

    public Member(String memberId, String name, String email, String phone, String address, MembershipType type) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.membershipType = type;
        this.joinDate = LocalDate.now();
        totalMembers++;
    }

    public boolean canBorrowMore() {
        return borrowedBooks < MAX_BOOKS_ALLOWED;
    }

    public void increaseBorrow() { borrowedBooks++; }
    public void decreaseBorrow() { borrowedBooks--; }

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void upgradeMembership() {
        if (membershipType == MembershipType.STUDENT) {
            membershipType = MembershipType.FACULTY;
        }
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public boolean isActive() { return isActive; }
}

class BorrowRecord {
    private String recordId, memberId, isbn;
    private LocalDate borrowDate, dueDate, returnDate;
    private double fine = 0;

    static int totalRecords = 0;

    public BorrowRecord(String recordId, String memberId, String isbn) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(7);
        totalRecords++;
    }

    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        calculateFine();
    }

    public void extendLoan() {
        this.dueDate = this.dueDate.plusDays(3);
    }

    public void calculateFine() {
        if (returnDate.isAfter(dueDate)) {
            fine = ChronoUnit.DAYS.between(dueDate, returnDate) * Library.FINE_PER_DAY;
        }
    }

    public double getFine() { return fine; }
    public String getIsbn() { return isbn; }
    public String getMemberId() { return memberId; }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowRecord> borrowRecords;

    static String libraryName;
    static final double FINE_PER_DAY = 1000.0;

    private int maxBooksPerMember = 3;
    private int loanPeriodDays = 7;

    public Library(String name) {
        libraryName = name;
        books = new ArrayList<>();
        members = new ArrayList<>();
        borrowRecords = new ArrayList<>();
    }

    // Book management
    public void addBook(Book b) {
        books.add(b);
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.isAvailable()) result.add(b);
        }
        return result;
    }

    // Member management
    public void registerMember(Member m) {
        members.add(m);
    }

    private Member getMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    private Book getBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    // Borrowing
    public void borrowBook(String memberId, String isbn) {
        Member m = getMemberById(memberId);
        Book b = getBookByIsbn(isbn);
        if (m != null && b != null && b.isAvailable() && m.canBorrowMore()) {
            b.borrowBook();
            m.increaseBorrow();
            borrowRecords.add(new BorrowRecord("R" + (borrowRecords.size() + 1), memberId, isbn));
            System.out.println(m.getName() + " meminjam buku: " + b.getTitle());
        } else {
            System.out.println("Peminjaman gagal untuk " + memberId);
        }
    }

    public void returnBook(String memberId, String isbn) {
        for (BorrowRecord r : borrowRecords) {
            if (r.getMemberId().equals(memberId) && r.getIsbn().equals(isbn)) {
                r.returnBook();
                getBookByIsbn(isbn).returnBook();
                getMemberById(memberId).decreaseBorrow();
                System.out.println("Buku dikembalikan oleh " + memberId + " | Denda: Rp" + r.getFine());
                break;
            }
        }
    }

    // Reporting
    public void generatePopularBooksReport() {
        System.out.println("\n=== Laporan Buku Terpopuler ===");
        for (Book b : books) {
            System.out.println(b.getTitle() + " | Dipinjam: " + b.getPopularityScore() + "x");
        }
    }

    public void generateActiveMembersReport() {
        System.out.println("\n=== Laporan Member Aktif ===");
        for (Member m : members) {
            if (m.isActive()) System.out.println(m.getName());
        }
    }

    public void displayLibraryStats() {
        System.out.println("\n=== Statistik Perpustakaan ===");
        System.out.println("Total Buku: " + Book.totalBooks);
        System.out.println("Total Member: " + Member.totalMembers);
        System.out.println("Total Transaksi: " + BorrowRecord.totalRecords);
    }
}

class LibraryUtils {
    static final int MAX_DAYS_LOAN = 7;
    static final double FINE_RATE = 1000.0;

    private LibraryUtils() {}

    static boolean isValidISBN(String isbn) {
        return isbn != null && isbn.matches("\\d{3,}");
    }

    static boolean isValidEmail(String email) {
        return email.contains("@") && email.endsWith(".edu");
    }

    static String formatDate(LocalDate date) {
        return date.toString();
    }

    static double calculateLateFee(long daysLate) {
        return daysLate * FINE_RATE;
    }
}

// ENUMS
enum BookCategory {
    FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY
}

enum MembershipType {
    STUDENT, FACULTY, PUBLIC
}
