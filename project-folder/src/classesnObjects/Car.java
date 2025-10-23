package classesnObjects;

public class Car {

    // Atribut untuk menyimpan merek dan tahun mobil
    public String brand;
    public int year;

    // Konstruktor untuk menginisialisasi atribut
    public Car(String brand, int year) {
        // Menggunakan this untuk membedakan variabel lokal dan atribut class
        this.brand = brand;
        this.year = year;
    }

    // Method untuk menampilkan informasi mobil
    public String displayInfo() {
        // Menggabungkan brand dan year menjadi satu string sesuai format test
        return "Brand: " + brand + ", Year: " + year;
    }
}
