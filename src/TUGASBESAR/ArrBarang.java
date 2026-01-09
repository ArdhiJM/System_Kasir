package TUGASBESAR;

import ARRAY.Array;

public class ArrBarang {
    private Array[] daftarBarang;
    private int jumlahBarang;
    private static final int MAX_BARANG = 100;
    
    public ArrBarang() {
        daftarBarang = new Array[MAX_BARANG];
        jumlahBarang = 0;
        initializeBarang();
    }
    
    public ArrBarang(boolean kosong) {
    	daftarBarang = new Array[MAX_BARANG];
    	jumlahBarang = 0 ;
    }
    
    private void initializeBarang() {
        tambahBarang(new Array("B001", "Beras 5kg", 65000, 100));
        tambahBarang(new Array("B002", "Minyak Goreng 2L", 35000, 100));
        tambahBarang(new Array("B003", "Gula Pasir 1kg", 15000, 100));
        tambahBarang(new Array("B004", "Teh Celup", 8000, 100));
        tambahBarang(new Array("B005", "Kopi Sachet", 12000, 100));
        tambahBarang(new Array("B006", "Susu UHT 1L", 18000, 100));
        tambahBarang(new Array("B007", "Telur 1kg", 28000, 100));
        tambahBarang(new Array("B008", "Tepung Terigu 1kg", 12000, 100));
        tambahBarang(new Array("B009", "Garam 500g", 5000, 100));
        tambahBarang(new Array("B010", "Sabun Mandi", 7000, 100));
    }
    
    public void tambahBarang(Array barang) {
        if (jumlahBarang < MAX_BARANG) {
            daftarBarang[jumlahBarang] = barang;
            jumlahBarang++;
        }
    }
    
    public Array cariBarang(String kodeBarang) {
        for (int i = 0; i < jumlahBarang; i++) {
            if (daftarBarang[i].getKodeBarang().equalsIgnoreCase(kodeBarang)) {
                return daftarBarang[i];
            }
        }
        return null;
    }
    
    public Array[] getDaftarBarang() {
        Array[] temp = new Array[jumlahBarang];
        System.arraycopy(daftarBarang, 0, temp, 0, jumlahBarang);
        return temp;
    }
    
    public int getJumlahBarang() {
        return jumlahBarang;
    }
    
    public void hapusBarang(String kodeBarang) {
        for (int i = 0; i < jumlahBarang; i++) {
            if (daftarBarang[i].getKodeBarang().equalsIgnoreCase(kodeBarang)) {
                for (int j = i; j < jumlahBarang - 1; j++) {
                    daftarBarang[j] = daftarBarang[j + 1];
                }
                daftarBarang[jumlahBarang - 1] = null;
                jumlahBarang--;
                break;
            }
        }
    }
    
    public void updateStok(String kodeBarang, int jumlah) {
        Array barang = cariBarang(kodeBarang);
        if (barang != null) {
            barang.setStok(barang.getStok() + jumlah);
        }
    }
}