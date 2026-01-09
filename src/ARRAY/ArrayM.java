package ARRAY;

public class ArrayM {
    private Array[] data;
    private int size;
    private int capacity;
    
    public ArrayM(int capacity) {
        this.capacity = capacity;
        this.data = new Array[capacity];
        this.size = 0;
    }
    
    public void tambah(Array item) {
        if (size < capacity) {
            data[size] = item;
            size++;
        }
    }
    
    public Array get(int index) {
        if (index >= 0 && index < size) {
            return data[index];
        }
        return null;
    }
    
    public void hapus(int index) {
        if (index >= 0 && index < size) {
            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }
            data[size - 1] = null;
            size--;
        }
    }
    
    public int getSize() {
        return size;
    }
    
    public Array[] getData() {
        Array[] result = new Array[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }
    
    public Array cari(String kodeBarang) {
        for (int i = 0; i < size; i++) {
            if (data[i].getKodeBarang().equalsIgnoreCase(kodeBarang)) {
                return data[i];
            }
        }
        return null;
    }
}