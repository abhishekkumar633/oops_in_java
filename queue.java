import java.util.Scanner;
class Queue{
    int size,front,rear,capacity;
    int arr[];
    
    public Queue(int capacity){
        this.capacity=capacity;  // it will give the capacity of queue;
        this.arr=new int[capacity];
        this.size=0; // it will update the size of queue;
        this.front=0;
        this.rear=-1;
    } 
    public void insert(int data){
        if(size==capacity){
            System.out.println("queue is full");
            return;
        }
        rear=(rear+1)%capacity;
        arr[rear]=data;
        size++;
        System.out.println("data is"+data);       
    }
    public int  delete(){
        if(size==0){
        
            System.out.println("queue is empty");
            return-1;
        }

            int deleteditem= arr[front];
            front =(front+1)%capacity;
            size--;
           return deleteditem;
        
    }

  public  void display(){
        if(size==0){      
        System.out.println("queue is empty");
        return;
        }
        System.out.println("queue is ");
        for(int i=0;i<size;i++){
            System.out.println(arr[(front+i)%capacity]+ " ");
        }
        System.out.println();
    }
}


public class queue {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enetr the capacity of queue");
        int capacity=sc.nextInt();
        Queue q = new Queue(capacity);

        while(true){
            System.out.println("\n 1.insert\n 2->delete\n 3->display\n 4->exit");
            int choice=sc.nextInt();

            switch(choice){
                case 1:System.out.println("enter the value to insert");
                        int value=sc.nextInt();
                        q.insert(value);
                        break;


                        case 2: System.out.println("deleted item is"+q.delete());
                                break;


                                case 3:q.display();
                                break;

                                case 4:
                                    System.out.println("exiting");
                                    sc.close();
                                    return;

                                    default:  System.out.println("wrong choice");
            }
        }
    }
}
