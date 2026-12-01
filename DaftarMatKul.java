public class DaftarMatKul {
    private MataKuliah[] data = new MataKuliah[8];
    private int ukuran = 0;

    public void tambah(MataKuliah m) {
        if (ukuran == data.length) {
            MataKuliah[] baru = new MataKuliah[data.length * 2];
            for (int i = 0; i < ukuran; i++) baru[i] = data[i];
            data = baru;
        }
        data[ukuran++] = m;
    }

    public MataKuliah ambil(int i) { return data[i]; }

    public int ukuran() { return ukuran; }

    public MataKuliah[] keArray() {
        MataKuliah[] hasil = new MataKuliah[ukuran];
        for (int i = 0; i < ukuran; i++) hasil[i] = data[i];
        return hasil;
    }
}