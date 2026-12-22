// Bahar Topkaya 22.12.2026
public class Student { // Burdaki bilgiler gizli ve direkt görünmesin diye private şeklinde yazdım.
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId; // Yeni bir Student nesnesi üretilirken burdaki parametreyle tüm alanları tek seferde doldurmak için yazdım.
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }
 // Getter metotlarını private alanlara ulaşabilmek için kullandım.
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    @Override
    public String toString() { // Bu kısmı kodun çıktısında daha okunabilir satır yazması için kullandım.
        return "ID: " + studentId + " | Name: " + name + " | Dept: " + department
                + " | GPA: " + gpa + " | Credits: " + completedCredits;
    }
}
