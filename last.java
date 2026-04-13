// Interface Department
interface Department {
    String depName = null;
    String depHead = null;

    void getDepartmentData();
    void printDepartmentData();
}

// Class Hostel
class Hostel {
    String hostelName;
    String hostelLocation;
    int noOfRooms;

    void getHostelData(String hostelName, String hostelLocation, int noOfRooms) {
        this.hostelName = hostelName;
        this.hostelLocation = hostelLocation;
        this.noOfRooms = noOfRooms;
    }

    void printHostelData() {
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Hostel Location: " + hostelLocation);
        System.out.println("Number of Rooms: " + noOfRooms);
    }
}

// Class Student extending Hostel and implementing Department
class Student extends Hostel implements Department {
    String studentName;
    String regNo;
    String electiveSubject;
    double avgMarks;
    String departmentName;
    String departmentHead;

    // Implementing Department methods
    public void getDepartmentData() {
        // For simplicity, setting static data (you can change this to Scanner input if needed)
        departmentName = "Computer Science";
        departmentHead = "Dr. Smith";
    }

    public void printDepartmentData() {
        System.out.println("Department Name: " + departmentName);
        System.out.println("Department Head: " + departmentHead);
    }

    // Student methods
    void getStudentData(String studentName, String regNo, String electiveSubject, double avgMarks) {
        this.studentName = studentName;
        this.regNo = regNo;
        this.electiveSubject = electiveSubject;
        this.avgMarks = avgMarks;
    }

    void printStudentData() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Registration Number: " + regNo);
        System.out.println("Elective Subject: " + electiveSubject);
        System.out.println("Average Marks: " + avgMarks);
    }
}

// Driver Class
public class last {
    public static void main(String[] args) {
        Student student = new Student();
        
        // Setting data
        student.getHostelData("Sunrise Hostel", "New York", 100);
        student.getDepartmentData();
        student.getStudentData("John Doe", "CSE1234", "AI and ML", 85.5);

        // Printing data
        System.out.println("----- Hostel Details -----");
        student.printHostelData();
        
        System.out.println("----- Department Details -----");
        student.printDepartmentData();
        
        System.out.println("----- Student Details -----");
        student.printStudentData();
    }
}
