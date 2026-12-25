import java.util.ArrayList;
import java.util.List;

public class UniversitySystem {
    // Entegre veri yapilari
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;

    public UniversitySystem() {
        // Bos sistem yapilarini hazirlar.
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // Sisteme yeni ogrenci ekler.
    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    // Ders kayit istegini kuyruga alir.
    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    // Ders birakma kaydini yigina ekler.
    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // Siradaki kayit istegini FIFO mantigiyla isler.
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            System.out.println("No pending registration requests.");
            return null;
        }
        Student student = studentList.findStudent(req.getStudentId());
        if (student != null) {
            System.out.println("Processed request for " + student.getName()
                    + " (" + req.getCourseCode() + ")");
        } else {
            System.out.println("Processed request for ID " + req.getStudentId()
                    + " (" + req.getCourseCode() + ") - student not in list");
        }
        return req;
    }

    // Tum veri yapilarinin anlik durumunu yazdirir.
    public void printSystemState() {
        System.out.println("\n=== REGISTERED STUDENTS (Linked List) ===");
        studentList.printList();

        System.out.println("\n=== REGISTRATION QUEUE (FIFO) ===");
        registrationQueue.printQueue();

        System.out.println("\n=== DROP RECORDS (LIFO Stack) ===");
        dropStack.printStack();
    }

    // GPA'e gore azalan sirada Merge Sort sıralar.
    public List<Student> getStudentsSortedByGpa() {
        List<Student> students = new ArrayList<>();
        // StudentList'teki mevcut ogrencileri gecici listeye aliyorum
        // Not: StudentList icinde getHead() varsa dogrudan oradan da gezilebilir
        for (int i = 0; i < studentList.getSize(); i++) {
            // Eger StudentList'te getAt(index) yoksa asagidaki yardimciyi kullan
        }
        return mergeSortByGpa(students);
    }

    public List<Student> sortStudentsByGpa(List<Student> input) {
        return mergeSortByGpa(input);
    }

    private List<Student> mergeSortByGpa(List<Student> list) {
        if (list.size() <= 1) {
            return list;
        }
        int mid = list.size() / 2;
        List<Student> left = mergeSortByGpa(new ArrayList<>(list.subList(0, mid)));
        List<Student> right = mergeSortByGpa(new ArrayList<>(list.subList(mid, list.size())));
        return merge(left, right);
    }

    private List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> merged = new ArrayList<>();
        int i = 0, j = 0;

        // Yuksek GPA once gelsin diye >= kullanılır.
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getGpa() >= right.get(j).getGpa()) {
                merged.add(left.get(i));
                i++;
            } else {
                merged.add(right.get(j));
                j++;
            }
        }
        while (i < left.size()) {
            merged.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            merged.add(right.get(j));
            j++;
        }
        return merged;
    }

    public StudentList getStudentList() {
        return studentList;
    }
}
