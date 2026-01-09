package RECORD;

import java.io.Serializable;

public class Barang implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int jumlah;
    
    public Barang(String kodeBarang, String namaBarang, double harga, int jumlah) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.jumlah = jumlah;
    }
    
    public double getSubtotal() {
        return harga * jumlah;
    }
    
    // Getters
    public String getKodeBarang() {
        return kodeBarang;
    }
    
    public String getNamaBarang() {
        return namaBarang;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    // Setters
    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }
    
    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    @Override
    public String toString() {
        return String.format("%-10s %-30s Rp%,12.0f %10d",
            kodeBarang, namaBarang, harga, jumlah);
    }
}