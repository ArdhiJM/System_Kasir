package TUGASBESAR;

import java.io.Serializable;

public class Diskon implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String kodeDiskon;
    private String namaDiskon;
    private double persenDiskon;
    private double minimalBelanja;
    private boolean aktif;
    
    public Diskon(String kodeDiskon, String namaDiskon, double persenDiskon, double minimalBelanja) {
        this.kodeDiskon = kodeDiskon;
        this.namaDiskon = namaDiskon;
        this.persenDiskon = persenDiskon;
        this.minimalBelanja = minimalBelanja;
        this.aktif = true; // Default aktif saat dibuat
    }
    
    // Getters
    public String getKodeDiskon() {
        return kodeDiskon;
    }
    
    public String getNamaDiskon() {
        return namaDiskon;
    }
    
    public double getPersenDiskon() {
        return persenDiskon;
    }
    
    public double getMinimalBelanja() {
        return minimalBelanja;
    }
    
    public boolean isAktif() {
        return aktif;
    }
    
    // Setters
    public void setKodeDiskon(String kodeDiskon) {
        this.kodeDiskon = kodeDiskon;
    }
    
    public void setNamaDiskon(String namaDiskon) {
        this.namaDiskon = namaDiskon;
    }
    
    public void setPersenDiskon(double persenDiskon) {
        this.persenDiskon = persenDiskon;
    }
    
    public void setMinimalBelanja(double minimalBelanja) {
        this.minimalBelanja = minimalBelanja;
    }
    
    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }
    
    @Override
    public String toString() {
        String status = aktif ? "AKTIF" : "NONAKTIF";
        return String.format("%-10s %-25s %.0f%% %15s Rp%,12.0f %12s",
            kodeDiskon, 
            namaDiskon, 
            persenDiskon,
            "",
            minimalBelanja,
            status);
    }
}