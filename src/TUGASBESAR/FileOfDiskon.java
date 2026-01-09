package TUGASBESAR;

import java.io.*;

public class FileOfDiskon {
    private static final String FILE_NAME = "dataDiskon.txt";
    
    public static void simpanDiskon(ArrDiskon arrDiskon) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            Diskon[] daftarDiskon = arrDiskon.getDaftarDiskon();
            for (Diskon diskon : daftarDiskon) {
                if (diskon != null) {
                    writer.write(diskon.getKodeDiskon() + ";" + 
                                diskon.getNamaDiskon() + ";" + 
                                diskon.getPersenDiskon() + ";" + 
                                diskon.getMinimalBelanja() + ";" +
                                diskon.isAktif());
                    writer.newLine();
                }
            }
            System.out.println("✓ Data diskon berhasil disimpan ke file.");
        } catch (IOException e) {
            System.err.println("✗ Error menyimpan data diskon: " + e.getMessage());
        }
    }
    
    public static ArrDiskon bacaDiskon() {
        File file = new File(FILE_NAME);
        
        if (!file.exists()) {
            System.out.println("File diskon belum ada, menggunakan data default.");
            return new ArrDiskon();
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            ArrDiskon arrDiskon = new ArrDiskon(true);
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 5) {
                    String kode = data[0];
                    String nama = data[1];
                    double persen = Double.parseDouble(data[2]);
                    double minimal = Double.parseDouble(data[3]);
                    boolean aktif = Boolean.parseBoolean(data[4]);
                    
                    Diskon diskon = new Diskon(kode, nama, persen, minimal);
                    diskon.setAktif(aktif);
                    arrDiskon.tambahDiskon(diskon);
                }
            }
            System.out.println("✓ Data diskon berhasil dibaca dari file.");
            return arrDiskon;
        } catch (IOException | NumberFormatException e) {
            System.err.println("✗ Error membaca data diskon: " + e.getMessage());
            System.out.println("Menggunakan data default diskon.");
            return new ArrDiskon();
        }
    }
}