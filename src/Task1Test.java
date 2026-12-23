public class Task1Test {
    public static void main(String[] args) {
        StudentList list = new StudentList();

        // 5 ogrenci ekleme kısmı
        list.addStudent(new Student(101, "Elif Sensoy", "Software Engineering", 3.45, 62));
        list.addStudent(new Student(102, "Esra Kurnaz", "Computer Engineering", 2.90, 48));
        list.addStudent(new Student(103, "Yaren Kurucu", "Electrical Eng.", 3.72, 75));
        list.addStudent(new Student(104, "Doğukan Kaya", "Industrial Eng.", 3.10, 54));
        list.addStudent(new Student(105, "Yusuf Günes", "Software Engineering", 3.85, 80));

        // 1 ogrenci silme kısmı
        boolean removed = list.removeStudent(102);
        System.out.println("Removed 102: " + removed);

        // 1 ogrenci arama kısmı
        Student found = list.findStudent(103);
        System.out.println("Found 103: " + (found != null ? found : "Not found"));

        // Güncel liste kısmı
        System.out.println("\n--- Final Student List ---");
        list.printList();
    }
}