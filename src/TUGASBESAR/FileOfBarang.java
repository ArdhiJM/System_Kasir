package TUGASBESAR;

import ARRAY.Array;
import java.io.*;

public class FileOfBarang {
    private static final String FILE_NAME = "dataBarang.txt";
    
    public static void simpanBarang(ArrBarang arrBarang) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            Array[] daftarBarang = arrBarang.getDaftarBarang();
            for (Array barang : daftarBarang) {
                if (barang != null) {
                    writer.write(barang.getKodeBarang() + ";" + 
                                barang.getNamaBarang() + ";" + 
                                barang.getHarga() + ";" + 
                                barang.getStok());
                    writer.newLine();
                }
            }
            System.out.println("✓ Data barang berhasil disimpan ke file.");
        } catch (IOException e) {
            System.err.println("✗ Error menyimpan data: " + e.getMessage());
        }
    }
    
    public static ArrBarang bacaBarang() {
        File file = new File(FILE_NAME);
        
        if (!file.exists()) {
            System.out.println("File belum ada, menggunakan data default.");
            return new ArrBarang(); // Return dengan data default
        }
        
        // Jika file ada, baca dari file (TANPA data default)
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            // Buat ArrBarang KOSONG (tanpa data default)
            ArrBarang arrBarang = new ArrBarang(true);
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 4) {
                    String kode = data[0];
                    String nama = data[1];
                    double harga = Double.parseDouble(data[2]);
                    int stok = Integer.parseInt(data[3]);
                    
                    arrBarang.tambahBarang(new Array(kode, nama, harga, stok));
                }
            }
            System.out.println("✓ Data barang berhasil dibaca dari file.");
            return arrBarang;
        } catch (IOException | NumberFormatException e) {
            System.err.println("✗ Error membaca data: " + e.getMessage());
            System.out.println("Menggunakan data default.");
            return new ArrBarang();
        }
    }
}