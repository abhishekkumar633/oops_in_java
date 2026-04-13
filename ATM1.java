import java.util.Scanner;

 class ATM {
    float balance;    
    int PIN=1423;

public void check_pin(){
    System.out.println("enter your pin no ");
    Scanner sc = new Scanner(System.in);
    int enteredpin=sc.nextInt();
    if(enteredpin==PIN)
    {
        menu();
    }
        else{
            System.out.println("wrong pin entered\n");

        }

}
public void menu(){
    System.out.println("enter your choice\n");
    System.out.println("1.check balance\n");
    System.out.println("2.enter your amount for withdrawl\n");
    System.out.println("3.enter your deposit money\n");
    System.out.println("4.enter for exit\n");
    Scanner sc= new Scanner(System.in);


    int opt=sc.nextInt();
    if(opt==1)
    {
        check_balance();
    }
     else if(opt==2)
     {
        withdrawl_money();
     }
     else if(opt==3) 
     {
        deposit_amount();
     }

     else if(opt==4){
        return;
     }
     else{
        System.out.println("invalid choice\n");
       
     }
}

public void check_balance(){
    System.out.println("balance" + balance);
    System.out.println("balanced checked successfully\n");
    menu();
}

public void withdrawl_money(){
    System.out.println("enter your amount");
    Scanner sc=new Scanner(System.in);
    float amount=sc.nextFloat();
    if(amount>balance)
    {
        System.out.println("insufficient money\n");
    }
    else{
        balance= balance-amount;
        System.out.println("amount withdrawl succesfully\n");
    }
    menu();
}

public void  deposit_amount(){
    System.out.println("enter the deposit amount\n");
    Scanner sc=new Scanner(System.in);
    float amount=sc.nextFloat();
    balance += amount;
    System.out.println("amount deposited successfully\n");
    menu();
}   
}

 class ATM1{
    public static void main(String[] args){
        ATM s1= new ATM();
        s1.check_pin();

    } 
}
