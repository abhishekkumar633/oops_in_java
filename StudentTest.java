import java.util.Scanner;

// Interface Department
interface Department {
    String depName = null;          
    String depHead = null;

    void getDepartmentData();
    void printDepartmentData();
}

// Hostel class
class Hostel {
    String hostelName;
    String hostelLocation;
    int noOfRooms;

    public void getHostelData(Scanner sc) {
        System.out.print("Enter hostel name: ");
        hostelName = sc.nextLine();
        System.out.print("Enter hostel location: ");
        hostelLocation = sc.nextLine();
        System.out.print("Enter number of rooms: ");
        noOfRooms = sc.nextInt();
        sc.nextLine(); // consume newline
    }

    public void printHostelData() {
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Hostel Location: " + hostelLocation);
        System.out.println("Number of Rooms: " + noOfRooms);
    }
}

// Student class
class Student extends Hostel implements Department {
    String depName;
    String depHead;
    String studentName;
    String regNo;
    String electiveSubject;
    double avgMarks;

    Scanner sc = new Scanner(System.in);

    // Implementing Department methods
    public void getDepartmentData() {
        System.out.print("Enter department name: ");
        depName = sc.nextLine();
        System.out.print("Enter department head: ");
        depHead = sc.nextLine();
    }

    public void printDepartmentData() {
        System.out.println("Department Name: " + depName);
        System.out.println("Department Head: " + depHead);
    }

    // Getting student data
    public void getStudentData() {
        System.out.print("Enter student name: ");
        studentName = sc.nextLine();
        System.out.print("Enter registration number: ");
        regNo = sc.nextLine();
        System.out.print("Enter elective subject: ");
        electiveSubject = sc.nextLine();
        System.out.print("Enter average marks: ");
        avgMarks = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    // Printing student data
    public void printStudentData() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Registration Number: " + regNo);
        System.out.println("Elective Subject: " + electiveSubject);
        System.out.println("Average Marks: " + avgMarks);
    }
}
public class StudentTest {
    public static void main(String[] args) {
        Student s = new Student();

        // Input all data
        s.getDepartmentData();
        s.getHostelData(new Scanner(System.in));
        s.getStudentData();

        System.out.println("\n--- Student Information ---");
        s.printStudentData();

        System.out.println("\n--- Hostel Information ---");
        s.printHostelData();

        System.out.println("\n--- Department Information ---");
        s.printDepartmentData();
    }
}
