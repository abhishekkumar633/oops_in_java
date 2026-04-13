import java.util.Scanner;
class vehicle{
    protected String owner_name;
    protected String color;
    protected int license_no;
    protected int speed;
    public vehicle(String owner_name,String color,int license_no,int speed){
        this.owner_name=owner_name;
        this.color=color;
        this.license_no=license_no;
        this.speed=speed;
    }
    void show_data(){
        System.out.println("this is a vehicle class");
    }

}
class bus extends vehicle{
    private int route_no;
    public bus(String owner_name,String color,int license_no,int speed,int route_no){
        super(color,owner_name,license_no,speed);
        this.route_no=route_no;
    }
    void show_data(){
        super.show_data();
        System.out.println("bus deyatils are:");
        System.out.println("owner name is :"+owner_name);

    }

}


public class practice2 {
    public static void main(String[] args){
        
    }
}
