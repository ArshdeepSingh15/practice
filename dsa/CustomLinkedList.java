public class CustomLinkedList {
    
    // Node class (inner class)
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head of the list
    private Node head;

    // 1. Insert at end
    public void insertAtEnd(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            System.out.println("Inserted at head: " + value);
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        System.out.println("Inserted at end: " + value);
    }

    // 2. Insert at beginning
    public void insertAtBeginning(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        System.out.println("Inserted at beginning: " + value);
    }

    // 3. Delete by value
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (head.data == value) {
            head = head.next;
            System.out.println("Deleted: " + value);
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found: " + value);
        } else {
            temp.next = temp.next.next;
            System.out.println("Deleted: " + value);
        }
    }

    // 4. Display the list
    public void display() {
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }

        Node temp = head;
        System.out.print("Linked List: ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // 5. isEmpty
    public boolean isEmpty() {
        return head == null;
    }

    // Main method to test the linked list
    public static void main(String[] args) {
        CustomLinkedList list = new CustomLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtBeginning(5);
        list.insertAtEnd(30);

        list.display(); // 5 -> 10 -> 20 -> 30 -> null

        list.deleteByValue(20);
        list.display(); // 5 -> 10 -> 30 -> null

        list.deleteByValue(100); // Value not found

        System.out.println("Is list empty? " + list.isEmpty()); // false
    }
}
