package MC26359q3;

import java.util.Date;
import java.util.Scanner;

class PayrollException extends Exception {
    public PayrollException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws PayrollException {
        if (id <= 0) throw new PayrollException("ID must be > 0");
        this.id = id;
    }
    public int getId() { return id; }
}

class Company extends Entity {
    private final String companyName, address, phoneNumber, email;

    public Company(int id, String companyName, String address, String phoneNumber, String email)
            throws PayrollException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new PayrollException("Phone must be 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new PayrollException("Invalid email");
        this.companyName = companyName; this.address = address;
        this.phoneNumber = phoneNumber; this.email = email;
    }
}

class Department extends Company {
    private final String departmentName, departmentCode;

    public Department(int id, String cName, String addr, String phone, String email,
                      String departmentName, String departmentCode) throws PayrollException {
        super(id, cName, addr, phone, email);
        if (departmentCode.length() < 3 || !departmentCode.matches("[A-Za-z0-9]+"))
            throw new PayrollException("Department code ≥ 3 alphanumeric chars");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
}

class Manager extends Department {
    private final String managerName, managerEmail, phone;

    public Manager(int id, String cName, String addr, String cPhone, String cEmail,
                   String depName, String depCode,
                   String managerName, String managerEmail, String phone)
            throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode);
        if (managerName.isEmpty()) throw new PayrollException("Manager name required");
        if (!managerEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new PayrollException("Invalid manager email");
        if (!phone.matches("\\d{10}"))
            throw new PayrollException("Manager phone must be 10 digits");
        this.managerName = managerName; this.managerEmail = managerEmail; this.phone = phone;
    }
}

class Employee extends Manager {
    private final String employeeName, designation, contactNumber;
    private final int employeeId;

    public Employee(int id, String cName, String addr, String cPhone, String cEmail,
                    String depName, String depCode,
                    String mName, String mEmail, String mPhone,
                    String employeeName, int employeeId, String designation, String contactNumber)
            throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone);
        if (employeeId <= 0) throw new PayrollException("Employee ID > 0");
        if (!contactNumber.matches("\\d{10}"))
            throw new PayrollException("Employee contact must be 10 digits");
        this.employeeName = employeeName; this.employeeId = employeeId;
        this.designation = designation; this.contactNumber = contactNumber;
    }
}

class Attendance extends Employee {
    private final int totalDays, presentDays, leaveDays;

    public Attendance(int id, String cName, String addr, String cPhone, String cEmail,
                      String depName, String depCode,
                      String mName, String mEmail, String mPhone,
                      String eName, int eId, String desig, String contact,
                      int totalDays, int presentDays, int leaveDays) throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone,
                eName, eId, desig, contact);
        if (totalDays < 0 || presentDays < 0 || leaveDays < 0)
            throw new PayrollException("Days cannot be negative");
        if (presentDays > totalDays)
            throw new PayrollException("Present days cannot exceed total days");
        this.totalDays = totalDays; this.presentDays = presentDays; this.leaveDays = leaveDays;
    }
    public int getPresentDays() { return presentDays; }
}

class Allowance extends Attendance {
    private final double housingAllowance, transportAllowance;

    public Allowance(int id, String cName, String addr, String cPhone, String cEmail,
                     String depName, String depCode,
                     String mName, String mEmail, String mPhone,
                     String eName, int eId, String desig, String contact,
                     int tDays, int pDays, int lDays,
                     double housingAllowance, double transportAllowance) throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone,
                eName, eId, desig, contact, tDays, pDays, lDays);
        if (housingAllowance < 0 || transportAllowance < 0)
            throw new PayrollException("Allowances ≥ 0");
        this.housingAllowance = housingAllowance;
        this.transportAllowance = transportAllowance;
    }
    public double getTotalAllowance() { return housingAllowance + transportAllowance; }
}

class Deduction extends Allowance {
    private final double taxDeduction, loanDeduction;

    public Deduction(int id, String cName, String addr, String cPhone, String cEmail,
                     String depName, String depCode,
                     String mName, String mEmail, String mPhone,
                     String eName, int eId, String desig, String contact,
                     int tDays, int pDays, int lDays,
                     double hAllow, double tAllow,
                     double taxDeduction, double loanDeduction) throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone,
                eName, eId, desig, contact, tDays, pDays, lDays, hAllow, tAllow);
        if (taxDeduction < 0 || loanDeduction < 0)
            throw new PayrollException("Deductions ≥ 0");
        this.taxDeduction = taxDeduction; this.loanDeduction = loanDeduction;
    }
    public double getTotalDeduction() { return taxDeduction + loanDeduction; }
}

class Salary extends Deduction {
    private final double basicSalary;

    public Salary(int id, String cName, String addr, String cPhone, String cEmail,
                  String depName, String depCode,
                  String mName, String mEmail, String mPhone,
                  String eName, int eId, String desig, String contact,
                  int tDays, int pDays, int lDays,
                  double hAllow, double tAllow,
                  double tax, double loan,
                  double basicSalary) throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone,
                eName, eId, desig, contact, tDays, pDays, lDays, hAllow, tAllow, tax, loan);
        if (basicSalary <= 0) throw new PayrollException("Basic salary > 0");
        this.basicSalary = basicSalary;
    }
    public double getBasicSalary() { return basicSalary; }
}

final class PayrollRecord extends Salary {
    public PayrollRecord(int id, String cName, String addr, String cPhone, String cEmail,
                         String depName, String depCode,
                         String mName, String mEmail, String mPhone,
                         String eName, int eId, String desig, String contact,
                         int tDays, int pDays, int lDays,
                         double hAllow, double tAllow,
                         double tax, double loan,
                         double basicSalary) throws PayrollException {
        super(id, cName, addr, cPhone, cEmail, depName, depCode, mName, mEmail, mPhone,
                eName, eId, desig, contact, tDays, pDays, lDays, hAllow, tAllow, tax, loan, basicSalary);
    }

    public double calculateNetSalary() {
        return getBasicSalary() + getTotalAllowance() - getTotalDeduction();
    }

    public void displayPayroll() {
        System.out.println("MC26359" + "==========================================");
        System.out.println("MC26359" + "       EMPLOYEE PAYROLL SYSTEM            ");
        System.out.println("MC26359" + "Employee    : MUGANWA");
        System.out.println("MC26359" + "Employee ID : 26359");
        System.out.println("MC26359" + "Basic Salary    : " + getBasicSalary() + " RWF");
        System.out.println("MC26359" + "Allowances      : " + getTotalAllowance() + " RWF");
        System.out.println("MC26359" + "Deductions      : " + getTotalDeduction() + " RWF");
        System.out.println("MC26359" + "------------------------------------------");
        System.out.println("MC26359" + "NET SALARY      : " + calculateNetSalary() + " RWF");
        System.out.println("MC26359" + "==========================================");
    }
}

public class q3 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Payroll...");
            sc.nextLine();

            PayrollRecord record = new PayrollRecord(
                    1,
                    "Tech Rwanda Ltd", "Kacyiru", "0781234567", "hr@tech.rw",
                    "IT Department", "ITD",
                    "Jean Paul", "jp@tech.rw", "0788888888",
                    "MUGANWA", 26359, "Software Engineer", "0780000000",
                    30, 28, 2,
                    150000, 80000,
                    45000, 20000,
                    800000
            );

            record.displayPayroll();

        } catch (PayrollException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}