import java.util.ArrayList;
import java.util.List;

public class Task4Test {
    public static void main(String[] args) {
        UniversitySystem system = new UniversitySystem();

        // 10 ogrenci ekleme kısmı
        List<Student> addedStudents = new ArrayList<>();
        Student[] stuList = {
                new Student(201, "Esra Kurnaz", "Software Eng.", 3.40, 60),
                new Student(202, "Sude Ertem", "Computer Eng.", 2.85, 45),
                new Student(203, "Yıldız Erkulu", "Electrical Eng.", 3.92, 82),
                new Student(204, "İbrahim Sensoy", "Industrial Eng.", 3.15, 55),
                new Student(205, "Deniz Kaya", "Software Eng.", 3.68, 70),
                new Student(206, "Alper Can", "Mechanical Eng.", 2.60, 40),
                new Student(207, "Nisa Deniz", "Computer Eng.", 3.55, 66),
                new Student(208, "Samet Apaydın", "Software Eng.", 3.80, 78),
                new Student(209, "Arda Öztürk", "Aerospace Eng.", 3.05, 50),
                new Student(210, "Dilara Koc", "Software Eng.", 3.28, 58)
        };

        for (Student s : stuList) {
            system.addStudent(s);
            addedStudents.add(s);
        }

        // 5 kayit istegi ekleme kısmı
        long t = 1735100000L;
        system.addRegistrationRequest(new RegistrationRequest(201, "CENG201", t + 1));
        system.addRegistrationRequest(new RegistrationRequest(203, "MAT203", t + 2));
        system.addRegistrationRequest(new RegistrationRequest(205, "CENG201", t + 3));
        system.addRegistrationRequest(new RegistrationRequest(207, "PHY101", t + 4));
        system.addRegistrationRequest(new RegistrationRequest(209, "CENG201", t + 5));

        // 2 ders birakma kaydi ekleme kısmı
        system.addDropRecord(new DropRecord(202, "MAT203", t + 10));
        system.addDropRecord(new DropRecord(206, "PHY101", t + 11));

        // 4 kayit istegini isleme kısmı
        System.out.println("Processing 4 Registration Requests ");
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }

        // Final sistem durumu
        system.printSystemState();

        // GPA'e gore siralama ve yazdirma kısmı
        List<Student> sorted = system.sortStudentsByGpa(addedStudents);
        System.out.println("\n STUDENTS SORTED BY GPA ");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
        }
        System.out.println("\n--- Summary ---"); //Systemstats ilgilendiren kısım
        SystemStats.printSummary(
                system.getStudentList(),
                null,
                null,
                addedStudents
        );
    }
}