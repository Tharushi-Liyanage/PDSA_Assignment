public class Queue {
    int[] arr;
    int front;
    int rear;
    int size; //itemcount
    int capacity;


    public Queue(int capacity) {
        this.capacity=capacity;
        arr=new int[capacity];
        front=0;
        rear=0;
        size=0;

    }

    private boolean isFull() {
        return size == capacity; //return the result of this statement
    }

    private boolean isEmpty() {
        return size== 0;
    }

    public void enqueue(int data) {

        if (isFull()) {
            System.out.println("Queue is full!!");
            return;
        }
        arr[rear%capacity]=data;
        rear++;
        size++;
        }



    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!!!");
            return -1;
        }
        int fData=arr[front];   //without arr[front%capacity] method and this is the simple code.
        front++;
        size++;
        return fData;




    }
}





