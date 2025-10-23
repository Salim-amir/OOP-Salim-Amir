package interfacee;

// Interface untuk metode pembayaran
public interface Payment {

    // Method abstrak: semua class turunan wajib mengimplementasikannya
    double pay(double amount);
}
