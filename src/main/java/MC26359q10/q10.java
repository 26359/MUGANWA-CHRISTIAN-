package MC26359q10;

import java.util.Date;
import java.util.Scanner;

class ShoppingException extends Exception {
    public ShoppingException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws ShoppingException {
        if (id <= 0) throw new ShoppingException("ID must be > 0");
        this.id = id;
    }
}

class Store extends Entity {
    private final String storeName, address, email;

    public Store(int id, String storeName, String address, String email) throws ShoppingException {
        super(id);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new ShoppingException("Invalid store email");
        this.storeName = storeName;
        this.address = address;
        this.email = email;
    }
}

class Category extends Store {
    private final String categoryName, categoryCode;

    public Category(int id, String sName, String addr, String email,
                    String categoryName, String categoryCode) throws ShoppingException {
        super(id, sName, addr, email);
        if (categoryCode.length() < 3 || !categoryCode.matches("[A-Za-z0-9]+"))
            throw new ShoppingException("Category code ≥ 3 alphanumeric chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }
}

class Product extends Category {
    private final String productName, productCode;
    private final double price;

    public Product(int id, String sName, String addr, String email,
                   String catName, String catCode,
                   String productName, String productCode, double price) throws ShoppingException {
        super(id, sName, addr, email, catName, catCode);
        if (price <= 0) throw new ShoppingException("Product price > 0");
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }
    public double getPrice() { return price; }
}

class Customer extends Product {
    private final String customerName, contactNumber, address;

    public Customer(int id, String sName, String sAddr, String email,
                    String catName, String catCode,
                    String pName, String pCode, double price,
                    String customerName, String contactNumber, String address) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price);
        if (customerName.isEmpty() || contactNumber.isEmpty() || address.isEmpty())
            throw new ShoppingException("Customer details cannot be empty");
        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.address = address;
    }
}

class Order extends Customer {
    private final String orderDate, orderId;

    public Order(int id, String sName, String sAddr, String email,
                 String catName, String catCode,
                 String pName, String pCode, double price,
                 String custName, String contact, String addr,
                 String orderDate, String orderId) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price,
                custName, contact, addr);
        if (orderDate.isEmpty() || orderId.isEmpty())
            throw new ShoppingException("Order date & ID required");
        this.orderDate = orderDate;
        this.orderId = orderId;
    }
}

class Payment extends Order {
    private final String paymentMethod, paymentStatus;

    public Payment(int id, String sName, String sAddr, String email,
                   String catName, String catCode,
                   String pName, String pCode, double price,
                   String custName, String contact, String addr,
                   String oDate, String oId,
                   String paymentMethod, String paymentStatus) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price,
                custName, contact, addr, oDate, oId);
        if (paymentMethod.isEmpty() || paymentStatus.isEmpty())
            throw new ShoppingException("Payment details required");
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }
}

class Shipping extends Payment {
    private final String shippingAddress;
    private final double shippingCost;

    public Shipping(int id, String sName, String sAddr, String email,
                    String catName, String catCode,
                    String pName, String pCode, double price,
                    String custName, String contact, String addr,
                    String oDate, String oId,
                    String payMethod, String payStatus,
                    String shippingAddress, double shippingCost) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price,
                custName, contact, addr, oDate, oId, payMethod, payStatus);
        if (shippingCost < 0) throw new ShoppingException("Shipping cost ≥ 0");
        this.shippingAddress = shippingAddress;
        this.shippingCost = shippingCost;
    }
    public double getShippingCost() { return shippingCost; }
}

class Invoice extends Shipping {
    private final double totalAmount;

    public Invoice(int id, String sName, String sAddr, String email,
                   String catName, String catCode,
                   String pName, String pCode, double price,
                   String custName, String contact, String addr,
                   String oDate, String oId,
                   String payMethod, String payStatus,
                   String shipAddr, double shipCost,
                   double totalAmount) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price,
                custName, contact, addr, oDate, oId, payMethod, payStatus, shipAddr, shipCost);
        if (totalAmount <= 0) throw new ShoppingException("Total amount > 0");
        this.totalAmount = totalAmount;
    }
}

final class OrderRecord extends Invoice {
    public OrderRecord(int id, String sName, String sAddr, String email,
                       String catName, String catCode,
                       String pName, String pCode, double price,
                       String custName, String contact, String addr,
                       String oDate, String oId,
                       String payMethod, String payStatus,
                       String shipAddr, double shipCost,
                       double totalAmount) throws ShoppingException {
        super(id, sName, sAddr, email, catName, catCode, pName, pCode, price,
                custName, contact, addr, oDate, oId, payMethod, payStatus, shipAddr, shipCost, totalAmount);
    }

    public double calculateTotalAmount() {
        return getPrice() + getShippingCost();
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "      ONLINE SHOPPING SYSTEM              ");
        System.out.println("MC26359" + "Customer       : MUGANWA");
        System.out.println("MC26359" + "Product        : MacBook Pro 2025");
        System.out.println("MC26359" + "Price          : " + getPrice() + " RWF");
        System.out.println("MC26359" + "Shipping Cost  : " + getShippingCost() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL AMOUNT   : " + calculateTotalAmount() + " RWF");
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "ORDER SUCCESSFUL! THANK YOU FOR SHOPPING!");
    }
}

public class q10 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Final Invoice...");
            sc.nextLine();

            OrderRecord record = new OrderRecord(
                    1,
                    "TechShop Rwanda", "Kigali", "sales@techshop.rw",
                    "Electronics", "ELC",
                    "MacBook Pro 2025", "MBP2025", 2500000,
                    "MUGANWA", "0780000000", "KK 500 St, Kigali",
                    "22/11/2025", "ORD20251122",
                    "Mobile Money", "Paid",
                    "KK 500 St, Kigali", 15000,
                    2515000
            );

            record.displayAll();

        } catch (ShoppingException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}