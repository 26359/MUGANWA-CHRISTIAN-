package MC26359q1;

import java.util.Date;
import java.util.Scanner;

class HospitalDataException extends Exception {
    public HospitalDataException(String msg) {
        super(msg);
    }
}

// 1. Entity
class Entity {
    private final int id;
    private final Date createdDate;
    private final Date updatedDate;

    public Entity(int id) throws HospitalDataException {
        if (id <= 0) throw new HospitalDataException("ID must be > 0");
        this.id = id;
        this.createdDate = new Date();
        this.updatedDate = new Date();
    }

    public int getId() { return id; }
    public Date getCreatedDate() { return createdDate; }
    public Date getUpdatedDate() { return updatedDate; }
}

// 2. Hospital → Entity
class Hospital extends Entity {

    public Hospital(int id, String hospitalName, String address, String phoneNumber, String email)
            throws HospitalDataException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new HospitalDataException("Phone must be exactly 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new HospitalDataException("Invalid email format");
    }
}

// 3. Department → Hospital
class Department extends Hospital {

    public Department(int id, String hName, String addr, String phone, String email,
                      String departmentName, String departmentCode) throws HospitalDataException {
        super(id, hName, addr, phone, email);
        if (departmentCode.length() < 3 || !departmentCode.matches("[A-Za-z0-9]+"))
            throw new HospitalDataException("Department code must be ≥3 alphanumeric characters");
    }
}

// 4. Doctor → Department
class Doctor extends Department {

    public Doctor(int id, String hName, String addr, String hPhone, String hEmail,
                  String depName, String depCode,
                  String doctorName, String specialization, String doctorEmail, String phone)
            throws HospitalDataException {
        super(id, hName, addr, hPhone, hEmail, depName, depCode);
        if (specialization == null || specialization.isEmpty())
            throw new HospitalDataException("Specialization cannot be empty");
        if (!doctorEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new HospitalDataException("Invalid doctor email");
        if (!phone.matches("\\d{10}"))
            throw new HospitalDataException("Doctor phone must be 10 digits");
    }
}

// 5. Nurse → Department
class Nurse extends Department {

    public Nurse(int id, String hName, String addr, String hPhone, String hEmail,
                 String depName, String depCode,
                 String nurseName, String shift, int yearsOfExperience)
            throws HospitalDataException {
        super(id, hName, addr, hPhone, hEmail, depName, depCode);
        if (!shift.equals("Day") && !shift.equals("Night"))
            throw new HospitalDataException("Shift must be Day or Night");
        if (yearsOfExperience < 0)
            throw new HospitalDataException("Years of experience ≥ 0");
    }
}

// 6. Patient → Entity
class Patient extends Entity {

    public Patient(int id, String patientName, int age, String gender, String contactNumber)
            throws HospitalDataException {
        super(id);
        if (age <= 0) throw new HospitalDataException("Age must be > 0");
        if (!gender.matches("Male|Female|Other"))
            throw new HospitalDataException("Gender must be Male/Female/Other");
    }
}

// 7. Admission → Patient
class Admission extends Patient {
    private final double roomCharges;

    public Admission(int id, String pName, int age, String gender, String contact,
                     String admissionDate, String roomNumber, double roomCharges)
            throws HospitalDataException {
        super(id, pName, age, gender, contact);
        if (admissionDate == null || admissionDate.isEmpty())
            throw new HospitalDataException("Admission date cannot be empty");
        if (roomCharges <= 0) throw new HospitalDataException("Room charges must be > 0");
        this.roomCharges = roomCharges;
    }

    public double getRoomCharges() { return roomCharges; }
}

// 8. Treatment → Admission
class Treatment extends Admission {
    private final double treatmentCost;

    public Treatment(int id, String pName, int age, String gender, String contact,
                     String admDate, String room, double rCharges,
                     String diagnosis, String treatmentGiven, double treatmentCost)
            throws HospitalDataException {
        super(id, pName, age, gender, contact, admDate, room, rCharges);
        if (diagnosis.isEmpty() || treatmentGiven.isEmpty())
            throw new HospitalDataException("Diagnosis/Treatment cannot be empty");
        if (treatmentCost <= 0) throw new HospitalDataException("Treatment cost must be > 0");
        this.treatmentCost = treatmentCost;
    }

    public double getTreatmentCost() { return treatmentCost; }
}

// 9. Bill → Treatment
class Bill extends Treatment {
    private final double doctorFee, medicineCost;

    public Bill(int id, String pName, int age, String gender, String contact,
                String admDate, String room, double rCharges,
                String diagnosis, String treatmentGiven, double tCost,
                double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, pName, age, gender, contact, admDate, room, rCharges,
                diagnosis, treatmentGiven, tCost);
        if (doctorFee <= 0 || medicineCost <= 0)
            throw new HospitalDataException("Doctor fee & medicine cost must be > 0");
        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
    }

    public double getDoctorFee() { return doctorFee; }
    public double getMedicineCost() { return medicineCost; }
}

// 10. HospitalRecord (final) → Bill
final class HospitalRecord extends Bill {
    public HospitalRecord(int id, String pName, int age, String gender, String contact,
                          String admDate, String room, double rCharges,
                          String diagnosis, String treatmentGiven, double tCost,
                          double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, pName, age, gender, contact, admDate, room, rCharges,
                diagnosis, treatmentGiven, tCost, doctorFee, medicineCost);
    }

    public double generateBill() {
        return getRoomCharges() + getTreatmentCost() + getDoctorFee() + getMedicineCost();
    }

    public void displayAll() {
        System.out.println("MC26359" + "=====================================");
        System.out.println("MC26359" + "       HOSPITAL MANAGEMENT SYSTEM      ");
        System.out.println("MC26359" + "Patient: " + "MUGANWA" + " | Age: 22 | Gender: Male");
        System.out.println("MC26359" + "Room Charges : " + getRoomCharges() + " RWF");
        System.out.println("MC26359" + "Treatment Cost: " + getTreatmentCost() + " RWF");
        System.out.println("MC26359" + "Doctor Fee   : " + getDoctorFee() + " RWF");
        System.out.println("MC26359" + "Medicine Cost: " + getMedicineCost() + " RWF");
        System.out.println("MC26359" + "-------------------------------------");
        System.out.println("MC26359" + "TOTAL BILL   : " + generateBill() + " RWF");
        System.out.println("MC26359" + "=====================================");
    }
}

public class q1 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Enter any key to generate bill...");
            sc.nextLine();

            HospitalRecord record = new HospitalRecord(
                    1,
                    "MUGANWA", 22, "Male", "0781234567",
                    "22/11/2025", "VIP-101", 150000,
                    "Heart Disease", "Surgery", 500000,
                    200000, 80000
            );

            record.displayAll();

        } catch (HospitalDataException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}