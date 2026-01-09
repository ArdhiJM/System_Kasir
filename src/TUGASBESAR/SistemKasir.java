package TUGASBESAR;

import ARRAY.Array;
import RECORD.Barang;
import java.util.Scanner;

public class SistemKasir {
    private ArrBarang arrBarang;
    private ArrDiskon arrDiskon;
    private Scanner scanner;
    private int nomorTransaksi;
    
    public SistemKasir() {
        arrBarang = FileOfBarang.bacaBarang();
        arrDiskon = FileOfDiskon.bacaDiskon();
        scanner = new Scanner(System.in);
        nomorTransaksi = 1001;
    }
    
    public void jalankan() {
        boolean running = true;
        
        tampilkanHeader();
        
        while (running) {
            tampilkanMenu();
            int pilihan = inputAngka("Pilih menu: ");
            
            switch (pilihan) {
                case 1:
                    transaksi();
                    break;
                case 2:
                    lihatDaftarBarang();
                    break;
                case 3:
                    tambahBarang();
                    break;
                case 4:
                    hapusBarang();
                    break;
                case 5:
                    updateStok();
                    break;
                case 6:
                    menuDiskon();
                    break;
                case 7:
                    FileOfTransaksi.tampilkanRiwayatLengkap();
                    break;
                case 0:
                    FileOfBarang.simpanBarang(arrBarang);
                    FileOfDiskon.simpanDiskon(arrDiskon);
                    System.out.println("\n" + "=".repeat(60));
                    System.out.println("        Terima kasih telah menggunakan aplikasi!");
                    System.out.println("                  Sampai jumpa!");
                    System.out.println("=".repeat(60));
                    running = false;
                    break;
                default:
                    System.out.println("✗ Pilihan tidak valid!");
            }
            
            if (running && pilihan != 0) {
                System.out.println("\nTekan ENTER untuk melanjutkan...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private void tampilkanHeader() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("║                                                          ║");
        System.out.println("║          SISTEM KASIR TOKO SERBAGUNA                     ║");
        System.out.println("║              UNIVERSITAS INFORMATIKA                     ║");
        System.out.println("║                                                          ║");
        System.out.println("=".repeat(60));
    }
    
    private void tampilkanMenu() {
        System.out.println("\n" + "╔" + "═".repeat(58) + "╗");
        System.out.println("║" + " ".repeat(20) + "MENU UTAMA" + " ".repeat(28) + "║");
        System.out.println("╠" + "═".repeat(58) + "╣");
        System.out.println("║  1. Transaksi Baru                                       ║");
        System.out.println("║  2. Lihat Daftar Barang                                  ║");
        System.out.println("║  3. Tambah Barang Baru                                   ║");
        System.out.println("║  4. Hapus Barang                                         ║");
        System.out.println("║  5. Update Stok Barang                                   ║");
        System.out.println("║  6. Kelola Diskon                                        ║");
        System.out.println("║  7. Lihat Riwayat & Laporan Transaksi                    ║");
        System.out.println("║  0. Keluar                                               ║");
        System.out.println("╚" + "═".repeat(58) + "╝");
    }
    
    // ==================== MENU DISKON ====================
    private void menuDiskon() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "╔" + "═".repeat(58) + "╗");
            System.out.println("║" + " ".repeat(20) + "MENU DISKON" + " ".repeat(27) + "║");
            System.out.println("╠" + "═".repeat(58) + "╣");
            System.out.println("║  1. Lihat Daftar Diskon                                  ║");
            System.out.println("║  2. Tambah Diskon Baru                                   ║");
            System.out.println("║  3. Update Diskon                                        ║");
            System.out.println("║  4. Hapus Diskon                                         ║");
            System.out.println("║  5. Aktifkan/Nonaktifkan Diskon                          ║");
            System.out.println("║  0. Kembali ke Menu Utama                                ║");
            System.out.println("╚" + "═".repeat(58) + "╝");
            
            int pilihan = inputAngka("Pilih menu: ");
            
            switch (pilihan) {
                case 1:
                    lihatDaftarDiskon();
                    break;
                case 2:
                    tambahDiskon();
                    break;
                case 3:
                    updateDiskon();
                    break;
                case 4:
                    hapusDiskon();
                    break;
                case 5:
                    toggleDiskon();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("✗ Pilihan tidak valid!");
            }
            
            if (running && pilihan != 0) {
                System.out.println("\nTekan ENTER untuk melanjutkan...");
                scanner.nextLine();
            }
        }
    }
    
