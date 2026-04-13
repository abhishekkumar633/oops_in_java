import java.util.Scanner;

class vehicle {
    String color;
    String owner_name;
    int license_no;
    int speed;

    void show_method() {
        System.out.println("This is a vehicle class");
    }
}

class bus extends vehicle {
    private int route_no;

    void show_data() {
        System.out.println("Color of bus is: " + color +
                ", Owner name is: " + owner_name +
                ", License no is: " + license_no +
                ", Speed is: " + speed);
    }
}

class car extends vehicle {
    private String manufacturer_name;

    void show_data() {
        System.out.println("Color of car is: " + color +
                ", Owner name is: " + owner_name +
                ", License no is: " + license_no +
                ", Speed is: " + speed);
    }
}

public class bike {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter owner name of a car:");
        String name = sc.nextLine();

        System.out.println("Enter the color name of a car:");
        String color = sc.nextLine();

        System.out.println("Enter the manufacturer name:");
        String manufacturer_name = sc.nextLine();

        System.out.println("Enter the speed of a car:");
        int speed = sc.nextInt();

        System.out.println("Enter the license no:");
        int license_no = sc.nextInt();

        // Creating car object
        car obj = new car();
        obj.owner_name = name;
        obj.color = color;
        obj.speed = speed;
        obj.license_no = license_no;

        obj.show_method();   // from parent class
        obj.show_data();     // from child class
    }
}