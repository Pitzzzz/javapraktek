import java.util.Scanner;

public class ProdukTester {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int tempNomor;
        String tempNama;
        int tempJumlah;
        double tempHarga;

        // === Input untuk p1 ===
        System.out.print("Masukkan nomor item p1: ");
        tempNomor = in.nextInt();
        in.nextLine(); // clear buffer
        System.out.print("Masukkan nama produk p1: ");
        tempNama = in.nextLine();
        System.out.print("Masukkan jumlah produk p1: ");
        tempJumlah = in.nextInt();
        System.out.print("Masukkan harga produk p1: ");
        tempHarga = in.nextDouble();

        Produk p1 = new Produk(tempNomor, tempNama, tempJumlah, tempHarga);

        // === Input untuk p2 ===
        in.nextLine(); // buang buffer agar bisa input nama
        System.out.print("Masukkan nomor item p2: ");
        tempNomor = in.nextInt();
        in.nextLine();
        System.out.print("Masukkan nama produk p2: ");
        tempNama = in.nextLine();
        System.out.print("Masukkan jumlah produk p2: ");
        tempJumlah = in.nextInt();
        System.out.print("Masukkan harga produk p2: ");
        tempHarga = in.nextDouble();

        Produk p2 = new Produk(tempNomor, tempNama, tempJumlah, tempHarga);

        // Produk lain secara hardcode
        Produk p3 = new Produk(3, "Snuff - Slipknot", 8, 160000.0);
        Produk p4 = new Produk(4, "Forgotten - The Plot In You", 12, 140000.0);
        Produk p5 = new Produk(5, "Stand by me - Oasis", 15, 130000.0);
        Produk p6 = new Produk(6, "2112 - Reality Club", 20, 120000.0);

        // Set p6 jadi dihentikan
        p6.setAktif(false);

        // Tampilkan semua
        System.out.println("\n=== DAFTAR PRODUK ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);

        // Tutup scanner
        in.close();
    }
}
