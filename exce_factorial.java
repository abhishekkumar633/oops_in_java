import java.util.Scanner;
class fact{
    int cal_factorial(int n){

        if(n<0){
            throw new IllegalArgumentException("integer cannot be negative");
        }

        if(n>=13){
            throw new IllegalArgumentException("integer overflow");
        }
        int factorial[]=new int[13];
        factorial[0]=1;
        int fact=1;
        for(int i=1;i<factorial.length;i++){
            factorial[i]=factorial[i-1]*i;
        }
        return factorial[n];
    }
}


public class exce_factorial {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        fact factobj=new fact();
        try{
            System.out.println("enter integer to cal facto");
            int n=sc.nextInt();
            int result=factobj.cal_factorial(n);
            System.out.println("factorial of "+ n +"is :"+result);
        }
            catch(IllegalArgumentException e){
                    System.out.println("error"+e.getMessage());
            }
            catch(Exception e){
                System.out.println("please enter a valid input");
        }
    }
}
