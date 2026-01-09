package TUGASBESAR;

public class ArrDiskon {
    private Diskon[] daftarDiskon;
    private int jumlahDiskon;
    private static final int MAX_DISKON = 50;
    
    public ArrDiskon() {
        daftarDiskon = new Diskon[MAX_DISKON];
        jumlahDiskon = 0;
        initializeDiskon();
    }
    
    public ArrDiskon(boolean kosong) {
        daftarDiskon = new Diskon[MAX_DISKON];
        jumlahDiskon = 0;
    }
    
    private void initializeDiskon() {
        tambahDiskon(new Diskon("DISC10", "Diskon 10%", 10, 100000));
        tambahDiskon(new Diskon("DISC15", "Diskon 15%", 15, 250000));
        tambahDiskon(new Diskon("DISC20", "Diskon 20%", 20, 500000));
        tambahDiskon(new Diskon("MEMBER5", "Member 5%", 5, 50000));
    }
    
    public void tambahDiskon(Diskon diskon) {
        if (jumlahDiskon < MAX_DISKON) {
            daftarDiskon[jumlahDiskon] = diskon;
            jumlahDiskon++;
        }
    }
    
    public Diskon cariDiskon(String kodeDiskon) {
        for (int i = 0; i < jumlahDiskon; i++) {
            if (daftarDiskon[i].getKodeDiskon().equalsIgnoreCase(kodeDiskon)) {
                return daftarDiskon[i];
            }
        }
        return null;
    }
    
    public Diskon[] getDaftarDiskon() {
        Diskon[] temp = new Diskon[jumlahDiskon];
        System.arraycopy(daftarDiskon, 0, temp, 0, jumlahDiskon);
        return temp;
    }
    
    public Diskon[] getDaftarDiskonAktif() {
        int count = 0;
        for (int i = 0; i < jumlahDiskon; i++) {
            if (daftarDiskon[i].isAktif()) {
                count++;
            }
        }
        
        Diskon[] temp = new Diskon[count];
        int index = 0;
        for (int i = 0; i < jumlahDiskon; i++) {
            if (daftarDiskon[i].isAktif()) {
                temp[index++] = daftarDiskon[i];
            }
        }
        return temp;
    }
    
    public int getJumlahDiskon() {
        return jumlahDiskon;
    }
    
    public void hapusDiskon(String kodeDiskon) {
        for (int i = 0; i < jumlahDiskon; i++) {
            if (daftarDiskon[i].getKodeDiskon().equalsIgnoreCase(kodeDiskon)) {
                for (int j = i; j < jumlahDiskon - 1; j++) {
                    daftarDiskon[j] = daftarDiskon[j + 1];
                }
                daftarDiskon[jumlahDiskon - 1] = null;
                jumlahDiskon--;
                break;
            }
        }
    }
}