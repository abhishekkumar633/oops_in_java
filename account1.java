import java.util.Scanner;

class Bank_account{
    String   depositername;
    String   Account_no;
    String   type_of_account;
    double   balance;

    // constructor to initialize value
    public  Bank_account(String depositername,String Account_no,String type_of_account,double initial_balance){
        this.type_of_account=type_of_account;
        this.depositername=depositername;
        this.balance=initial_balance;
        this.Account_no=Account_no;
    }

    void deposit_amount(){
        System.out.println("enter amount to be deposited\n");
        Scanner sc = new Scanner(System.in);
        int amount=sc.nextInt();
        balance += amount;
        System.out.println("deposited amount successfully\n" + balance);
    }

    void Withdrawl_amount(){
        System.out.println("enter the amount to be withdrawed\n");
        Scanner sc = new Scanner(System.in);
        int amount=sc.nextInt();      
        if(amount>balance)
        {
            System.out.println("insufficient balance\n");
        }
        else
          {
            balance -= amount;
            System.out.println("remaining amount is" + balance);
          }
    }

    void display(){
        System.out.println("depositer name is "+depositername);
        System.out.println("balance amount is "+balance);
    }
}

public class account1 {
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("enetr the depositer name");
        String depositername=Scanner.nextLine();

        System.out.println("enter the account number\n");
        String Account_no=Scanner.nextLine();

        System.out.println("choose type of account\n");
        String type_of_account=Scanner.nextLine();

        System.out.println("enetr the balance amount");
        double balance=Scanner.nextDouble();

        Bank_account account= new  Bank_account(depositername, Account_no,type_of_account,balance);

        int choice;
        while(true)
        {
            System.out.println("enter choices\n");
            System.out.println("enetr 1 to withdraw the money");
            System.out.println("enetr 2 to deposit money");
            System.out.println("enter 3 to display the account details");
            System.out.println("enetr 4 to exit the programme");
            //Scanner sc = new Scanner(System.in);
            choice=scanner.nextInt();

            

            switch (choice) {
                case 1: 
                    account.Withdrawl_amount();
                    break;
                case 2: 
                    account. deposit_amount();
                    break;

                case 3: 
                    account.display();
                    break;

                case 4:
                    System.out.println("Exiting program. Thank you for using our bank!");
                    break;          
                default:  System.out.println("invalid choice\n");
                    break;
            }
        }    

    }
}
