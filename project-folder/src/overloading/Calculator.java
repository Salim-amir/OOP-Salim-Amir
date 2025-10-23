package overloading;

// Class Calculator mendemonstrasikan konsep method overloading
public class Calculator {

    // Method 1: Menjumlahkan dua bilangan integer
    public int add(int a, int b) {
        return a + b; // hasil penjumlahan dua integer
    }

    // Method 2: Menjumlahkan dua bilangan double
    public double add(double a, double b) {
        return a + b; // hasil penjumlahan dua double
    }

    // Method 3: Menjumlahkan tiga bilangan integer
    public int add(int a, int b, int c) {
        return a + b + c; // hasil penjumlahan tiga integer
    }
}
