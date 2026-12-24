public class DropStack { // Bagli liste dugumu oluşur
    private class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int count;

    public DropStack() {
        this.top = null;
        this.count = 0;
    }

    // En uste yeni kayit ekler
    public void push(DropRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // En ustteki kaydi cikarip dondurur
    public DropRecord pop() {
        if (top == null) {
            return null;
        }
        DropRecord removed = top.data;
        top = top.next;
        count--;
        return removed;
    }

    // Silmeden en ustteki kaydi gosterir
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void printStack() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }
        Node curr = top;
        int index = 1;
        while (curr != null) {
            System.out.println(index + ". " + curr.data);
            curr = curr.next;
            index++;
        }
    }
}