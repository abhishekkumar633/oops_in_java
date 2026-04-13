import java.util.Scanner;

class Box{
    double height,width,length;

    public Box(){
        height=width=length=1;
    }
    public Box(double side){
        height=width=length=side;
    }
    public Box(double height,double width,double length){
        this.height=height;
        this.width=width;
        this.length=length;
    }

     double volume(){
        return height*width*length;
    }
}


public class volume {
    public static void main(String[] args){
        Box box1=new Box();
        Box box2=new Box(5);
        Box box3=new Box(2,4,6);

        System.out.println("Volume of box1: " + box1.volume());
        System.out.println("Volume of box2: " + box2.volume());
        System.out.println("Volume of box3: " + box3.volume());

    }
}
