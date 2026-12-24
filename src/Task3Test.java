public class Task3Test {
    public static void main(String[] args) {
        DropStack stack = new DropStack();

        long baseTime = 1735000000L; // 5 ders birakma kaydi ekler.
        stack.push(new DropRecord(101, "CENG201", baseTime + 1));
        stack.push(new DropRecord(102, "MAT203", baseTime + 2));
        stack.push(new DropRecord(103, "PHY101", baseTime + 3));
        stack.push(new DropRecord(104, "CENG201", baseTime + 4));
        stack.push(new DropRecord(105, "SENG101", baseTime + 5));

        System.out.println("Top record (peek): " + stack.peek()); // En son birakilan kaydi kontrol eder.
// Son 2 kaydi LIFO sirasiyla geri al/cikar yapar.
        for (int i = 1; i <= 2; i++) {
            DropRecord popped = stack.pop();
            System.out.println("Popped #" + i + ": " + popped);
        }
// Kalan yigin durumunu gösterir.
        System.out.println("\nRemaining stack (size: " + stack.size() + "):");
        stack.printStack();
    }
}