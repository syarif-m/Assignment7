public abstract class Kue {
    String nama;
    double harga;
    public Kue(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }
    public double hitungHarga() {
        return harga;
    }
    public String getNama() {
        return nama;
    }
    public String toString() {
        return String.format("%s: Rp %,.2f", nama, harga);
    }
    
}
class KuePesanan extends Kue {
    private double berat;
    public KuePesanan(String nama, double harga, double berat) {
        super(nama, harga);
        this.berat = berat;
    }
    public double getBerat() {
        return berat;
    }
    @Override
    public double hitungHarga() {
        return super.hitungHarga() * berat;
    }
    @Override
    public String toString() {
        return String.format("%s: Rp %,.2f (Berat: %.2f kg)", nama, hitungHarga(), berat);
    }
}
class KueJadi extends Kue {
    private double jumlah;
    public KueJadi(String nama, double harga, double jumlah) {
        super(nama, harga);
        this.jumlah = jumlah;
    }
    public double getJumlah() {
        return jumlah;
    }
    @Override
    public double hitungHarga() {
        return super.hitungHarga() * jumlah * 2;
    }
    @Override
    public String toString() {        return String.format("%s: Rp %,.2f (Jumlah: %.0f)", nama, hitungHarga(), jumlah);
    }
}
class MainKue {
    public static void main(String[] args) {
        double totalHarga = 0;
        double totalBerat = 0;
        double totalJumlah = 0;
        double hargaTotalP = 0;
        double hargaTotalJ = 0;
        System.out.println("============== Array Kue ===============\n");
        Kue[] Arraykue = new Kue[20];
        for (int i = 0; i < Arraykue.length; i++) {
            if (i % 2 == 0) {
                Arraykue[i] = new KuePesanan("Kue Pesanan " + (i + 1), 10000, 1.5);
            } else {
                Arraykue[i] = new KueJadi("Kue Jadi " + (i + 1), 12000, 2);
            }
        }
        
        for (Kue kue : Arraykue) {
            System.out.println(kue.toString());
            totalHarga += kue.hitungHarga();
            totalBerat += (kue instanceof KuePesanan)? ((KuePesanan) kue).getBerat() : 0;
            totalJumlah += (kue instanceof KueJadi)? ((KueJadi) kue).getJumlah() : 0;
            hargaTotalP += (kue instanceof KuePesanan)? kue.hitungHarga() : 0;
            hargaTotalJ += (kue instanceof KueJadi)? kue.hitungHarga() : 0;
            
        }
        System.out.println("\n============== Kalkulasi ===============\n");
        System.out.println("Total Harga: Rp " + String.format("%,.2f", totalHarga));
        System.out.println("Harga & Berat Total Kue Pesanan: Rp " + String.format("%,.2f", hargaTotalP) + " & " + String.format("%.2f", totalBerat) + " kg");
        System.out.println("Harga & Jumlah Total Kue Jadi: Rp " + String.format("%,.2f", hargaTotalJ) + " & " + String.format("%.0f", totalJumlah));
        if (hargaTotalP > hargaTotalJ) {
            System.out.println("Kue Pesanan memiliki harga akhir yang paling tinggi.");
        } else if (hargaTotalP < hargaTotalJ) {
            System.out.println("Kue Jadi memiliki harga akhir yang paling tinggi.");
        } else {
            System.out.println("Harga total Kue Pesanan dan Kue Jadi sama.");
        }
        
        
    }
}
    
        