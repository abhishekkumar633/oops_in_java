import java.util.Scanner;
//inheritance concept has been used in below programe

class vehicle{
   protected String color;
   protected String owner_name;
   protected int license_no;
   protected int speed;
   public vehicle(String color,String owner_name,int license_no,int speed){
        this.color=color;
        this. owner_name= owner_name;
        this.license_no=license_no;
        this.speed=speed;
   }
    void show_data(){
        System.out.println("this is a vehicle class");
        System.out.println("this is Abhishek");
        System.out.println("this is Atul");
    }
}
class bus extends vehicle{
    private int route_no;

    public bus(String color,String owner_name,int license_no,int speed,int route_no){
        super(color,owner_name,license_no,speed);
        this.route_no=route_no;
    }  
    @Override
    void show_data(){
        super.show_data();
        System.out.println("Bus Details:");
        System.out.println("Color: " + color);
        System.out.println("Owner Name: " + owner_name);
        System.out.println("License No: " + license_no);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Route No: " + route_no);
    }
}
class car extends vehicle{
    private String manufacturer_name;
    public car(String color,String owner_name,int license_no,int speed,String manufacturer_name){
        super(color,owner_name,license_no,speed);
        this.manufacturer_name=manufacturer_name;
    } 
    @Override
    void show_data(){
        super.show_data();
        System.out.println("Car Details:");
        System.out.println("Color: " + color);
        System.out.println("Owner Name: " + owner_name);
        System.out.println("License No: " + license_no);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Manufacturer Name: " + manufacturer_name);
    }
}



public class bike4 {
    public static void main(String[] args){
        car mycar=new car("white","abhishek",2244,100,"tata");
        bus mybus = new bus("white","atul",1289,80,22);
        mycar.show_data();
        mybus.show_data();
    }
}
