package MC26359q8;

import java.util.Date;
import java.util.Scanner;

class LibraryException extends Exception {
    public LibraryException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws LibraryException {
        if (id <= 0) throw new LibraryException("ID must be > 0");
        this.id = id;
    }
}

class Library extends Entity {
    private final String libraryName, location, phoneNumber;

    public Library(int id, String libraryName, String location, String phoneNumber)
            throws LibraryException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new LibraryException("Phone must be 10 digits");
        this.libraryName = libraryName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }
}

class Section extends Library {
    private final String sectionName, sectionCode;

    public Section(int id, String libName, String loc, String phone,
                   String sectionName, String sectionCode) throws LibraryException {
        super(id, libName, loc, phone);
        if (sectionCode.length() < 3)
            throw new LibraryException("Section code ≥ 3 characters");
        this.sectionName = sectionName;
        this.sectionCode = sectionCode;
    }
}

class Book extends Section {
    private final String title, author, ISBN;

    public Book(int id, String libName, String loc, String phone,
                String secName, String secCode,
                String title, String author, String ISBN) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode);
        if (ISBN.length() < 10)
            throw new LibraryException("ISBN must be ≥ 10 characters");
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }
}

class Member extends Book {
    private final String memberName, contactNumber;
    private final int memberId;

    public Member(int id, String libName, String loc, String phone,
                  String secName, String secCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber)
            throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN);
        if (memberId <= 0) throw new LibraryException("Member ID > 0");
        this.memberName = memberName;
        this.memberId = memberId;
        this.contactNumber = contactNumber;
    }
}

class Borrow extends Member {
    private final String borrowDate, returnDate;

    public Borrow(int id, String libName, String loc, String phone,
                  String secName, String secCode,
                  String title, String author, String ISBN,
                  String memName, int memId, String contact,
                  String borrowDate, String returnDate) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN,
                memName, memId, contact);
        if (borrowDate.isEmpty() || returnDate.isEmpty())
            throw new LibraryException("Borrow/Return date cannot be empty");
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }
}

class Fine extends Borrow {
    private final double fineAmount;
    private final int daysLate;

    public Fine(int id, String libName, String loc, String phone,
                String secName, String secCode,
                String title, String author, String ISBN,
                String memName, int memId, String contact,
                String bDate, String rDate,
                double fineAmount, int daysLate) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN,
                memName, memId, contact, bDate, rDate);
        if (fineAmount < 0) throw new LibraryException("Fine amount ≥ 0");
        this.fineAmount = fineAmount;
        this.daysLate = daysLate;
    }
    public double getFineAmount() { return fineAmount; }
    public int getDaysLate() { return daysLate; }
}

class Payment extends Fine {
    private final String paymentDate, paymentMode;

    public Payment(int id, String libName, String loc, String phone,
                   String secName, String secCode,
                   String title, String author, String ISBN,
                   String memName, int memId, String contact,
                   String bDate, String rDate,
                   double fAmount, int dLate,
                   String paymentDate, String paymentMode) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN,
                memName, memId, contact, bDate, rDate, fAmount, dLate);
        if (paymentDate.isEmpty() || paymentMode.isEmpty())
            throw new LibraryException("Payment details required");
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }
}

class Record extends Payment {
    private final double totalFine;

    public Record(int id, String libName, String loc, String phone,
                  String secName, String secCode,
                  String title, String author, String ISBN,
                  String memName, int memId, String contact,
                  String bDate, String rDate,
                  double fAmount, int dLate,
                  String payDate, String payMode,
                  double totalFine) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN,
                memName, memId, contact, bDate, rDate, fAmount, dLate, payDate, payMode);
        if (totalFine <= 0) throw new LibraryException("Total fine > 0");
        this.totalFine = totalFine;
    }
}

final class LibraryRecord extends Record {
    public LibraryRecord(int id, String libName, String loc, String phone,
                         String secName, String secCode,
                         String title, String author, String ISBN,
                         String memName, int memId, String contact,
                         String bDate, String rDate,
                         double fAmount, int dLate,
                         String payDate, String payMode,
                         double totalFine) throws LibraryException {
        super(id, libName, loc, phone, secName, secCode, title, author, ISBN,
                memName, memId, contact, bDate, rDate, fAmount, dLate, payDate, payMode, totalFine);
    }

    public double calculateFine() {
        return getFineAmount() * getDaysLate();
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "      LIBRARY MANAGEMENT SYSTEM           ");
        System.out.println("MC26359" + "Member         : MUGANWA");
        System.out.println("MC26359" + "Book           : Java Programming");
        System.out.println("MC26359" + "Days Late      : " + getDaysLate());
        System.out.println("MC26359" + "Fine per Day   : " + getFineAmount() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL FINE     : " + calculateFine() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q8 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to calculate Library Fine...");
            sc.nextLine();

            LibraryRecord record = new LibraryRecord(
                    1,
                    "University Library", "Kigali", "0781234567",
                    "Computer Science", "CS1",
                    "Java Programming", "James Gosling", "9781234567890",
                    "MUGANWA", 26359, "0780000000",
                    "01/11/2025", "15/11/2025",
                    500, 10,
                    "22/11/2025", "Mobile Money",
                    5000
            );

            record.displayAll();

        } catch (LibraryException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}