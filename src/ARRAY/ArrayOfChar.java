package ARRAY;

public class ArrayOfChar {
    private char[] data;
    private int size;
    
    public ArrayOfChar(int capacity) {
        data = new char[capacity];
        size = 0;
    }
    
    public ArrayOfChar(String str) {
        data = str.toCharArray();
        size = data.length;
    }
    
    public void tambah(char c) {
        if (size < data.length) {
            data[size] = c;
            size++;
        }
    }
    
    public char get(int index) {
        if (index >= 0 && index < size) {
            return data[index];
        }
        return '\0';
    }
    
    public int getSize() {
        return size;
    }
    
    public String toString() {
        return new String(data, 0, size);
    }
    
    public boolean equals(ArrayOfChar other) {
        if (this.size != other.size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.data[i] != other.data[i]) {
                return false;
            }
        }
        return true;
    }
}