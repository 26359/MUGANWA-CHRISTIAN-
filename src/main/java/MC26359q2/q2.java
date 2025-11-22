package MC26359q2;

import java.util.Date;
import java.util.Scanner;

class SchoolDataException extends Exception {
    public SchoolDataException(String msg) {
        super(msg);
    }
}

class Entity {
    private final int id;
    private final Date createdDate = new Date();

    public Entity(int id) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be > 0");
        this.id = id;
    }
    public int getId() { return id; }
}

class School extends Entity {
    private final String schoolName, address, phoneNumber, email;

    public School(int id, String schoolName, String address, String phoneNumber, String email)
            throws SchoolDataException {
        super(id);
        if (!phoneNumber.matches("\\d{10}"))
            throw new SchoolDataException("Phone must be 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new SchoolDataException("Invalid email");
        this.schoolName = schoolName; this.address = address;
        this.phoneNumber = phoneNumber; this.email = email;
    }
}

class Department extends School {
    private final String departmentName, departmentCode;

    public Department(int id, String sName, String addr, String phone, String email,
                      String departmentName, String departmentCode) throws SchoolDataException {
        super(id, sName, addr, phone, email);
        if (departmentCode.length() < 3 || !departmentCode.matches("[A-Za-z0-9]+"))
            throw new SchoolDataException("Department code ≥ 3 alphanumeric chars");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
}

class Teacher extends Department {
    private final String teacherName, subject, teacherEmail, phone;

    public Teacher(int id, String sName, String addr, String sPhone, String sEmail,
                   String depName, String depCode,
                   String teacherName, String subject, String teacherEmail, String phone)
            throws SchoolDataException {
        super(id, sName, addr, sPhone, sEmail, depName, depCode);
        if (subject == null || subject.isEmpty())
            throw new SchoolDataException("Subject cannot be empty");
        if (!teacherEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new SchoolDataException("Invalid teacher email");
        if (!phone.matches("\\d{10}"))
            throw new SchoolDataException("Teacher phone must be 10 digits");
        this.teacherName = teacherName; this.subject = subject;
        this.teacherEmail = teacherEmail; this.phone = phone;
    }
}

class Student extends Entity {
    private final String studentName, grade, contactNumber;
    private final int rollNumber;

    public Student(int id, String studentName, int rollNumber, String grade, String contactNumber)
            throws SchoolDataException {
        super(id);
        if (rollNumber <= 0) throw new SchoolDataException("Roll number > 0");
        if (grade == null || grade.isEmpty()) throw new SchoolDataException("Grade cannot be empty");
        this.studentName = studentName; this.rollNumber = rollNumber;
        this.grade = grade; this.contactNumber = contactNumber;
    }
}

class Course extends Student {
    private final String courseName, courseCode;
    private final int creditHours;

    public Course(int id, String stName, int roll, String grade, String contact,
                  String courseName, String courseCode, int creditHours)
            throws SchoolDataException {
        super(id, stName, roll, grade, contact);
        if (creditHours <= 0) throw new SchoolDataException("Credit hours > 0");
        this.courseName = courseName; this.courseCode = courseCode;
        this.creditHours = creditHours;
    }
}

class Exam extends Course {
    private final String examName, examDate;
    private final int maxMarks;

    public Exam(int id, String stName, int roll, String grade, String contact,
                String cName, String cCode, int credits,
                String examName, String examDate, int maxMarks)
            throws SchoolDataException {
        super(id, stName, roll, grade, contact, cName, cCode, credits);
        if (maxMarks <= 0) throw new SchoolDataException("Max marks > 0");
        if (examDate == null || examDate.isEmpty()) throw new SchoolDataException("Exam date required");
        this.examName = examName; this.examDate = examDate; this.maxMarks = maxMarks;
    }
    public int getMaxMarks() { return maxMarks; }
}

class Result extends Exam {
    private final int obtainedMarks;
    private final String remarks;

    public Result(int id, String stName, int roll, String grade, String contact,
                  String cName, String cCode, int credits,
                  String eName, String eDate, int maxMarks,
                  int obtainedMarks, String remarks) throws SchoolDataException {
        super(id, stName, roll, grade, contact, cName, cCode, credits, eName, eDate, maxMarks);
        if (obtainedMarks < 0) throw new SchoolDataException("Obtained marks ≥ 0");
        if (remarks == null || remarks.isEmpty()) throw new SchoolDataException("Remarks required");
        this.obtainedMarks = obtainedMarks; this.remarks = remarks;
    }
    public int getObtainedMarks() { return obtainedMarks; }
}

class Fee extends Result {
    private final double tuitionFee, examFee;

    public Fee(int id, String stName, int roll, String grade, String contact,
               String cName, String cCode, int credits,
               String eName, String eDate, int maxMarks,
               int obtMarks, String remarks,
               double tuitionFee, double examFee) throws SchoolDataException {
        super(id, stName, roll, grade, contact, cName, cCode, credits,
                eName, eDate, maxMarks, obtMarks, remarks);
        if (tuitionFee <= 0 || examFee <= 0) throw new SchoolDataException("Fees must be > 0");
        this.tuitionFee = tuitionFee; this.examFee = examFee;
    }
    public double getTuitionFee() { return tuitionFee; }
    public double getExamFee() { return examFee; }
}

final class StudentRecord extends Fee {
    public StudentRecord(int id, String stName, int roll, String grade, String contact,
                         String cName, String cCode, int credits,
                         String eName, String eDate, int maxMarks,
                         int obtMarks, String remarks,
                         double tuitionFee, double examFee) throws SchoolDataException {
        super(id, stName, roll, grade, contact, cName, cCode, credits,
                eName, eDate, maxMarks, obtMarks, remarks, tuitionFee, examFee);
    }

    public double calculateAverageMarks() {
        return (getObtainedMarks() * 100.0) / getMaxMarks();
    }

    public void displayAll() {
        System.out.println("MC26359" + "========================================");
        System.out.println("MC26359" + "       SCHOOL MANAGEMENT SYSTEM         ");
        System.out.println("MC26359" + "Student     : MUGANWA");
        System.out.println("MC26359" + "Roll Number : 26359");
        System.out.println("MC26359" + "Course      : Java Programming");
        System.out.println("MC26359" + "Obtained    : " + getObtainedMarks() + "/" + getMaxMarks());
        System.out.println("MC26359" + "Average %   : " + String.format("%.2f", calculateAverageMarks()) + "%");
        System.out.println("MC26359" + "Tuition Fee : " + getTuitionFee() + " RWF");
        System.out.println("MC26359" + "Exam Fee    : " + getExamFee() + " RWF");
        System.out.println("MC26359" + "Total Fee   : " + (getTuitionFee() + getExamFee()) + " RWF");
        System.out.println("MC26359" + "========================================");
    }
}

public class q2 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("MC26359" + "Press Enter to generate Student Record...");
            sc.nextLine();

            StudentRecord record = new StudentRecord(
                    1,
                    "MUGANWA", 26359, "A", "0781234567",
                    "OOP", "CS301", 4,
                    "Final Exam", "22/11/2025", 100,
                    96, "Excellent",
                    450000, 50000
            );

            record.displayAll();

        } catch (SchoolDataException e) {
            System.out.println("MC26359" + "ERROR: " + e.getMessage());
        }
    }
}