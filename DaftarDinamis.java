public class DaftarDinamis<T> {
    private Object[] data = new Object[8];
    private int ukuran = 0;

    public void tambah(T x) {
        if (ukuran == data.length) {
            Object[] baru = new Object[data.length * 2];
            for (int i = 0; i < ukuran; i++) baru[i] = data[i];
            data = baru;
        }
        data[ukuran++] = x;
    }

    @SuppressWarnings("unchecked")
    public T ambil(int i) { 
        return (T) data[i]; 
    }

    public int ukuran() { 
        return ukuran; 
    }
}