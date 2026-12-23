public class RegistrationRequest {
    private int studentId; // Bu bilgiler gizli olduğu için private ile kullandım.
    private String courseCode;
    private long requestTime;

    public RegistrationRequest(int studentId, String courseCode, long requestTime) { // Yeni istek üretilirken değerleri tek seferde ataması için constructor ile kullandım.
        this
        this.studentId = studentId; .courseCode = courseCode;
        this.requestTime = requestTime;
    }
    // Dış sınıfların alanları doğrudan okuması için getter metotunu kullamdım.
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() { // Çıktıda daha okunabilir satır yazması için kullandım.
        return "StudentID: " + studentId + " | Course: " + courseCode + " | Time: " + requestTime;
    }
}