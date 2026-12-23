public class Task2Test {
    public static void main(String[] args) {
        RegistrationQueue queue = new RegistrationQueue();
       // 8 kayit talebi sirayla kuyruga girer
        long baseTime = 1734980000L;
        queue.enqueue(new RegistrationRequest(101, "CENG201", baseTime + 1));
        queue.enqueue(new RegistrationRequest(102, "CENG201", baseTime + 2));
        queue.enqueue(new RegistrationRequest(103, "MAT203", baseTime + 3));
        queue.enqueue(new RegistrationRequest(104, "CENG201", baseTime + 4));
        queue.enqueue(new RegistrationRequest(105, "PHY101", baseTime + 5));
        queue.enqueue(new RegistrationRequest(106, "CENG201", baseTime + 6));
        queue.enqueue(new RegistrationRequest(107, "MAT203", baseTime + 7));
        queue.enqueue(new RegistrationRequest(108, "CENG201", baseTime + 8));

        System.out.println("Initial queue size: " + queue.size());

        for (int i = 1; i <= 3; i++) { //Ilk 3 talep FIFO mantigiyla islenir
            RegistrationRequest processed = queue.dequeue();
            System.out.println("Processed #" + i + ": " + processed);
        }
        // Islem sonrasi bekleyen kayitlar
        System.out.println("\nRemaining queue (size: " + queue.size() + "):");
        queue.printQueue();
    }
}
