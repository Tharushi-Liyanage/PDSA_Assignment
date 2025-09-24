public class LLQueue {  //Node based Queue

    private Node front;
    private Node rear;
    private int size;
    private int capacity;


    public LLQueue(int capacity) {
        this.capacity = capacity;
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    private boolean isFull() {
        return size == capacity;
    }

    private boolean isEmpty() {
        return size == 0;
    }


    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full!!");
            return;
        }

        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }


    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!!!");
            return -1;
        }

        int fData = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;
        return fData;
    }



    public int getSize() {
        return size;
    }
}

