package polymorphism;

// Subclass Circle mewarisi dari Shape
public class Circle extends Shape {

    private double radius; // jari-jari lingkaran

    // Konstruktor untuk inisialisasi radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Override method getArea() milik Shape
    @Override
    public double getArea() {
        return Math.PI * radius * radius; // rumus luas lingkaran
    }
}
//-