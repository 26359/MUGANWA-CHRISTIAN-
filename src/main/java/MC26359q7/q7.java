package MC26359q7;

import java.util.Date;
import java.util.Scanner;

class RealEstateException extends Exception {
    public RealEstateException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws RealEstateException {
        if (id <= 0) throw new RealEstateException("ID must be > 0");
        this.id = id;
    }
}

class Agency extends Entity {
    private final String agencyName, location, phoneNumber;

    public Agency(int id, String agencyName, String location, String phoneNumber)
            throws RealEstateException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new RealEstateException("Phone must be 10 digits");
        this.agencyName = agencyName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }
}

class Agent extends Agency {
    private final String agentName, email, licenseNumber;

    public Agent(int id, String aName, String loc, String phone,
                 String agentName, String email, String licenseNumber)
            throws RealEstateException {
        super(id, aName, loc, phone);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new RealEstateException("Invalid agent email");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }
}

class Property extends Agent {
    private final String propertyCode, propertyType;
    private final double price;

    public Property(int id, String aName, String loc, String phone,
                    String agName, String agEmail, String license,
                    String propertyCode, String propertyType, double price)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license);
        if (price <= 0) throw new RealEstateException("Property price > 0");
        this.propertyCode = propertyCode;
        this.propertyType = propertyType;
        this.price = price;
    }
    public double getPrice() { return price; }
}

class Seller extends Property {
    private final String sellerName, contactNumber;

    public Seller(int id, String aName, String loc, String phone,
                  String agName, String agEmail, String license,
                  String pCode, String pType, double price,
                  String sellerName, String contactNumber)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price);
        if (sellerName.isEmpty()) throw new RealEstateException("Seller name required");
        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }
}

class Buyer extends Seller {
    private final String buyerName, email;

    public Buyer(int id, String aName, String loc, String phone,
                 String agName, String agEmail, String license,
                 String pCode, String pType, double price,
                 String sName, String sContact,
                 String buyerName, String email)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price, sName, sContact);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new RealEstateException("Invalid buyer email");
        this.buyerName = buyerName;
        this.email = email;
    }
}

class Agreement extends Buyer {
    private final String agreementDate, terms;

    public Agreement(int id, String aName, String loc, String phone,
                     String agName, String agEmail, String license,
                     String pCode, String pType, double price,
                     String sName, String sContact,
                     String bName, String bEmail,
                     String agreementDate, String terms)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price,
                sName, sContact, bName, bEmail);
        if (agreementDate.isEmpty() || terms.isEmpty())
            throw new RealEstateException("Agreement date and terms required");
        this.agreementDate = agreementDate;
        this.terms = terms;
    }
}

class Payment extends Agreement {
    private final double paymentAmount;
    private final String paymentDate;

    public Payment(int id, String aName, String loc, String phone,
                   String agName, String agEmail, String license,
                   String pCode, String pType, double price,
                   String sName, String sContact,
                   String bName, String bEmail,
                   String agrDate, String terms,
                   double paymentAmount, String paymentDate)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price,
                sName, sContact, bName, bEmail, agrDate, terms);
        if (paymentAmount <= 0) throw new RealEstateException("Payment amount > 0");
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }
}

class Commission extends Payment {
    final double commissionRate;
    private final double commissionAmount;

    public Commission(int id, String aName, String loc, String phone,
                      String agName, String agEmail, String license,
                      String pCode, String pType, double price,
                      String sName, String sContact,
                      String bName, String bEmail,
                      String agrDate, String terms,
                      double payAmt, String payDate,
                      double commissionRate, double commissionAmount)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price,
                sName, sContact, bName, bEmail, agrDate, terms, payAmt, payDate);
        if (commissionRate < 0) throw new RealEstateException("Commission rate ≥ 0");
        this.commissionRate = commissionRate;
        this.commissionAmount = commissionAmount;
    }
}

final class RealEstateRecord extends Commission {
    public RealEstateRecord(int id, String aName, String loc, String phone,
                            String agName, String agEmail, String license,
                            String pCode, String pType, double price,
                            String sName, String sContact,
                            String bName, String bEmail,
                            String agrDate, String terms,
                            double payAmt, String payDate,
                            double commissionRate, double commissionAmount)
            throws RealEstateException {
        super(id, aName, loc, phone, agName, agEmail, license, pCode, pType, price,
                sName, sContact, bName, bEmail, agrDate, terms, payAmt, payDate,
                commissionRate, commissionAmount);
    }

    public double calculateCommission() {
        return (getPrice() * commissionRate) / 100;
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "     REAL ESTATE MANAGEMENT SYSTEM        ");
        System.out.println("MC26359" + "Buyer          : MUGANWA");
        System.out.println("MC26359" + "Property       : 3-Bedroom House");
        System.out.println("MC26359" + "Property Price : " + getPrice() + " RWF");
        System.out.println("MC26359" + "Commission Rate: " + commissionRate + "%");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "COMMISSION     : " + calculateCommission() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q7 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to calculate Agent Commission...");
            sc.nextLine();

            RealEstateRecord record = new RealEstateRecord(
                    1,
                    "Kigali Homes Agency", "Gisozi", "0781234567",
                    "Agent John", "john@agency.rw", "LIC2025",
                    "PROP001", "House", 85000000,
                    "Seller Paul", "0788888888",
                    "MUGANWA", "muganwa@gmail.com",
                    "22/11/2025", "Full payment on transfer",
                    85000000, "22/11/2025",
                    3.5, 2975000
            );

            record.displayAll();

        } catch (RealEstateException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}