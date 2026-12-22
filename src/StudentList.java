public class StudentList { // Hazır Linked List kullanmadan baştan singly linked list kurmak için yazdım.
    // Ic sinif olarak node tanimladım.
    private class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // ilk düğüm neyse onu gösterir.
    private int size; // Anlık listedeki öğrenci sayısnı gösterir.

    public StudentList() {
        this.head = null;
        this.size = 0;
    }

    // Sona ekleme yaptım.
    public void addStudent(Student s) {
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        size++;
    }

    // ID'ye gore ogrenci silmeyi yaptım.
    public boolean removeStudent(int id) {
        if (head == null) {
            return false;
        }

        // Bastaki dugum silinirse kullanılan kodu yazdım.
        if (head.data.getStudentId() == id) {
            head = head.next;
            size--;
            return true;
        }

        Node curr = head;
        while (curr.next != null && curr.next.data.getStudentId() != id) {
            curr = curr.next;
        }

        if (curr.next != null) {
            curr.next = curr.next.next;
            size--;
            return true;
        }
        return false;
    }

    // ID ile ogrenci bulmayı
    public Student findStudent(int id) {
        Node curr = head;
        while (curr != null) { // bu satırla başa dönüp kontrol ederek eşleşeni bulacak şekilde yazdım.
            if (curr.data.getStudentId() == id) {
                return curr.data;
            }
            curr = curr.next;
        }
        return null;
    }

    public int getSize() {
        return size;
    }

    public Node getHead() {
        return head;
    }

    public void printList() {
        if (head == null) {
            System.out.println("List is empty."); // liste boş olduğunda bu uyarıyı baastırdım.
            return;
        }
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }
}