package TUGASBESAR;

import RECORD.Barang;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaksi implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nomorTransaksi;
    private Barang[] items;
    private int jumlahItem;
    private double totalSebelumDiskon;
    private Diskon diskon1;
    private double nominalDiskon1;
    private Diskon diskon2;
    private double nominalDiskon2;
    private double totalBayar;
    private LocalDateTime waktuTransaksi;
    private static final int MAX_ITEMS = 100;
    
    public Transaksi(String nomorTransaksi) {
        this.nomorTransaksi = nomorTransaksi;
        this.items = new Barang[MAX_ITEMS];
        this.jumlahItem = 0;
        this.totalSebelumDiskon = 0;
        this.diskon1 = null;
        this.nominalDiskon1 = 0;
        this.diskon2 = null;
        this.nominalDiskon2 = 0;
        this.totalBayar = 0;
        this.waktuTransaksi = LocalDateTime.now();
    }
    
    public void tambahItem(Barang barang) {
        if (jumlahItem < MAX_ITEMS) {
            items[jumlahItem++] = barang;
            hitungTotal();
        }
    }
    
    private void hitungTotal() {
        totalSebelumDiskon = 0;
        for (int i = 0; i < jumlahItem; i++) {
            if (items[i] != null) {
                totalSebelumDiskon += items[i].getSubtotal();
            }
        }
        
        // Hitung total setelah diskon
        totalBayar = totalSebelumDiskon - nominalDiskon1 - nominalDiskon2;
    }
    
    public boolean terapkanDiskon(Diskon diskon) {
        if (totalSebelumDiskon >= diskon.getMinimalBelanja()) {
            this.diskon1 = diskon;
            this.nominalDiskon1 = totalSebelumDiskon * (diskon.getPersenDiskon() / 100.0);
            hitungTotal();
            return true;
        }
        return false;
    }
    
    public void tambahDiskonKedua(Diskon diskon, double nominal) {
        this.diskon2 = diskon;
        this.nominalDiskon2 = nominal;
        hitungTotal();
    }
    
    public void tampilkanRingkasanLengkap() {
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(28) + "RINGKASAN TRANSAKSI" + " ".repeat(31) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ No. Transaksi: %-60s ║", nomorTransaksi));
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %-3s %-30s %5s %12s %15s ║", 
            "No", "Nama Barang", "Qty", "Harga", "Subtotal"));
        System.out.println("╠" + "═".repeat(78) + "╣");
        
        for (int i = 0; i < jumlahItem; i++) {
            if (items[i] != null) {
                System.out.println(String.format("║ %-3d %-30s %5d Rp%,10.0f Rp%,12.0f ║",
                    (i + 1),
                    items[i].getNamaBarang(),
                    items[i].getJumlah(),
                    items[i].getHarga(),
                    items[i].getSubtotal()));
            }
        }
        
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "Subtotal:", totalSebelumDiskon));
        
        if (diskon1 != null) {
            System.out.println(String.format("║ %58s -Rp%,14.0f ║", 
                "Diskon (" + diskon1.getNamaDiskon() + "):", nominalDiskon1));
        }
        
        if (diskon2 != null) {
            System.out.println(String.format("║ %58s -Rp%,14.0f ║", 
                "Diskon Member (" + diskon2.getNamaDiskon() + "):", nominalDiskon2));
        }
        
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "TOTAL BAYAR:", totalBayar));
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    public void cetakStrukDenganKembalian(double uangBayar) {
        double kembalian = uangBayar - totalBayar;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(32) + "STRUK PEMBAYARAN" + " ".repeat(30) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ Toko Serbaguna Universitas Informatika" + " ".repeat(39) + "║"));
        System.out.println(String.format("║ Tanggal: %-67s ║", waktuTransaksi.format(formatter)));
        System.out.println(String.format("║ No. Transaksi: %-62s ║", nomorTransaksi));
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %-3s %-30s %5s %12s %15s ║", 
            "No", "Nama Barang", "Qty", "Harga", "Subtotal"));
        System.out.println("╠" + "═".repeat(78) + "╣");
        
        for (int i = 0; i < jumlahItem; i++) {
            if (items[i] != null) {
                System.out.println(String.format("║ %-3d %-30s %5d Rp%,10.0f Rp%,12.0f ║",
                    (i + 1),
                    items[i].getNamaBarang(),
                    items[i].getJumlah(),
                    items[i].getHarga(),
                    items[i].getSubtotal()));
            }
        }
        
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "Subtotal:", totalSebelumDiskon));
        
        if (diskon1 != null) {
            System.out.println(String.format("║ %58s -Rp%,14.0f ║", 
                "Diskon (" + diskon1.getNamaDiskon() + "):", nominalDiskon1));
        }
        
        if (diskon2 != null) {
            System.out.println(String.format("║ %58s -Rp%,14.0f ║", 
                "Diskon Member (" + diskon2.getNamaDiskon() + "):", nominalDiskon2));
        }
        
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "TOTAL BAYAR:", totalBayar));
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "Uang Dibayar:", uangBayar));
        System.out.println(String.format("║ %58s Rp%,15.0f ║", 
            "Kembalian:", kembalian));
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println("║" + " ".repeat(25) + "Terima Kasih Atas Kunjungan Anda!" + " ".repeat(20) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    // Getters
    public String getNomorTransaksi() {
        return nomorTransaksi;
    }
    
    public Barang[] getItems() {
        return items;
    }
    
    public int getJumlahItem() {
        return jumlahItem;
    }
    
    public double getTotalSebelumDiskon() {
        return totalSebelumDiskon;
    }
    
    public double getNominalDiskon() {
        return nominalDiskon1;
    }
    
    public double getTotalDiskon() {
        return nominalDiskon1 + nominalDiskon2;
    }
    
    public double getTotalBayar() {
        return totalBayar;
    }
    
    public LocalDateTime getWaktuTransaksi() {
        return waktuTransaksi;
    }
    
    public Diskon getDiskon1() {
        return diskon1;
    }
    
    public Diskon getDiskon2() {
        return diskon2;
    }
}