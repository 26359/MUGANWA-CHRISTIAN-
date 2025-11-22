package MC26359q9;

import java.util.Date;
import java.util.Scanner;

class AirlineException extends Exception {
    public AirlineException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws AirlineException {
        if (id <= 0) throw new AirlineException("ID must be > 0");
        this.id = id;
    }
}

class Airline extends Entity {
    private final String airlineName, address, contactEmail;

    public Airline(int id, String airlineName, String address, String contactEmail)
            throws AirlineException {
        super(id);
        if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new AirlineException("Invalid airline email");
        this.airlineName = airlineName;
        this.address = address;
        this.contactEmail = contactEmail;
    }
}

class Flight extends Airline {
    private final String flightNumber, destination, departureTime;

    public Flight(int id, String airName, String addr, String email,
                  String flightNumber, String destination, String departureTime)
            throws AirlineException {
        super(id, airName, addr, email);
        if (flightNumber.isEmpty() || destination.isEmpty() || departureTime.isEmpty())
            throw new AirlineException("Flight details cannot be empty");
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }
}

class Passenger extends Flight {
    private final String passengerName, passportNumber, nationality;

    public Passenger(int id, String airName, String addr, String email,
                     String fNo, String dest, String depTime,
                     String passengerName, String passportNumber, String nationality)
            throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime);
        if (passportNumber.isEmpty())
            throw new AirlineException("Passport number cannot be empty");
        this.passengerName = passengerName;
        this.passportNumber = passportNumber;
        this.nationality = nationality;
    }
}

class Seat extends Passenger {
    private final String seatNumber, seatType;

    public Seat(int id, String airName, String addr, String email,
                String fNo, String dest, String depTime,
                String pName, String passNo, String nat,
                String seatNumber, String seatType) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat);
        if (!seatType.equals("Economy") && !seatType.equals("Business"))
            throw new AirlineException("Seat type must be Economy or Business");
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }
}

class Ticket extends Seat {
    private final String ticketNumber;
    private final double price;

    public Ticket(int id, String airName, String addr, String email,
                  String fNo, String dest, String depTime,
                  String pName, String passNo, String nat,
                  String seatNo, String seatType,
                  String ticketNumber, double price) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat, seatNo, seatType);
        if (price <= 0) throw new AirlineException("Ticket price > 0");
        this.ticketNumber = ticketNumber;
        this.price = price;
    }
    public double getPrice() { return price; }
}

class Baggage extends Ticket {
    private final double baggageWeight, baggageFee;

    public Baggage(int id, String airName, String addr, String email,
                   String fNo, String dest, String depTime,
                   String pName, String passNo, String nat,
                   String seatNo, String seatType,
                   String tNo, double price,
                   double baggageWeight, double baggageFee) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat, seatNo, seatType, tNo, price);
        if (baggageWeight < 0) throw new AirlineException("Baggage weight ≥ 0");
        this.baggageWeight = baggageWeight;
        this.baggageFee = baggageFee;
    }
    public double getBaggageFee() { return baggageFee; }
}

class Payment extends Baggage {
    private final String paymentDate, paymentMode;

    public Payment(int id, String airName, String addr, String email,
                   String fNo, String dest, String depTime,
                   String pName, String passNo, String nat,
                   String seatNo, String seatType,
                   String tNo, double price,
                   double bagWeight, double bagFee,
                   String paymentDate, String paymentMode) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat, seatNo, seatType,
                tNo, price, bagWeight, bagFee);
        if (paymentDate.isEmpty() || paymentMode.isEmpty())
            throw new AirlineException("Payment details required");
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }
}

class Invoice extends Payment {
    private final double totalFare;

    public Invoice(int id, String airName, String addr, String email,
                   String fNo, String dest, String depTime,
                   String pName, String passNo, String nat,
                   String seatNo, String seatType,
                   String tNo, double price,
                   double bagWeight, double bagFee,
                   String payDate, String payMode,
                   double totalFare) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat, seatNo, seatType,
                tNo, price, bagWeight, bagFee, payDate, payMode);
        if (totalFare <= 0) throw new AirlineException("Total fare > 0");
        this.totalFare = totalFare;
    }
}

final class TicketRecord extends Invoice {
    public TicketRecord(int id, String airName, String addr, String email,
                        String fNo, String dest, String depTime,
                        String pName, String passNo, String nat,
                        String seatNo, String seatType,
                        String tNo, double price,
                        double bagWeight, double bagFee,
                        String payDate, String payMode,
                        double totalFare) throws AirlineException {
        super(id, airName, addr, email, fNo, dest, depTime, pName, passNo, nat, seatNo, seatType,
                tNo, price, bagWeight, bagFee, payDate, payMode, totalFare);
    }

    public double generateInvoice() {
        return getPrice() + getBaggageFee();
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "       AIRLINE TICKETING SYSTEM           ");
        System.out.println("MC26359" + "Passenger      : MUGANWA");
        System.out.println("MC26359" + "Flight         : RW401 → Dubai");
        System.out.println("MC26359" + "Seat           : 12A Business");
        System.out.println("MC26359" + "Ticket Price   : " + getPrice() + " RWF");
        System.out.println("MC26359" + "Baggage Fee    : " + getBaggageFee() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL FARE     : " + generateInvoice() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q9 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Airline Invoice...");
            sc.nextLine();

            TicketRecord record = new TicketRecord(
                    1,
                    "RwandAir", "Kigali International Airport", "info@rwandair.com",
                    "RW401", "Dubai", "22/11/2025 22:00",
                    "MUGANWA", "PA1234567", "Rwandan",
                    "12A", "Business",
                    "TKT20251122", 2500000,
                    28.5, 150000,
                    "22/11/2025", "Mobile Money",
                    2650000
            );

            record.displayAll();

        } catch (AirlineException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}