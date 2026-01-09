package TUGASBESAR;

public class SistemKasirversiFile extends SistemKasir {
    
    public SistemKasirversiFile() {
        super();
    }
    
    public void menuTambahan() {
        System.out.println("\n=== MENU FILE MANAGEMENT ===");
        System.out.println("1. Backup Data");
        System.out.println("2. Export Laporan");
        System.out.println("3. Kembali");
    }
    
    public static void main(String[] args) {
        System.out.println("Menggunakan Sistem Kasir Versi File Management");
        SistemKasirversiFile sistem = new SistemKasirversiFile();
        sistem.jalankan();
    }
}