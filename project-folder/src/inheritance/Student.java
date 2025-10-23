package inheritance;

public class Student extends Person {

    // Atribut tambahan khusus Student
    private String studentId;

    // Konstruktor memanggil konstruktor dari superclass (Person)
    public Student(String name, String studentId) {
        super(name); // memanggil konstruktor Person
        this.studentId = studentId;
    }

    // Method untuk mengembalikan studentId
    public String getStudentId() {
        return studentId;
    }
}
