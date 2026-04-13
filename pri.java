class prime{
    boolean prime_checker(int num){
        if(num<=1)
         return false;
         for(int i=2;i*i<=num;i++)
         {
            if(num % i==0)
            {
                return false;
            }
         }
         return true;
    }
     
}

public class pri {
   public  static void main(String[] args){

    }
}
