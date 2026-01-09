package ARRAYRECORD;

public class LarikBarang {
    private Barang[] daftarBarang;
    private int jumlah;
    private static final int KAPASITAS = 100;
    
    public LarikBarang() {
        daftarBarang = new Barang[KAPASITAS];
        jumlah = 0;
    }
    
    public void tambahBarang(Barang barang) {
        if (jumlah < KAPASITAS) {
            daftarBarang[jumlah] = barang;
            jumlah++;
        }
    }
    
    public Barang cariBarang(String kode) {
        for (int i = 0; i < jumlah; i++) {
            if (daftarBarang[i].getKodeBarang().equalsIgnoreCase(kode)) {
                return daftarBarang[i];
            }
        }
        return null;
    }
    
    public void hapusBarang(String kode) {
        for (int i = 0; i < jumlah; i++) {
            if (daftarBarang[i].getKodeBarang().equalsIgnoreCase(kode)) {
                for (int j = i; j < jumlah - 1; j++) {
                    daftarBarang[j] = daftarBarang[j + 1];
                }
                daftarBarang[jumlah - 1] = null;
                jumlah--;
                break;
            }
        }
    }
    
    public Barang[] getDaftarBarang() {
        Barang[] hasil = new Barang[jumlah];
        System.arraycopy(daftarBarang, 0, hasil, 0, jumlah);
        return hasil;
    }
    
    public int getJumlah() {
        return jumlah;
    }
}