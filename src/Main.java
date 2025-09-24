//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Queue arrQueue = new Queue(5);

        System.out.println("=== Array-based Queue Demo ===");

        arrQueue.enqueue(10);
        arrQueue.enqueue(20);
        arrQueue.enqueue(30);
        arrQueue.enqueue(40);
        arrQueue.enqueue(50);


        arrQueue.enqueue(60);


        System.out.println("Dequeued: " + arrQueue.dequeue());
        System.out.println("Dequeued: " + arrQueue.dequeue());


        arrQueue.enqueue(70);
        arrQueue.enqueue(80);


        while (arrQueue.dequeue() != -1) {

        }
    }
}


