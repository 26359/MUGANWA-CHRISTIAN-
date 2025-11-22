package MC26359q5;

import java.util.Date;
import java.util.Scanner;

class RentalException extends Exception {
    public RentalException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws RentalException {
        if (id <= 0) throw new RentalException("ID must be > 0");
        this.id = id;
    }
    public int getId() { return id; }
}

class Company extends Entity {
    private final String companyName, address, phoneNumber;

    public Company(int id, String companyName, String address, String phoneNumber)
            throws RentalException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new RentalException("Phone must be 10 digits");
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
}

class Branch extends Company {
    private final String branchName, locationCode;

    public Branch(int id, String cName, String addr, String phone,
                  String branchName, String locationCode) throws RentalException {
        super(id, cName, addr, phone);
        if (locationCode.length() <

                3 || !locationCode.matches("[A-Za-z0-9]+"))
            throw new RentalException("Location code ≥ 3 alphanumeric chars");
        this.branchName = branchName;
        this.locationCode = locationCode;
    }
}

class Vehicle extends Branch {
    private final String vehicleType, registrationNumber;
    private final double dailyRate;

    public Vehicle(int id, String cName, String addr, String phone,
                   String bName, String locCode,
                   String vehicleType, String registrationNumber, double dailyRate)
            throws RentalException {
        super(id, cName, addr, phone, bName, locCode);
        if (dailyRate <= 0) throw new RentalException("Daily rate > 0");
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
        this.dailyRate = dailyRate;
    }
    public double getDailyRate() { return dailyRate; }
}

class Customer extends Vehicle {
    private final String customerName, licenseNumber, contactNumber;

    public Customer(int id, String cName, String addr, String phone,
                    String bName, String locCode,
                    String vType, String regNo, double rate,
                    String customerName, String licenseNumber, String contactNumber)
            throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate);
        if (licenseNumber == null || licenseNumber.isEmpty())
            throw new RentalException("License number required");
        this.customerName = customerName;
        this.licenseNumber = licenseNumber;
        this.contactNumber = contactNumber;
    }
}

class Rental extends Customer {
    private final String rentalDate, returnDate;
    private final int rentalDays;

    public Rental(int id, String cName, String addr, String phone,
                  String bName, String locCode,
                  String vType, String regNo, double rate,
                  String custName, String license, String contact,
                  String rentalDate, String returnDate, int rentalDays)
            throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate,
                custName, license, contact);
        if (rentalDays <= 0) throw new RentalException("Rental days > 0");
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.rentalDays = rentalDays;
    }
    public int getRentalDays() { return rentalDays; }
}

class Charge extends Rental {
    private final double rentalCharge, penaltyCharge;

    public Charge(int id, String cName, String addr, String phone,
                  String bName, String locCode,
                  String vType, String regNo, double rate,
                  String custName, String license, String contact,
                  String rDate, String retDate, int days,
                  double rentalCharge, double penaltyCharge) throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate,
                custName, license, contact, rDate, retDate, days);
        if (rentalCharge < 0 || penaltyCharge < 0)
            throw new RentalException("Charges ≥ 0");
        this.rentalCharge = rentalCharge;
        this.penaltyCharge = penaltyCharge;
    }
    public double getRentalCharge() { return rentalCharge; }
    public double getPenaltyCharge() { return penaltyCharge; }
}

class Payment extends Charge {
    private final String paymentMode, transactionId;

    public Payment(int id, String cName, String addr, String phone,
                   String bName, String locCode,
                   String vType, String regNo, double rate,
                   String custName, String license, String contact,
                   String rDate, String retDate, int days,
                   double rCharge, double pCharge,
                   String paymentMode, String transactionId) throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate,
                custName, license, contact, rDate, retDate, days, rCharge, pCharge);
        if (paymentMode.isEmpty() || transactionId.isEmpty())
            throw new RentalException("Payment details required");
        this.paymentMode = paymentMode;
        this.transactionId = transactionId;
    }
}

class Invoice extends Payment {
    private final double totalCharge;

    public Invoice(int id, String cName, String addr, String phone,
                   String bName, String locCode,
                   String vType, String regNo, double rate,
                   String custName, String license, String contact,
                   String rDate, String retDate, int days,
                   double rCharge, double pCharge,
                   String payMode, String transId,
                   double totalCharge) throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate,
                custName, license, contact, rDate, retDate, days, rCharge, pCharge,
                payMode, transId);
        if (totalCharge <= 0) throw new RentalException("Total charge > 0");
        this.totalCharge = totalCharge;
    }
}

final class RentalRecord extends Invoice {
    public RentalRecord(int id, String cName, String addr, String phone,
                        String bName, String locCode,
                        String vType, String regNo, double rate,
                        String custName, String license, String contact,
                        String rDate, String retDate, int days,
                        double rCharge, double pCharge,
                        String payMode, String transId,
                        double totalCharge) throws RentalException {
        super(id, cName, addr, phone, bName, locCode, vType, regNo, rate,
                custName, license, contact, rDate, retDate, days, rCharge, pCharge,
                payMode, transId, totalCharge);
    }

    public double calculateTotalCharge() {
        return getRentalCharge() + getPenaltyCharge();
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "       VEHICLE RENTAL SYSTEM              ");
        System.out.println("MC26359" + "Customer       : MUGANWA");
        System.out.println("MC26359" + "Vehicle        : Toyota RAV4");
        System.out.println("MC26359" + "Rental Days    : 5");
        System.out.println("MC26359" + "Rental Charge  : " + getRentalCharge() + " RWF");
        System.out.println("MC26359" + "Penalty Charge : " + getPenaltyCharge() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL CHARGE   : " + calculateTotalCharge() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q5 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Rental Invoice...");
            sc.nextLine();

            RentalRecord record = new RentalRecord(
                    1,
                    "Rwanda Car Rental", "Kigali", "0781234567",
                    "Main Branch", "KGL",
                    "SUV", "RAD 123 RW", 80000,
                    "MUGANWA", "123456789RW", "0780000000",
                    "22/11/2025", "27/11/2025", 5,
                    400000, 50000,
                    "Mobile Money", "TRX20251122",
                    450000
            );

            record.displayAll();

        } catch (RentalException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}