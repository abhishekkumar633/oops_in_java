import java.util.Scanner;     // how to use abstract class in java oops
 abstract class ThreeDObject{
    protected double l,b,h,radius;

   abstract double wholesurfacearea ();
   abstract double volume();
    
}

 class box extends ThreeDObject{
    box(double length,double breadth,double height){
        this.l=length;
        this.b=breadth;
        this.h=height;
    }
    @Override
    double volume(){
        return l*b*h;
    }
    @Override
    double wholesurfacearea(){
        return 2*(l*b+b*h+l*h);
    }
    
}
 class cube extends ThreeDObject{
    cube(double side){
        this.l=side;
    }
    double volume(){
        return l*l*l;
    }
    double wholesurfacearea(){
        return 6*l*l;
    }
}

class cone extends ThreeDObject{
    cone(double height,double radius){
        this.h=height;
        this.radius=radius;
    }
    @Override
    double wholesurfacearea(){
        double slant_height=Math.sqrt(h*h + radius*radius);
        return Math.PI*radius*(radius+slant_height);
    }
    @Override
    double volume(){
       // double slant_height=Math.sqrt(h*h + radius*radius);
        return (1.0/3.0)*Math.PI*radius*radius*h;
    }
}


public class thedcal {
    public static void main(String[] args){
        box mybox = new box(2,4,6);
        System.out.println("box volime is :"+ mybox.volume());
        System.out.println("box surface area is :"+ mybox.wholesurfacearea());
       

        cube mycube = new cube(2);
        System.out.println("volume cube is:"+ mycube.volume());
        System.out.println("cube surface area is:"+mycube.wholesurfacearea());
        
    }
}
