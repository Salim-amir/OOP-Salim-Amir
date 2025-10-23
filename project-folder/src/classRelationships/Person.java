package classRelationships;

// Class dasar yang merepresentasikan seseorang
public class Person {

    // Atribut nama
    protected String name;

    // Konstruktor untuk menginisialisasi nama
    public Person(String name) {
        this.name = name;
    }

    // Method untuk mengembalikan nama
    public String getName() {
        return name;
    }
}
