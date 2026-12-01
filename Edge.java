public class DaftarInt {
    private int[] data = new int[4];
    private int ukuran = 0;

    public void tambah(int x) {
        if (ukuran == data.length) {
            int[] baru = new int[data.length * 2];
            for (int i = 0; i < ukuran; i++) baru[i] = data[i];
            data = baru;
        }
        data[ukuran++] = x;
    }

    public int ambil(int i) { return data[i]; }

    public int ukuran() { return ukuran; }

    public boolean mengandung(int x) {
        for (int i = 0; i < ukuran; i++) if (data[i] == x) return true;
        return false;
    }

    public int[] keArray() {
        int[] hasil = new int[ukuran];
        for (int i = 0; i < ukuran; i++) hasil[i] = data[i];
        return hasil;
    }
}