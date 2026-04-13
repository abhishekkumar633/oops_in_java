import java.util.Scanner;
class digit{
    int number;

  public digit(int number){
        this.number=number;
    }

    public int calculate_sum_of_digit(){
        int sum=0,num=number;
        while(num>0)
        {
            sum += num%10;
            num /= 10;
        }
        return sum;
    }

    public void display(){
        System.out.println("sum of digit of number is:" + calculate_sum_of_digit());
    }
}

public class sum_digit {
    public static void main(String args[]){

        System.out.print("Enter a five-digit number: ");
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();

        digit calculate=new digit(num1);
       // calculate.calculate_sum_of_digit();
        calculate.display();
        //System.out.println(calculate.display());
       


    }
}
