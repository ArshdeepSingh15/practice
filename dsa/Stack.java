public class Stack {
    private int[] stack;  // array to store stack elements
    private int top;      // top of stack
    private int size;     // maximum size of stack

    // Constructor
    public Stack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1; // stack is empty initially
    }

    // 1. Push operation
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + value);
        } else {
            top++;
            stack[top] = value;
            System.out.println("Pushed: " + value);
        }
    }

    // 2. Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop.");
            return -1;
        } else {
            int poppedValue = stack[top];
            top--;
            System.out.println("Popped: " + poppedValue);
            return poppedValue;
        }
    }

    // 3. Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty!");
            return -1;
        } else {
            System.out.println("Top element: " + stack[top]);
            return stack[top];
        }
    }

    // 4. isEmpty
    public boolean isEmpty() {
        return top == -1;
    }

    // 5. isFull
    public boolean isFull() {
        return top == size - 1;
    }

    // 6. Display all elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements (top to bottom): ");
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    // Main method to test the stack
    public static void main(String[] args) {
        Stack myStack = new Stack(5); // Creates stack with size 5

        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.display();

        myStack.peek(); // See top element

        myStack.pop();
        myStack.display();

        myStack.pop();
        myStack.pop();
        myStack.pop(); // One extra pop to show underflow
    }
}
