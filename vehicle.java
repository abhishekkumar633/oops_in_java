class car{
    int speed;
    car(){
        this.speed=0;
    }

    void car_start(){
        speed=30;
        // System.out.println("starting speed of a car is"+speed);
        print_speed();
    }

    void car_slow(){
        speed=20;
        //System.out.println(" car slowed down to a speed is"+speed);
        print_speed();
    }

    void car_Fast(){
        speed=speed+30;
        //System.out.println("car is going fast with a speed of "+speed)'
        print_speed();
    }

    void print_speed(){
        System.out.println("current speed of a car is "+ speed);
    }

}

public class vehicle {
  public  static void main(String[] args){
    car car1=new car();
    car1.car_Fast();
    car1.car_slow();
    car1.car_start();
    }
}