    private void lihatDaftarDiskon() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                        DAFTAR DISKON");
        System.out.println("=".repeat(80));
        System.out.println(String.format("%-10s %-25s %-8s %-20s %-12s",
            "Kode", "Nama Diskon", "Diskon", "Minimal Belanja", "Status"));
        System.out.println("-".repeat(80));
        
        Diskon[] daftarDiskon = arrDiskon.getDaftarDiskon();
        if (daftarDiskon.length == 0) {
            System.out.println("Tidak ada diskon dalam database.");
        } else {
            for (Diskon diskon : daftarDiskon) {
                if (diskon != null) {
                    System.out.println(diskon);
                }
            }
        }
        System.out.println("=".repeat(80));
    }
    
    private void tambahDiskon() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  TAMBAH DISKON BARU");
        System.out.println("=".repeat(60));
        
        System.out.print("Kode Diskon: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        if (arrDiskon.cariDiskon(kode) != null) {
            System.out.println("✗ Kode diskon '" + kode + "' sudah ada!");
            return;
        }
        
        System.out.print("Nama Diskon: ");
        String nama = scanner.nextLine().trim();
        
        if (nama.isEmpty()) {
            System.out.println("✗ Nama diskon tidak boleh kosong!");
            return;
        }
        
        double persen = inputDouble("Persentase Diskon (%): ");
        if (persen <= 0 || persen > 100) {
            System.out.println("✗ Persentase harus antara 0-100!");
            return;
        }
        
        double minimal = inputDouble("Minimal Belanja: Rp");
        if (minimal < 0) {
            System.out.println("✗ Minimal belanja tidak boleh negatif!");
            return;
        }
        
        arrDiskon.tambahDiskon(new Diskon(kode, nama, persen, minimal));
        FileOfDiskon.simpanDiskon(arrDiskon);
        
        System.out.println("\n✓ Diskon berhasil ditambahkan!");
        System.out.println("  Kode: " + kode);
        System.out.println("  Nama: " + nama);
        System.out.println("  Diskon: " + persen + "%");
        System.out.println("  Minimal Belanja: Rp" + String.format("%,d", (int)minimal));
    }
    
    private void updateDiskon() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    UPDATE DISKON");
        System.out.println("=".repeat(60));
        
        lihatDaftarDiskon();
        
        System.out.print("\nMasukkan Kode Diskon yang akan diupdate: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        Diskon diskon = arrDiskon.cariDiskon(kode);
        
        if (diskon == null) {
            System.out.println("✗ Diskon dengan kode '" + kode + "' tidak ditemukan!");
            return;
        }
        
        System.out.println("\nData diskon saat ini:");
        System.out.println("  Nama: " + diskon.getNamaDiskon());
        System.out.println("  Persentase: " + diskon.getPersenDiskon() + "%");
        System.out.println("  Minimal Belanja: Rp" + String.format("%,d", (int)diskon.getMinimalBelanja()));
        
        System.out.println("\nMasukkan data baru (tekan ENTER untuk tidak mengubah):");
        
        System.out.print("Nama Diskon baru: ");
        String nama = scanner.nextLine().trim();
        if (!nama.isEmpty()) {
            diskon.setNamaDiskon(nama);
        }
        
        System.out.print("Persentase baru (%): ");
        String persenStr = scanner.nextLine().trim();
        if (!persenStr.isEmpty()) {
            try {
                double persen = Double.parseDouble(persenStr);
                if (persen > 0 && persen <= 100) {
                    diskon.setPersenDiskon(persen);
                } else {
                    System.out.println("✗ Persentase harus antara 0-100!");
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Input persentase tidak valid!");
            }
        }
        
        System.out.print("Minimal Belanja baru: Rp");
        String minimalStr = scanner.nextLine().trim();
        if (!minimalStr.isEmpty()) {
            try {
                double minimal = Double.parseDouble(minimalStr);
                if (minimal >= 0) {
                    diskon.setMinimalBelanja(minimal);
                } else {
                    System.out.println("✗ Minimal belanja tidak boleh negatif!");
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Input minimal belanja tidak valid!");
            }
        }
        
        FileOfDiskon.simpanDiskon(arrDiskon);
        System.out.println("\n✓ Diskon berhasil diupdate!");
    }
    
    private void hapusDiskon() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    HAPUS DISKON");
        System.out.println("=".repeat(60));
        
        lihatDaftarDiskon();
        
        System.out.print("\nMasukkan Kode Diskon yang akan dihapus: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        Diskon diskon = arrDiskon.cariDiskon(kode);
        
        if (diskon != null) {
            System.out.println("\nDiskon yang akan dihapus:");
            System.out.println("  Kode: " + diskon.getKodeDiskon());
            System.out.println("  Nama: " + diskon.getNamaDiskon());
            System.out.println("  Diskon: " + diskon.getPersenDiskon() + "%");
            
            System.out.print("\nApakah Anda yakin? (Y/N): ");
            String konfirmasi = scanner.nextLine().trim().toUpperCase();
            
            if (konfirmasi.equals("Y")) {
                arrDiskon.hapusDiskon(kode);
                FileOfDiskon.simpanDiskon(arrDiskon);
                System.out.println("✓ Diskon berhasil dihapus!");
            } else {
                System.out.println("✗ Penghapusan dibatalkan.");
            }
        } else {
            System.out.println("✗ Diskon dengan kode '" + kode + "' tidak ditemukan!");
        }
    }
    
    private void toggleDiskon() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              AKTIFKAN/NONAKTIFKAN DISKON");
        System.out.println("=".repeat(60));
        
        lihatDaftarDiskon();
        
        System.out.print("\nMasukkan Kode Diskon: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        Diskon diskon = arrDiskon.cariDiskon(kode);
        
        if (diskon != null) {
            diskon.setAktif(!diskon.isAktif());
            FileOfDiskon.simpanDiskon(arrDiskon);
            
            String status = diskon.isAktif() ? "DIAKTIFKAN" : "DINONAKTIFKAN";
            System.out.println("✓ Diskon '" + diskon.getNamaDiskon() + "' berhasil " + status + "!");
        } else {
            System.out.println("✗ Diskon dengan kode '" + kode + "' tidak ditemukan!");
        }
    }
    
    // ==================== TRANSAKSI DENGAN FITUR BARU ====================
    private void transaksi() {
        Transaksi transaksi = new Transaksi(String.format("TRX%05d", nomorTransaksi++));
        boolean lanjut = true;
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    TRANSAKSI BARU");
        System.out.println("=".repeat(60));
        
        while (lanjut) {
            lihatDaftarBarang();
            
            System.out.println("\n[Pilihan: ketik '0' untuk selesai belanja]");
            System.out.print("Masukkan Kode/Nama Barang: ");
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("✗ Input tidak boleh kosong!");
                continue;
            }
            
            if (input.equals("0")) {
                break;
            }
            
            // FITUR BARU: Cari berdasarkan kode atau nama
            Array barang = cariBarangByKodeOrNama(input);
            
            if (barang == null) {
                System.out.println("✗ Barang dengan kode/nama '" + input + "' tidak ditemukan!");
                continue;
            }
            
            System.out.println("\n✓ Barang ditemukan:");
            System.out.println("  Kode  : " + barang.getKodeBarang());
            System.out.println("  Nama  : " + barang.getNamaBarang());
            System.out.println("  Harga : Rp" + String.format("%,d", (int)barang.getHarga()));
            System.out.println("  Stok  : " + barang.getStok());
            
            int jumlah = inputAngka("\nMasukkan jumlah: ");
            
            if (jumlah <= 0) {
                System.out.println("✗ Jumlah harus lebih dari 0!");
                continue;
            }
            
            if (jumlah > barang.getStok()) {
                System.out.println("✗ Stok tidak mencukupi! Stok tersedia: " + barang.getStok());
                continue;
            }
            
            // Cek apakah barang sudah ada di keranjang
            boolean sudahAda = false;
            Barang[] items = transaksi.getItems();
            for (int i = 0; i < transaksi.getJumlahItem(); i++) {
                if (items[i] != null && items[i].getKodeBarang().equals(barang.getKodeBarang())) {
                    // Barang sudah ada, tambahkan qty
                    int qtyBaru = items[i].getJumlah() + jumlah;
                    if (qtyBaru > barang.getStok() + items[i].getJumlah()) {
                        System.out.println("✗ Stok tidak mencukupi! Stok tersedia: " + 
                            (barang.getStok() + items[i].getJumlah()));
                        sudahAda = true;
                        break;
                    }
                    items[i].setJumlah(qtyBaru);
                    barang.kurangiStok(jumlah);
                    System.out.println("✓ Jumlah item diperbarui! Qty baru: " + qtyBaru);
                    sudahAda = true;
                    break;
                }
            }
            
            if (!sudahAda) {
                transaksi.tambahItem(new Barang(
                    barang.getKodeBarang(),
                    barang.getNamaBarang(),
                    barang.getHarga(),
                    jumlah
                ));
                barang.kurangiStok(jumlah);
                System.out.println("✓ Item berhasil ditambahkan ke keranjang!");
            }
            
            // Tampilkan isi keranjang
            tampilkanKeranjang(transaksi);
        }
        
        if (transaksi.getJumlahItem() > 0) {
            // Tampilkan ringkasan
            transaksi.tampilkanRingkasanLengkap();
            
            // FITUR BARU: Tanyakan apakah punya member
            System.out.print("\nApakah pelanggan memiliki kartu member? (Y/N): ");
            String punyaMember = scanner.nextLine().trim().toUpperCase();
            boolean isMember = punyaMember.equals("Y");
            
            // FITUR BARU: Tanyakan apakah mau pakai diskon
            System.out.print("\nGunakan kode diskon? (Y/N): ");
            String pakaiDiskon = scanner.nextLine().trim().toUpperCase();
            
            if (pakaiDiskon.equals("Y")) {
                prosesDiskon(transaksi, isMember);
            } else {
                System.out.println("✓ Transaksi tanpa diskon.");
            }
            
            // Tampilkan ringkasan final setelah diskon
            transaksi.tampilkanRingkasanLengkap();
            
            System.out.print("\nProses pembayaran? (Y/N): ");
            String konfirmasi = scanner.nextLine().trim().toUpperCase();
            
            if (konfirmasi.equals("Y")) {
                System.out.println("\nTotal yang harus dibayar: Rp" + 
                    String.format("%,d", (int)transaksi.getTotalBayar()));
                
                double uangBayar = inputDouble("Masukkan jumlah uang: Rp");
                
                while (uangBayar < transaksi.getTotalBayar()) {
                    System.out.println("✗ Uang tidak cukup! Kurang Rp" + 
                        String.format("%,d", (int)(transaksi.getTotalBayar() - uangBayar)));
                    uangBayar = inputDouble("Masukkan jumlah uang: Rp");
                }
                
                transaksi.cetakStrukDenganKembalian(uangBayar);
                FileOfTransaksi.simpanTransaksi(transaksi);
                FileOfBarang.simpanBarang(arrBarang);
                
                System.out.println("\n✓ Transaksi berhasil!");
            } else {
                // Kembalikan stok
                Barang[] items = transaksi.getItems();
                for (Barang item : items) {
                    if (item != null) {
                        arrBarang.updateStok(item.getKodeBarang(), item.getJumlah());
                    }
                }
                System.out.println("✗ Transaksi dibatalkan.");
            }
        } else {
            System.out.println("✗ Tidak ada item dalam keranjang. Transaksi dibatalkan.");
        }
    }
    
    // FITUR BARU: Method untuk mencari barang berdasarkan kode atau nama
    private Array cariBarangByKodeOrNama(String keyword) {
        keyword = keyword.toLowerCase();
        
        // Cari berdasarkan kode dulu (case insensitive)
        Array barang = arrBarang.cariBarang(keyword.toUpperCase());
        if (barang != null) {
            return barang;
        }
        
        // Jika tidak ketemu, cari berdasarkan nama (partial match)
        Array[] daftarBarang = arrBarang.getDaftarBarang();
        for (Array item : daftarBarang) {
            if (item != null && item.getNamaBarang().toLowerCase().contains(keyword)) {
                return item;
            }
        }
        
        return null;
    }
    
    // FITUR BARU: Method untuk memproses diskon (dengan support member dan 2 diskon)
    private void prosesDiskon(Transaksi transaksi, boolean isMember) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("              DISKON YANG TERSEDIA");
        System.out.println("=".repeat(70));
        
        Diskon[] diskonAktif = arrDiskon.getDaftarDiskonAktif();
        boolean adaDiskonValid = false;
        
        for (Diskon d : diskonAktif) {
            if (d != null && transaksi.getTotalSebelumDiskon() >= d.getMinimalBelanja()) {
                System.out.println(String.format("  %-10s - %-25s (%.0f%%) - Min. Rp%,10d",
                    d.getKodeDiskon(), d.getNamaDiskon(), d.getPersenDiskon(), 
                    (int)d.getMinimalBelanja()));
                adaDiskonValid = true;
            }
        }
        
        if (!adaDiskonValid) {
            System.out.println("  Tidak ada diskon yang dapat digunakan untuk transaksi ini.");
            System.out.println("  (Total belanja Anda: Rp" + String.format("%,d", 
                (int)transaksi.getTotalSebelumDiskon()) + ")");
            System.out.println("=".repeat(70));
            return;
        }
        
        System.out.println("=".repeat(70));
        
        // Diskon pertama
        System.out.print("Masukkan kode diskon pertama (atau ENTER untuk tidak pakai): ");
        String kodeDiskon1 = scanner.nextLine().trim().toUpperCase();
        
        if (!kodeDiskon1.isEmpty()) {
            Diskon diskon1 = arrDiskon.cariDiskon(kodeDiskon1);
            
            if (diskon1 == null) {
                System.out.println("✗ Kode diskon tidak ditemukan!");
            } else if (!diskon1.isAktif()) {
                System.out.println("✗ Diskon ini tidak aktif!");
            } else if (transaksi.terapkanDiskon(diskon1)) {
                System.out.println("✓ Diskon pertama berhasil diterapkan!");
                System.out.println("  Hemat: Rp" + String.format("%,d", 
                    (int)transaksi.getNominalDiskon()));
            } else {
                System.out.println("✗ Diskon tidak dapat diterapkan!");
                System.out.println("  Minimal belanja: Rp" + String.format("%,d", 
                    (int)diskon1.getMinimalBelanja()));
            }
        }
        
        // Diskon member (diskon kedua)
        if (isMember) {
            System.out.println("\n[INFO] Pelanggan adalah member, dapat menggunakan diskon kedua!");
            System.out.print("Masukkan kode diskon kedua untuk member (atau ENTER untuk skip): ");
            String kodeDiskon2 = scanner.nextLine().trim().toUpperCase();
            
            if (!kodeDiskon2.isEmpty()) {
                if (kodeDiskon2.equals(kodeDiskon1)) {
                    System.out.println("✗ Tidak bisa menggunakan kode diskon yang sama!");
                } else {
                    Diskon diskon2 = arrDiskon.cariDiskon(kodeDiskon2);
                    
                    if (diskon2 == null) {
                        System.out.println("✗ Kode diskon tidak ditemukan!");
                    } else if (!diskon2.isAktif()) {
                        System.out.println("✗ Diskon ini tidak aktif!");
                    } else {
                        // Terapkan diskon kedua berdasarkan total setelah diskon pertama
                        double totalSetelahDiskon1 = transaksi.getTotalBayar();
                        if (totalSetelahDiskon1 >= diskon2.getMinimalBelanja()) {
                            double nominalDiskon2 = totalSetelahDiskon1 * (diskon2.getPersenDiskon() / 100.0);
                            transaksi.tambahDiskonKedua(diskon2, nominalDiskon2);
                            System.out.println("✓ Diskon member berhasil diterapkan!");
                            System.out.println("  Hemat tambahan: Rp" + String.format("%,d", 
                                (int)nominalDiskon2));
                            System.out.println("  Total hemat: Rp" + String.format("%,d", 
                                (int)(transaksi.getNominalDiskon() + nominalDiskon2)));
                        } else {
                            System.out.println("✗ Diskon kedua tidak dapat diterapkan!");
                            System.out.println("  Minimal belanja: Rp" + String.format("%,d", 
                                (int)diskon2.getMinimalBelanja()));
                        }
                    }
                }
            }
        }
    }
    
    private void tampilkanKeranjang(Transaksi transaksi) {
        System.out.println("\n" + "┌" + "─".repeat(78) + "┐");
        System.out.println("│" + " ".repeat(28) + "ISI KERANJANG" + " ".repeat(37) + "│");
        System.out.println("├" + "─".repeat(78) + "┤");
        System.out.println(String.format("│ %-3s %-25s %5s %12s %15s │", 
            "No", "Nama Barang", "Qty", "Harga", "Subtotal"));
        System.out.println("├" + "─".repeat(78) + "┤");
        
        Barang[] items = transaksi.getItems();
        double total = 0;
        
        for (int i = 0; i < transaksi.getJumlahItem(); i++) {
            if (items[i] != null) {
                double subtotal = items[i].getSubtotal();
                total += subtotal;
                System.out.println(String.format("│ %-3d %-25s %5d Rp%,10.0f Rp%,12.0f │",
                    (i + 1),
                    items[i].getNamaBarang(),
                    items[i].getJumlah(),
                    items[i].getHarga(),
                    subtotal));
            }
        }
        
        System.out.println("├" + "─".repeat(78) + "┤");
        System.out.println(String.format("│ %63s Rp%,12.0f │", "TOTAL:", total));
        System.out.println("└" + "─".repeat(78) + "┘");
    }
    
    // ==================== FITUR BARANG ====================
    private void lihatDaftarBarang() {
        System.out.println("\n" + "=".repeat(75));
        System.out.println("                        DAFTAR BARANG");
        System.out.println("=".repeat(75));
        System.out.println(String.format("%-10s %-30s %-15s %-10s", 
            "Kode", "Nama Barang", "Harga", "Stok"));
        System.out.println("-".repeat(75));
        
        Array[] daftarBarang = arrBarang.getDaftarBarang();
        if (daftarBarang.length == 0) {
            System.out.println("Tidak ada barang dalam database.");
        } else {
            for (Array barang : daftarBarang) {
                if (barang != null) {
                    System.out.println(barang);
                }
            }
        }
        System.out.println("=".repeat(75));
    }
    
    private void tambahBarang() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  TAMBAH BARANG BARU");
        System.out.println("=".repeat(60));
        
        System.out.print("Kode Barang: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        if (arrBarang.cariBarang(kode) != null) {
            System.out.println("✗ Kode barang '" + kode + "' sudah ada!");
            return;
        }
        
        System.out.print("Nama Barang: ");
        String nama = scanner.nextLine().trim();
        
        if (nama.isEmpty()) {
            System.out.println("✗ Nama barang tidak boleh kosong!");
            return;
        }
        
        double harga = inputDouble("Harga: Rp");
        if (harga <= 0) {
            System.out.println("✗ Harga harus lebih dari 0!");
            return;
        }
        
        int stok = inputAngka("Stok awal: ");
        if (stok < 0) {
            System.out.println("✗ Stok tidak boleh negatif!");
            return;
        }
        
        arrBarang.tambahBarang(new Array(kode, nama, harga, stok));
        FileOfBarang.simpanBarang(arrBarang);
        
        System.out.println("\n✓ Barang berhasil ditambahkan!");
        System.out.println("  Kode: " + kode);
        System.out.println("  Nama: " + nama);
        System.out.println("  Harga: Rp" + String.format("%,d", (int)harga));
        System.out.println("  Stok: " + stok);
    }
    
    private void hapusBarang() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    HAPUS BARANG");
        System.out.println("=".repeat(60));
        
        lihatDaftarBarang();
        
        System.out.print("\nMasukkan Kode Barang yang akan dihapus: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        
        Array barang = arrBarang.cariBarang(kode);
        
        if (barang != null) {
            System.out.println("\nBarang yang akan dihapus:");
            System.out.println("  Kode: " + barang.getKodeBarang());
            System.out.println("  Nama: " + barang.getNamaBarang());
            System.out.println("  Harga: Rp" + String.format("%,d", (int)barang.getHarga()));
            System.out.println("  Stok: " + barang.getStok());
            
            System.out.print("\nApakah Anda yakin? (Y/N): ");
            String konfirmasi = scanner.nextLine().trim().toUpperCase();
            
            if (konfirmasi.equals("Y")) {
                arrBarang.hapusBarang(kode);
                FileOfBarang.simpanBarang(arrBarang);
                System.out.println("✓ Barang berhasil dihapus!");
            } else {
                System.out.println("✗ Penghapusan dibatalkan.");
            }
        } else {
            System.out.println("✗ Barang dengan kode '" + kode + "' tidak ditemukan!");
        }
    }
    
    private void updateStok() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  UPDATE STOK BARANG");
        System.out.println("=".repeat(60));
        
        lihatDaftarBarang();
        
        System.out.print("\nMasukkan Kode/Nama Barang: ");
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            System.out.println("✗ Input tidak boleh kosong!");
            return;
        }
        
        // Cari barang berdasarkan kode atau nama
        Array barang = cariBarangByKodeOrNama(input);
        
        if (barang == null) {
            System.out.println("✗ Barang dengan kode/nama '" + input + "' tidak ditemukan!");
            return;
        }
        
        System.out.println("\nBarang ditemukan:");
        System.out.println("  Kode: " + barang.getKodeBarang());
        System.out.println("  Nama: " + barang.getNamaBarang());
        System.out.println("  Stok saat ini: " + barang.getStok());
        
        System.out.println("\nPilih operasi:");
        System.out.println("  1. Tambah stok");
        System.out.println("  2. Kurangi stok");
        System.out.println("  3. Set stok baru");
        
        int pilihan = inputAngka("Pilihan: ");
        
        switch (pilihan) {
            case 1:
                // Tambah stok
                int tambah = inputAngka("\nMasukkan jumlah yang akan ditambahkan: ");
                if (tambah <= 0) {
                    System.out.println("✗ Jumlah harus lebih dari 0!");
                    return;
                }
                int stokBaruTambah = barang.getStok() + tambah;
                barang.setStok(stokBaruTambah);
                FileOfBarang.simpanBarang(arrBarang);
                
                System.out.println("\n✓ Stok berhasil ditambahkan!");
                System.out.println("  Stok lama: " + (stokBaruTambah - tambah));
                System.out.println("  Penambahan: +" + tambah);
                System.out.println("  Stok baru: " + stokBaruTambah);
                break;
                
            case 2:
                // Kurangi stok
                int kurang = inputAngka("\nMasukkan jumlah yang akan dikurangi: ");
                if (kurang <= 0) {
                    System.out.println("✗ Jumlah harus lebih dari 0!");
                    return;
                }
                if (kurang > barang.getStok()) {
                    System.out.println("✗ Jumlah pengurangan melebihi stok yang tersedia!");
                    System.out.println("  Stok tersedia: " + barang.getStok());
                    return;
                }
                int stokBaruKurang = barang.getStok() - kurang;
                barang.setStok(stokBaruKurang);
                FileOfBarang.simpanBarang(arrBarang);
                
                System.out.println("\n✓ Stok berhasil dikurangi!");
                System.out.println("  Stok lama: " + (stokBaruKurang + kurang));
                System.out.println("  Pengurangan: -" + kurang);
                System.out.println("  Stok baru: " + stokBaruKurang);
                break;
                
            case 3:
                // Set stok baru
                int stokBaru = inputAngka("\nMasukkan stok baru: ");
                if (stokBaru < 0) {
                    System.out.println("✗ Stok tidak boleh negatif!");
                    return;
                }
                int stokLama = barang.getStok();
                int selisih = stokBaru - stokLama;
                barang.setStok(stokBaru);
                FileOfBarang.simpanBarang(arrBarang);
                
                System.out.println("\n✓ Stok berhasil diupdate!");
                System.out.println("  Stok lama: " + stokLama);
                System.out.println("  Stok baru: " + stokBaru);
                if (selisih > 0) {
                    System.out.println("  Perubahan: +" + selisih);
                } else if (selisih < 0) {
                    System.out.println("  Perubahan: " + selisih);
                } else {
                    System.out.println("  Perubahan: Tidak ada perubahan");
                }
                break;
                
            default:
                System.out.println("✗ Pilihan tidak valid!");
        }
    }
    
    // ==================== UTILITY METHODS ====================
    private int inputAngka(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Input harus berupa angka!");
            }
        }
    }
    
    private double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Input harus berupa angka!");
            }
        }
    }
    
    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        SistemKasir sistem = new SistemKasir();
        sistem.jalankan();
    }
}