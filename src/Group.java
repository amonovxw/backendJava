import java.util.ArrayList;
import java.util.List;

public class Group {
    String name;
    boolean active;
    List<Student> students;

    public Group() {
        students = new ArrayList<>();
        active = true;
    }

    void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Student list is empty");
            return;
        }
        System.out.println("Group: " + name + " | Active: " + active);
        System.out.println("-----------------------------");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println((i + 1) + ". Name: " + s.name + ", Email: " + s.email + ", Age: " + s.age + ", Phone: " + s.phone);
        }
        System.out.println("-----------------------------");
    }

    void addStudent(String name, String email, int age, String phone) {
        Student s = new Student(name, email, age, phone);
        students.add(s);
        System.out.println("✅ Student added: " + s.name);
    }

    void deleteStudent(Student student) {
        students.remove(student);
        System.out.println("❌ Student deleted: " + student.name);
    }
}