package MC26359q4;

import java.util.Date;
import java.util.Scanner;

class HotelException extends Exception {
    public HotelException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws HotelException {
        if (id <= 0) throw new HotelException("ID must be > 0");
        this.id = id;
    }
    public int getId() { return id; }
}

class Hotel extends Entity {
    private final String hotelName, address, phoneNumber, email;

    public Hotel(int id, String hotelName, String address, String phoneNumber, String email)
            throws HotelException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new HotelException("Phone must be 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new HotelException("Invalid email");
        this.hotelName = hotelName; this.address = address;
        this.phoneNumber = phoneNumber; this.email = email;
    }
}

class Room extends Hotel {
    private final String roomNumber, roomType;
    private final double pricePerNight;

    public Room(int id, String hName, String addr, String phone, String email,
                String roomNumber, String roomType, double pricePerNight) throws HotelException {
        super(id, hName, addr, phone, email);
        if (pricePerNight <= 0) throw new HotelException("Price per night > 0");
        this.roomNumber = roomNumber; this.roomType = roomType; this.pricePerNight = pricePerNight;
    }
    public double getPricePerNight() { return pricePerNight; }
}

class Customer extends Room {
    private final String customerName, customerEmail, contactNumber;

    public Customer(int id, String hName, String addr, String phone, String email,
                    String roomNo, String rType, double price,
                    String customerName, String customerEmail, String contactNumber)
            throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price);
        if (!customerEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new HotelException("Invalid customer email");
        this.customerName = customerName; this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }
}

class Booking extends Customer {
    private final String bookingDate, checkInDate, checkOutDate;

    public Booking(int id, String hName, String addr, String phone, String email,
                   String roomNo, String rType, double price,
                   String custName, String custEmail, String contact,
                   String bookingDate, String checkInDate, String checkOutDate)
            throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price, custName, custEmail, contact);
        if (bookingDate.isEmpty() || checkInDate.isEmpty() || checkOutDate.isEmpty())
            throw new HotelException("Dates cannot be empty");
        this.bookingDate = bookingDate; this.checkInDate = checkInDate; this.checkOutDate = checkOutDate;
    }
}

class Service extends Booking {
    private final String serviceName;
    private final double serviceCost;

    public Service(int id, String hName, String addr, String phone, String email,
                   String roomNo, String rType, double price,
                   String custName, String custEmail, String contact,
                   String bDate, String ciDate, String coDate,
                   String serviceName, double serviceCost) throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price,
                custName, custEmail, contact, bDate, ciDate, coDate);
        if (serviceCost <= 0) throw new HotelException("Service cost > 0");
        this.serviceName = serviceName; this.serviceCost = serviceCost;
    }
    public double getServiceCost() { return serviceCost; }
}

class Payment extends Service {
    private final String paymentMethod, paymentDate;

    public Payment(int id, String hName, String addr, String phone, String email,
                   String roomNo, String rType, double price,
                   String custName, String custEmail, String contact,
                   String bDate, String ciDate, String coDate,
                   String servName, double servCost,
                   String paymentMethod, String paymentDate) throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price,
                custName, custEmail, contact, bDate, ciDate, coDate, servName, servCost);
        if (paymentMethod.isEmpty() || paymentDate.isEmpty())
            throw new HotelException("Payment details required");
        this.paymentMethod = paymentMethod; this.paymentDate = paymentDate;
    }
}

class Bill extends Payment {
    private final double roomCharge, serviceCharge;

    public Bill(int id, String hName, String addr, String phone, String email,
                String roomNo, String rType, double price,
                String custName, String custEmail, String contact,
                String bDate, String ciDate, String coDate,
                String servName, double servCost,
                String payMethod, String payDate,
                double roomCharge, double serviceCharge) throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price,
                custName, custEmail, contact, bDate, ciDate, coDate, servName, servCost,
                payMethod, payDate);
        if (roomCharge <= 0 || serviceCharge <= 0)
            throw new HotelException("Charges must be > 0");
        this.roomCharge = roomCharge; this.serviceCharge = serviceCharge;
    }
    public double getRoomCharge() { return roomCharge; }
    public double getServiceCharge() { return serviceCharge; }
}

class Feedback extends Bill {
    private final int rating;
    private final String comments;

    public Feedback(int id, String hName, String addr, String phone, String email,
                    String roomNo, String rType, double price,
                    String custName, String custEmail, String contact,
                    String bDate, String ciDate, String coDate,
                    String servName, double servCost,
                    String payMethod, String payDate,
                    double rCharge, double sCharge,
                    int rating, String comments) throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price,
                custName, custEmail, contact, bDate, ciDate, coDate,
                servName, servCost, payMethod, payDate, rCharge, sCharge);
        if (rating < 1 || rating > 5) throw new HotelException("Rating must be 1–5");
        this.rating = rating; this.comments = comments;
    }
}

final class ReservationRecord extends Feedback {
    public ReservationRecord(int id, String hName, String addr, String phone, String email,
                             String roomNo, String rType, double price,
                             String custName, String custEmail, String contact,
                             String bDate, String ciDate, String coDate,
                             String servName, double servCost,
                             String payMethod, String payDate,
                             double rCharge, double sCharge,
                             int rating, String comments) throws HotelException {
        super(id, hName, addr, phone, email, roomNo, rType, price,
                custName, custEmail, contact, bDate, ciDate, coDate,
                servName, servCost, payMethod, payDate, rCharge, sCharge, rating, comments);
    }

    public double generateBill() {
        return getRoomCharge() + getServiceCharge();
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "      HOTEL RESERVATION SYSTEM            ");
        System.out.println("MC26359" + "Customer       : MUGANWA");
        System.out.println("MC26359" + "Room           : " + "Deluxe Suite");
        System.out.println("MC26359" + "Room Charge    : " + getRoomCharge() + " RWF");
        System.out.println("MC26359" + "Service Charge : " + getServiceCharge() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL BILL     : " + generateBill() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q4 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Hotel Bill...");
            sc.nextLine();

            ReservationRecord record = new ReservationRecord(
                    1,
                    "Marriott Kigali", "KN 3 Ave", "0781234567", "info@marriott.rw",
                    "501", "Deluxe Suite", 250000,
                    "MUGANWA", "muganwa@gmail.com", "0780000000",
                    "22/11/2025", "23/11/2025", "26/11/2025",
                    "Spa & Dinner", 120000,
                    "Mobile Money", "22/11/2025",
                    750000, 120000,
                    5, "Excellent service!"
            );

            record.displayAll();

        } catch (HotelException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}