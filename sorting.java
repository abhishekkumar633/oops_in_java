import java.util.Scanner;
class sort{
    void Sort_array(int arr[],int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                   // swap(arr[i],arr[i+1]);
                }
            }
        }
    }
    void display(int arr[],int n){
        System.out.println("sorted elements are");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}

public class sorting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of elements to sort");
        int size=sc.nextInt();
        int arr[]=new int[size];

        System.out.println("elements are:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        sort obj=new sort();
        obj.Sort_array(arr, size);
        obj.display(arr,size);
    }
}
