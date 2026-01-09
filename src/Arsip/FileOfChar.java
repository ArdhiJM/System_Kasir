package Arsip;

import java.io.*;

public class FileOfChar {
    private String namaFile;
    
    public FileOfChar(String namaFile) {
        this.namaFile = namaFile;
    }
    
    public void tulis(String data) throws IOException {
        try (FileWriter writer = new FileWriter(namaFile)) {
            writer.write(data);
        }
    }
    
    public void tambah(String data) throws IOException {
        try (FileWriter writer = new FileWriter(namaFile, true)) {
            writer.write(data);
        }
    }
    
    public String baca() throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
    
    public char[] bacaChar() throws IOException {
        return baca().toCharArray();
    }
    
    public boolean exists() {
        File file = new File(namaFile);
        return file.exists();
    }
}