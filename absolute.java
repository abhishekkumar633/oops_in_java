import java.util.Scanner;
class myclass{
    public static int abs(int num){
        return (num<0)? -num: num;
    }

    public static float abs(float num){
        return (num<0) ? -num :num;
    }

    public static double abs(double num){
        return (num<0) ? -num :num;
    }
}

public class absolute {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter integer number");
        int num1=sc.nextInt();

        System.out.println("enter float number");
        float num2=sc.nextFloat();

        System.out.println("enter double number");
        double num3=sc.nextDouble();

        System.out.println("Absolute of (int): " + myclass.abs(num1));
        System.out.println("Absolute of  (float): " + myclass.abs(num2));
        System.out.println("Absolute of  (double): " + myclass.abs(num3));

    }
}
