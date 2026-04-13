import java.util.Scanner;

class factorial{
   
    int caculate_fact(int n){
        int fact=1;
        for(int i=1;i<=n;i++)
        {
            fact = fact*i;
        }
    return fact;
    
}
}
public class factorial1 {
    public static void main(String[] args){

        //Scanner  = new Scanner(System.in);
        // System.out.println("enetr number to get factorial");
        // Scanner sc= new Scanner(System.in);
        // int num=sc.nextInt();
        // Scanner sc = new Scanner(System.in);


        System.out.print("Enter a number to calculate factorial: ");
        Scanner sc= new Scanner(System.in);
         int num=sc.nextInt();
        //int num = sc.nextInt();

        factorial fact1= new factorial();
        int result=fact1.caculate_fact(num);
        System.out.println("ans is "+ result);
        sc.close();
       

    }
}
