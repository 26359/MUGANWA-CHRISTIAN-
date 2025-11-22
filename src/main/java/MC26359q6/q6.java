package MC26359q6;

import java.util.Date;
import java.util.Scanner;

class BankException extends Exception {
    public BankException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws BankException {
        if (id <= 0) throw new BankException("ID must be > 0");
        this.id = id;
    }
    public int getId() { return id; }
}

class Bank extends Entity {
    private final String bankName, branchCode, address;

    public Bank(int id, String bankName, String branchCode, String address) throws BankException {
        super(id);
        if (branchCode.length() < 3 || !branchCode.matches("[A-Za-z0-9]+"))
            throw new BankException("Branch code ≥ 3 alphanumeric chars");
        this.bankName = bankName;
        this.branchCode = branchCode;
        this.address = address;
    }
}

class Account extends Bank {
    private final String accountNumber, accountType;
    private final double balance;

    public Account(int id, String bName, String bCode, String addr,
                   String accountNumber, String accountType, double balance) throws BankException {
        super(id, bName, bCode, addr);
        if (balance < 0) throw new BankException("Balance ≥ 0");
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }
    public double getBalance() { return balance; }
}

class Customer extends Account {
    private final String customerName, email, phoneNumber;

    public Customer(int id, String bName, String bCode, String addr,
                    String accNo, String accType, double bal,
                    String customerName, String email, String phoneNumber) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new BankException("Invalid email");
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}

class Transaction extends Customer {
    private final String transactionId, transactionType;
    private final double amount;

    public Transaction(int id, String bName, String bCode, String addr,
                       String accNo, String accType, double bal,
                       String custName, String email, String phone,
                       String transactionId, String transactionType, double amount) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone);
        if (amount <= 0) throw new BankException("Amount > 0");
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
    }
}

class Deposit extends Transaction {
    private final double depositAmount;
    private final String depositDate;

    public Deposit(int id, String bName, String bCode, String addr,
                   String accNo, String accType, double bal,
                   String custName, String email, String phone,
                   String transId, String transType, double amount,
                   double depositAmount, String depositDate) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone,
                transId, transType, amount);
        if (depositAmount <= 0) throw new BankException("Deposit amount > 0");
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
    }
}

class Withdrawal extends Deposit {
    private final double withdrawalAmount;
    private final String withdrawalDate;

    public Withdrawal(int id, String bName, String bCode, String addr,
                      String accNo, String accType, double bal,
                      String custName, String email, String phone,
                      String transId, String transType, double amount,
                      double depAmt, String depDate,
                      double withdrawalAmount, String withdrawalDate) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone,
                transId, transType, amount, depAmt, depDate);
        if (withdrawalAmount <= 0) throw new BankException("Withdrawal amount > 0");
        this.withdrawalAmount = withdrawalAmount;
        this.withdrawalDate = withdrawalDate;
    }
}

class Loan extends Withdrawal {
    private final double loanAmount, interestRate;
    private final int duration;

    public Loan(int id, String bName, String bCode, String addr,
                String accNo, String accType, double bal,
                String custName, String email, String phone,
                String transId, String transType, double amount,
                double depAmt, String depDate,
                double withAmt, String withDate,
                double loanAmount, double interestRate, int duration) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone,
                transId, transType, amount, depAmt, depDate, withAmt, withDate);
        if (loanAmount <= 0 || interestRate <= 0 || duration <= 0)
            throw new BankException("Loan details must be > 0");
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }
    public double getLoanAmount() { return loanAmount; }
    public double getInterestRate() { return interestRate; }
    public int getDuration() { return duration; }
}

class Payment extends Loan {
    private final double paymentAmount;
    private final String paymentDate;

    public Payment(int id, String bName, String bCode, String addr,
                   String accNo, String accType, double bal,
                   String custName, String email, String phone,
                   String transId, String transType, double amount,
                   double depAmt, String depDate,
                   double withAmt, String withDate,
                   double loanAmt, double rate, int dur,
                   double paymentAmount, String paymentDate) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone,
                transId, transType, amount, depAmt, depDate, withAmt, withDate,
                loanAmt, rate, dur);
        if (paymentAmount <= 0) throw new BankException("Payment amount > 0");
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }
}

final class AccountRecord extends Payment {
    public AccountRecord(int id, String bName, String bCode, String addr,
                         String accNo, String accType, double bal,
                         String custName, String email, String phone,
                         String transId, String transType, double amount,
                         double depAmt, String depDate,
                         double withAmt, String withDate,
                         double loanAmt, double rate, int dur,
                         double paymentAmt, String payDate) throws BankException {
        super(id, bName, bCode, addr, accNo, accType, bal, custName, email, phone,
                transId, transType, amount, depAmt, depDate, withAmt, withDate,
                loanAmt, rate, dur, paymentAmt, payDate);
    }

    public double calculateInterest() {
        return (getLoanAmount() * getInterestRate() * getDuration()) / 100;
    }

    public void displayAll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "           BANKING SYSTEM                 ");
        System.out.println("MC26359" + "Customer       : MUGANWA");
        System.out.println("MC26359" + "Account        : " + "0012345678");
        System.out.println("MC26359" + "Loan Amount    : " + getLoanAmount() + " RWF");
        System.out.println("MC26359" + "Interest Rate  : " + getInterestRate() + "%");
        System.out.println("MC26359" + "Duration       : " + getDuration() + " months");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "TOTAL INTEREST : " + calculateInterest() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q6 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to calculate Loan Interest...");
            sc.nextLine();

            AccountRecord record = new AccountRecord(
                    1,
                    "Bank of Kigali", "BOK001", "KN 2 St",
                    "0012345678", "Savings", 5000000,
                    "MUGANWA", "muganwa@gmail.com", "0781234567",
                    "TXN20251122", "Loan", 10000000,
                    2000000, "22/11/2025",
                    1000000, "22/11/2025",
                    10000000, 12.5, 24,
                    416667, "22/11/2025"
            );

            record.displayAll();

        } catch (BankException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}