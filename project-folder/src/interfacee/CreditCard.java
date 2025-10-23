package interfacee;

// Implementasi pembayaran menggunakan kartu kredit
public class CreditCard implements Payment {

    // Implementasi method pay() untuk kartu kredit
    @Override
    public double pay(double amount) {
        double fee = amount * 0.02; // biaya tambahan 2%
        double total = amount + fee;
        System.out.println("Pembayaran kartu kredit sebesar: " + total);
        return total;
    }
}
