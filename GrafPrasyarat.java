public class GrafPrasyarat {
    private final Matakuliah[] mk;
    private final TabelHash<Integer> indeks = new TabelHash<>();   // kode -> nomor simpul
    private final DaftarInt[] masuk;
    private final DaftarInt[] keluar;
    private int[] peringkat;                                       // posisi tiap simpul pada urutan topologi

    public GrafPrasyarat(Matakuliah[] daftar) {
        mk = daftar;
        masuk = new DaftarInt[daftar.length];
        keluar = new DaftarInt[daftar.length];
        for (int i = 0; i < daftar.length; i++) {
            if (indeks.mengandung(daftar[i].kode))
                throw new IllegalArgumentException("Kode MK ganda: " + daftar[i].kode);
            indeks.put(daftar[i].kode, i);
            masuk[i] = new DaftarInt();
            keluar[i] = new DaftarInt();
        }
    }

    public int jumlahSimpul() { return mk.length; }

    public Matakuliah mk(int v) { return mk[v]; }

    /** @return nomor simpul, atau -1 jika kode tidak dikenal */
    public int indeksDari(String kode) {
        Integer v = indeks.ambil(kode);
        return v == null ? -1 : v;
    }

    public void tambahSisi(String kodePrasyarat, String kodeMk) {
        int a = indeksDari(kodePrasyarat), b = indeksDari(kodeMk);
        if (a < 0) throw new IllegalArgumentException("Kode prasyarat tidak dikenal: " + kodePrasyarat);
        if (b < 0) throw new IllegalArgumentException("Kode MK tidak dikenal: " + kodeMk);
        if (masuk[b].mengandung(a)) return;       // abaikan sisi duplikat
        masuk[b].tambah(a);
        keluar[a].tambah(b);
    }

    public DaftarInt prasyaratLangsung(int v) { return masuk[v]; }

    /** Topological sort (Kahn). @return true jika graf tidak memiliki siklus. */
    public boolean susunTopologi() {
        int n = mk.length;
        int[] derajatMasuk = new int[n];
        int[] antrean = new int[n];
        int kepala = 0, ekor = 0;
        for (int v = 0; v < n; v++) {
            derajatMasuk[v] = masuk[v].ukuran();
            if (derajatMasuk[v] == 0) antrean[ekor++] = v;
        }
        peringkat = new int[n];
        int nomor = 0;
        while (kepala < ekor) {
            int u = antrean[kepala++];
            peringkat[u] = nomor++;
            for (int i = 0; i < keluar[u].ukuran(); i++) {
                int w = keluar[u].ambil(i);
                if (--derajatMasuk[w] == 0) antrean[ekor++] = w;
            }
        }
        return nomor == n;
    }

    /**
     * Semua prasyarat (langsung maupun tidak langsung) dari v yang belum lulus.
     * Penelusuran berhenti di MK yang sudah lulus. Hasil diurutkan menurut urutan
     * topologi (prasyarat paling awal lebih dulu). Wajib memanggil susunTopologi() dulu.
     */
    public int[] prasyaratBelumLulus(int v, TabelHash<Boolean> lulus) {
        boolean[] dikunjungi = new boolean[mk.length];
        int[] tumpukan = new int[mk.length];
        int atas = 0;
        DaftarInt hasil = new DaftarInt();
        for (int i = 0; i < masuk[v].ukuran(); i++) {
            int p = masuk[v].ambil(i);
            if (!dikunjungi[p]) { dikunjungi[p] = true; tumpukan[atas++] = p; }
        }
        while (atas > 0) {
            int u = tumpukan[--atas];
            if (lulus.mengandung(mk[u].kode)) continue;
            hasil.tambah(u);
            for (int i = 0; i < masuk[u].ukuran(); i++) {
                int p = masuk[u].ambil(i);
                if (!dikunjungi[p]) { dikunjungi[p] = true; tumpukan[atas++] = p; }
            }
        }
        int[] arr = hasil.keArray();
        final int[] rank = peringkat;
        Pengurut.urutGabung(arr, (a, b) -> rank[a] - rank[b]);
        return arr;
    }
}