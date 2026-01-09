package ARRAY;

import java.io.Serializable;

public class Array implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;
    
    public Array(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }
    
    public void kurangiStok(int jumlah) {
        if (stok >= jumlah) {
            stok -= jumlah;
        }
    }
    
    public void tambahStok(int jumlah) {
        stok += jumlah;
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
    
    public int getStok() {
        return stok;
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
    
    public void setStok(int stok) {
        this.stok = stok;
    }
    
    @Override
    public String toString() {
        return String.format("%-10s %-30s Rp%,12.0f %10d",
            kodeBarang, namaBarang, harga, stok);
    }
}