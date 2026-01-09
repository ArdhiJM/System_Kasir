package ARRAY;

public class ArrayString {
    private String[] data;
    private int size;
    
    public ArrayString(int capacity) {
        data = new String[capacity];
        size = 0;
    }
    
    public void tambah(String str) {
        if (size < data.length) {
            data[size] = str;
            size++;
        }
    }
    
    public String get(int index) {
        if (index >= 0 && index < size) {
            return data[index];
        }
        return null;
    }
    
    public void set(int index, String str) {
        if (index >= 0 && index < size) {
            data[index] = str;
        }
    }
    
    public int getSize() {
        return size;
    }
    
    public String[] getData() {
        String[] result = new String[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }
    
    public boolean contains(String str) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(str)) {
                return true;
            }
        }
        return false;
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
}