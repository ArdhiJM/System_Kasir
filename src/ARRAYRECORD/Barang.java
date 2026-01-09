package ARRAYRECORD;

public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;
    
    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }
    
    public String getKodeBarang() {
        return kodeBarang;
    }
    
    public String getNamaBarang() {
        return namaBarang;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public int getStok() {
        return stok;
    }
    
    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }
    
    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public void setStok(int stok) {
        this.stok = stok;
    }
    
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }
    
    public void tambahStok(int jumlah) {
        this.stok += jumlah;
    }
}