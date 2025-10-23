package interfacee;

// Implementasi pembayaran tunai
public class Cash implements Payment {

    // Implementasi method pay() untuk pembayaran tunai
    @Override
    public double pay(double amount) {
        System.out.println("Pembayaran tunai sebesar: " + amount);
        return amount; // tidak ada tambahan biaya
    }
}
