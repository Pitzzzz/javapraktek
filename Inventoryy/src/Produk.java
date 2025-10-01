public class Produk {

    // Deklarasi field instance
    private int nomor;          // nomor seri = angka
    private String nama;        // nama produk = huruf
    private int jumlah;         // jumlah produk = angka
    private double harga;       // harga barang = angka desimal
    private boolean aktif; //status produk, apakah barang aktif (true) atau tidak/diberhentikan(false)

    // Konstruktor default
    public Produk() {
        this.nomor = 0;
        this.nama = "Belum Ada Namaa";
        this.jumlah = 0;
        this.harga = 0.0;
        this.aktif = true;
    }

    // Konstruktor dengan parameter
    public Produk(int nomor, String nama, int jumlah, double harga) {
        this.nomor = nomor;
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = harga;
        this.aktif = true;
    }

    
    public int getNomor() {
        return nomor;
    }

    public void setNomor(int nomor) {
        this.nomor = nomor;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }


    public double getNilaiPersediaan() {
        return jumlah * harga;
    }
    
    @Override
    public String toString() {
        return "Nomor Item       : " + nomor + "\n"
             + "Nama             : " + nama + "\n"
             + "Jumlah Tersedia  : " + jumlah + "\n"
             + "Harga            : " + harga + "\n"
             + "Nilai Persediaan : " + getNilaiPersediaan() + "\n"
             + "Status Produk    : " + (aktif ? "Aktif" : "Dihentikan") + "\n";
    }
}