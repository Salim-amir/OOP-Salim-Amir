package encapsulation;

public class Student {

    // Atribut dibuat private agar tidak bisa diakses langsung dari luar class
    private String name;
    private int age;
    private double gpa;

    // Setter untuk atribut name
    public void setName(String name) {
        // Menyimpan nilai parameter ke atribut class
        this.name = name;
    }

    // Getter untuk atribut name
    public String getName() {
        // Mengembalikan nilai atribut name
        return name;
    }

    // Setter untuk atribut age
    public void setAge(int age) {
        // Mengisi nilai umur mahasiswa
        this.age = age;
    }

    // Getter untuk atribut age
    public int getAge() {
        // Mengembalikan nilai umur mahasiswa
        return age;
    }

    // Setter untuk atribut gpa
    public void setGpa(double gpa) {
        // Mengisi nilai IPK mahasiswa
        this.gpa = gpa;
    }

    // Getter untuk atribut gpa
    public double getGpa() {
        // Mengembalikan nilai IPK mahasiswa
        return gpa;
    }
}
