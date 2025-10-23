package polymorphism;

// Subclass Rectangle mewarisi dari Shape
public class Rectangle extends Shape {

    private double width;  // lebar
    private double height; // tinggi

    // Konstruktor untuk inisialisasi atribut
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Override method getArea() milik Shape
    @Override
    public double getArea() {
        return width * height; // rumus luas persegi panjang
    }
}
