package inheritance;

public class Person {

    // Atribut nama (bisa diakses oleh subclass)
    protected String name;

    // Konstruktor untuk inisialisasi nama
    public Person(String name) {
        this.name = name;
    }

    // Method untuk mengembalikan nama
    public String getName() {
        return name;
    }
}
