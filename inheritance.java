 class vehicle{
    double price;
    String color;
    double mileage;
    public void display(){
        System.out.println("price is"+ price);
        System.out.println("color is "+ color);
        System.out.println("mileage is"+ mileage);
       // System.out.println("sunroof is"+sunroof);
    }
}

class car extends vehicle{ // here i am interlinking vehicle and car
    String  brand;
    String ftype;
    boolean sunroof;
}



public class inheritance {
    public static void main(String args[]){
        car car1= new car();
        car1.brand="TATA";
        car1.color="WHITE";
        car1.ftype="DIESEL";
        car1.mileage=20;
        car1.price=150000;
        car1.sunroof=true;
        car1.display();
        



    }
}
