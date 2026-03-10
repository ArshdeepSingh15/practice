public class CustomQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public CustomQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // 1. Enqueue operation
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow! Cannot enqueue " + value);
            return;
        }
        rear++;
        queue[rear] = value;
        size++;
        System.out.println("Enqueued: " + value);
    }

    // 2. Dequeue operation
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow! Cannot dequeue.");
            return -1;
        }
        int removed = queue[front];
        front++;
        size--;
        System.out.println("Dequeued: " + removed);
        return removed;
    }

    // 3. Peek front
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        System.out.println("Front element: " + queue[front]);
        return queue[front];
    }

    // 4. isEmpty
    public boolean isEmpty() {
        return size == 0;
    }

    // 5. isFull
    public boolean isFull() {
        return rear == capacity - 1;
    }

    // 6. Display queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue elements (front to rear): ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    // Main method to test the queue
    public static void main(String[] args) {
        CustomQueue q = new CustomQueue(5); // Create queue with size 5

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display(); // 10 20 30

        q.peek();    // Front element: 10

        q.dequeue(); // Removes 10
        q.display(); // 20 30

        q.dequeue(); // Removes 20
        q.dequeue(); // Removes 30
        q.dequeue(); // Underflow
    }
}
