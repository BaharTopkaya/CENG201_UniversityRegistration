public class DropRecord { // Kayit alanlari disaridan direkt degismesin diye private yaptım.
    private int studentId;
    private String courseCode;
    private long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) { // Yeni kayit olusurken alanlari doldurur.
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }
    // Getter metotlarını private alanlara ulaşabilmek için kullandım.
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }

    @Override
    public String toString() { // Çıktıda daha okunabilir satır yazması için kullandım.
        return "StudentID: " + studentId + " | Course: " + courseCode + " | DropTime: " + dropTime;
    }
}