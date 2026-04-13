import java.util.Scanner;

class Queue {
    int size, front, rear, capacity;  // size is instructing about queue;
    int arr[];

    public Queue(int capacity) {
        this.capacity = capacity;
        this.arr = new int[capacity]; // size of array i.e capacity
        this.size = 0;
        this.front = 0;
        this.rear = -1;
    }

    public void insert(int data) {
        if (size == capacity) {
            System.out.println("Queue is full!");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
        System.out.println("Inserted: " + data);
    }

    public int delete() {
        if (size == 0) {
            System.out.println("Queue is empty!");
            return -1;
        }
        int deletedItem = arr[front];
        front = (front + 1) % capacity;
        size--;
        return deletedItem;
    }

    public void display() {
        if (size == 0) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("queue elements are:");
        for(int i=0;i<size;i++){
            System.out.print(arr[(front + i)%capacity]+" ");
        }
        System.out.println();





        // System.out.print("Queue: ");
        // for (int i = 0; i < size; i++) {
        //     System.out.print(arr[(front + i) % capacity] + " ");
        // }
        // System.out.println();
    }
}

public class QueueApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the capacity of the queue: ");
        int capacity = sc.nextInt();
        Queue q = new Queue(capacity);

        while (true) {
            System.out.println("\n1 -> Insert\n2 -> Delete\n3 -> Display\n4 -> Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int value = sc.nextInt();
                    q.insert(value);
                    break;
                case 2:
                    System.out.println("Deleted item: " + q.delete());
                    break;
                case 3:
                    q.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

