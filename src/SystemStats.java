// Creativity dosyası
import java.util.List;

public class SystemStats {
    // Mevcut veri yapilarindan tek satirlik ozet istatistik uretir
    public static String buildSummary(
            StudentList studentList,
            RegistrationQueue registrationQueue,
            DropStack dropStack,
            List<Student> studentsForGpa
    ) {
        int studentCount = (studentList != null) ? studentList.getSize() : 0;
        int queueCount = (registrationQueue != null) ? registrationQueue.size() : 0;
        int dropCount = (dropStack != null) ? dropStack.size() : 0;

        double avgGpa = calculateAverageGpa(studentsForGpa);

        // Tek satirlik okunur ozet formuna getirir.
        return String.format(
                "Students: %d | Queue: %d | Drops: %d | Avg GPA: %.2f",
                studentCount, queueCount, dropCount, avgGpa
        );
    }

    public static void printSummary(
            StudentList studentList,
            RegistrationQueue registrationQueue,
            DropStack dropStack,
            List<Student> studentsForGpa
    ) {
        System.out.println(buildSummary(studentList, registrationQueue, dropStack, studentsForGpa));
    }

    private static double calculateAverageGpa(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
            }
        }
        return sum / students.size();
    }
}