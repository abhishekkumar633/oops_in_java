import java.util.Scanner;

class mathsoperation{
    static final double PI=3.14; // when we work on static variable we need not to make object to access the value
    // we access by using mathsoperation.mul() and mathsoperation.div() ; this is the advantage of using statuc variable

    public static double mul(double a,double b){
        return a*b;
    }
    public static double div(double a,double b){
        if(b==0){
            System.out.println("division is not possible");
            return 0;
        }
        else
                return a/b;
    }
}

public class operation {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
      
        double num1=sc.nextDouble();
        System.out.println("enter second number");
       
        double num2=sc.nextDouble();

        System.out.println("mult is"+ mathsoperation.mul(num1,num2));
        System.out.println("div is"+ mathsoperation.div(num1,num2));
        System.out.println("PI is"+ mathsoperation.PI);

    }
}
