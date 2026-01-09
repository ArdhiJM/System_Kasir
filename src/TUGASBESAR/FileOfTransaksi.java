package TUGASBESAR;

import RECORD.Barang;
import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileOfTransaksi {
    private static final String FILE_NAME = "transaksi.dat";
    
    public static void simpanTransaksi(Transaksi transaksi) {
        List<Transaksi> daftarTransaksi = bacaSemuaTransaksi();
        daftarTransaksi.add(transaksi);
        
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            for (Transaksi trx : daftarTransaksi) {
                oos.writeObject(trx);
            }
        } catch (IOException e) {
            System.out.println("✗ Error menyimpan transaksi: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static List<Transaksi> bacaSemuaTransaksi() {
        List<Transaksi> daftarTransaksi = new ArrayList<>();
        
        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            return daftarTransaksi;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(FILE_NAME))) {
            while (true) {
                try {
                    Transaksi transaksi = (Transaksi) ois.readObject();
                    daftarTransaksi.add(transaksi);
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("✗ Error membaca transaksi: " + e.getMessage());
            e.printStackTrace();
        }
        
        return daftarTransaksi;
    }
    
    public static void tampilkanRiwayatLengkap() {
        List<Transaksi> daftarTransaksi = bacaSemuaTransaksi();
        
        if (daftarTransaksi.isEmpty()) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("                    RIWAYAT TRANSAKSI");
            System.out.println("=".repeat(80));
            System.out.println("Belum ada transaksi yang tercatat.");
            System.out.println("=".repeat(80));
            return;
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        double totalPendapatan = 0;
        double totalDiskonDiberikan = 0;
        int totalTransaksi = daftarTransaksi.size();
        
        System.out.println("\n" + "╔" + "═".repeat(98) + "╗");
        System.out.println("║" + " ".repeat(38) + "RIWAYAT & LAPORAN TRANSAKSI" + " ".repeat(33) + "║");
        System.out.println("╠" + "═".repeat(98) + "╣");
        System.out.println(String.format("║ %-12s %-19s %-8s %-15s %-15s %-15s ║",
            "No. Trx", "Tanggal", "Item", "Subtotal", "Diskon", "Total"));
        System.out.println("╠" + "═".repeat(98) + "╣");
        
        for (Transaksi trx : daftarTransaksi) {
            totalPendapatan += trx.getTotalBayar();
            totalDiskonDiberikan += trx.getTotalDiskon();
            
            System.out.println(String.format("║ %-12s %-19s %-8d Rp%,12.0f Rp%,12.0f Rp%,12.0f ║",
                trx.getNomorTransaksi(),
                trx.getWaktuTransaksi().format(formatter),
                trx.getJumlahItem(),
                trx.getTotalSebelumDiskon(),
                trx.getTotalDiskon(),
                trx.getTotalBayar()));
            
            // Detail items (optional, bisa di-comment jika terlalu panjang)
            Barang[] items = trx.getItems();
            for (int i = 0; i < trx.getJumlahItem(); i++) {
                if (items[i] != null) {
                    System.out.println(String.format("║    • %-30s %3dx Rp%,10.0f = Rp%,12.0f" + " ".repeat(16) + "║",
                        items[i].getNamaBarang(),
                        items[i].getJumlah(),
                        items[i].getHarga(),
                        items[i].getSubtotal()));
                }
            }
            
            // Info diskon jika ada
            if (trx.getDiskon1() != null) {
                System.out.println(String.format("║    ✓ Diskon: %-50s" + " ".repeat(33) + "║",
                    trx.getDiskon1().getNamaDiskon()));
            }
            if (trx.getDiskon2() != null) {
                System.out.println(String.format("║    ✓ Diskon Member: %-50s" + " ".repeat(26) + "║",
                    trx.getDiskon2().getNamaDiskon()));
            }
            
            System.out.println("╠" + "─".repeat(98) + "╣");
        }
        
        System.out.println("╠" + "═".repeat(98) + "╣");
        System.out.println("║" + " ".repeat(42) + "RINGKASAN LAPORAN" + " ".repeat(39) + "║");
        System.out.println("╠" + "═".repeat(98) + "╣");
        System.out.println(String.format("║ %-70s : %23d ║", 
            "Total Transaksi", totalTransaksi));
        System.out.println(String.format("║ %-70s : Rp%,20.0f ║", 
            "Total Pendapatan Kotor (sebelum diskon)", 
            totalPendapatan + totalDiskonDiberikan));
        System.out.println(String.format("║ %-70s : Rp%,20.0f ║", 
            "Total Diskon Diberikan", totalDiskonDiberikan));
        System.out.println("╠" + "═".repeat(98) + "╣");
        System.out.println(String.format("║ %-70s : Rp%,20.0f ║", 
            "TOTAL PENDAPATAN BERSIH", totalPendapatan));
        System.out.println("╠" + "═".repeat(98) + "╣");
        
        if (totalTransaksi > 0) {
            double rataRata = totalPendapatan / totalTransaksi;
            System.out.println(String.format("║ %-70s : Rp%,20.0f ║", 
                "Rata-rata per Transaksi", rataRata));
            System.out.println("╠" + "═".repeat(98) + "╣");
        }
        
        System.out.println("║" + " ".repeat(30) + "Terima kasih telah menggunakan sistem kami!" + " ".repeat(25) + "║");
        System.out.println("╚" + "═".repeat(98) + "╝");
    }
    
    public static void tampilkanRingkasanSingkat() {
        List<Transaksi> daftarTransaksi = bacaSemuaTransaksi();
        
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                    RIWAYAT TRANSAKSI");
        System.out.println("=".repeat(70));
        System.out.println(String.format("%-15s %-20s %-10s %-20s",
            "No. Transaksi", "Tanggal", "Items", "Total"));
        System.out.println("-".repeat(70));
        
        for (Transaksi trx : daftarTransaksi) {
            System.out.println(String.format("%-15s %-20s %-10d Rp%,15.0f",
                trx.getNomorTransaksi(),
                trx.getWaktuTransaksi().format(formatter),
                trx.getJumlahItem(),
                trx.getTotalBayar()));
        }
        
        System.out.println("=".repeat(70));
    }
}