public class RegistrationQueue {
    private class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Kuyrugun sonuna yeni talep ekler.
    public void enqueue(RegistrationRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // En bastaki talebi cikarip dondurur
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public void printQueue() { // Baştan sona sırayla ekrana basar.
        if (front == null) {
            System.out.println("Queue is empty."); // Boşsa bu uyarıyı basar.
            return;
        }
        Node curr = front;
        int index = 1;
        while (curr != null) {
            System.out.println(index + ". " + curr.data);
            curr = curr.next;
            index++;
        }
    }
}
