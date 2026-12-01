public class Rekomendasi {
    private static final String KODE_SKRIPSI = "SKR";

    private GrafMK graf;
    private boolean[] lulus;
    private String semester;

    private int[] bisa;        // indeks MK yang bisa diambil
    private int nBisa;
    private int[] belum;       // indeks MK yang belum bisa diambil
    private int nBelum;

    // variabel bantu DFS
    private boolean[] dikunjungi;
    private int[] hasilDfs;
    private int nHasilDfs;

    public Rekomendasi(GrafMK graf, boolean[] lulus, String semester) {
        this.graf = graf;
        this.lulus = lulus;
        this.semester = semester;
        int n = graf.getJumlah();
        bisa = new int[n];
        belum = new int[n];
        dikunjungi = new boolean[n];
        hasilDfs = new int[n];
    }

    // ---------------------------------------------------------------
    // Algoritma 1: klasifikasi semua MK
    // ---------------------------------------------------------------
    public void hitung() {
        nBisa = 0;
        nBelum = 0;
        for (int i = 0; i < graf.getJumlah(); i++) {
            MataKuliah mk = graf.getMK(i);
            if (lulus[i]) continue;                           // sudah lulus
            if (!mk.ditawarkanPada(semester)) continue;       // tidak ditawarkan semester itu

            boolean boleh;
            if (mk.getKode().equalsIgnoreCase(KODE_SKRIPSI)) {
                boleh = semuaMKWajibLulus(i);
            } else {
                boleh = prasyaratLangsungLulus(i);
            }

            if (boleh) bisa[nBisa++] = i;
            else       belum[nBelum++] = i;
        }
    }

    /** Traversal linked list prasyarat langsung MK 'idx'. */
    private boolean prasyaratLangsungLulus(int idx) {
        for (Edge e = graf.getPrasyarat(idx); e != null; e = e.next) {
            if (!lulus[e.tujuan]) return false;
        }
        return true;
    }

    /** Syarat Skripsi: semua MK selain Skripsi sudah lulus. */
    private boolean semuaMKWajibLulus(int idxSkripsi) {
        for (int i = 0; i < graf.getJumlah(); i++) {
            if (i != idxSkripsi && !lulus[i]) return false;
        }
        return true;
    }

    // ---------------------------------------------------------------
    // Algoritma 2: DFS mencari semua prasyarat yang belum lulus
    // ---------------------------------------------------------------
    private void dfsPrasyarat(int idx) {
        for (Edge e = graf.getPrasyarat(idx); e != null; e = e.next) {
            int p = e.tujuan;
            if (dikunjungi[p]) continue;
            dikunjungi[p] = true;
            if (lulus[p]) continue;          // sudah lulus -> tidak perlu ditelusuri lebih dalam
            dfsPrasyarat(p);                 // telusuri prasyaratnya dulu
            hasilDfs[nHasilDfs++] = p;       // baru catat p (post-order)
        }
    }

    // ---------------------------------------------------------------
    // Output
    // ---------------------------------------------------------------
    public void cetak() {
        System.out.println("Daftar MK yang bisa diambil:");
        if (nBisa == 0) System.out.println("(tidak ada)");
        for (int i = 0; i < nBisa; i++) {
            MataKuliah mk = graf.getMK(bisa[i]);
            System.out.println((i + 1) + ". " + mk.getKode() + " " + mk.getNama()
                    + " " + mk.getSks() + " SKS");
        }

        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        if (nBelum == 0) System.out.println("(tidak ada)");
        for (int i = 0; i < nBelum; i++) {
            int idx = belum[i];
            MataKuliah mk = graf.getMK(idx);
            if (mk.getKode().equalsIgnoreCase(KODE_SKRIPSI)) {
                System.out.println(mk.getKode() + ": belum lulus semua MK wajib (sisa: "
                        + daftarSemuaBelumLulus(idx) + ")");
            } else {
                System.out.println(mk.getKode() + ": belum lulus " + daftarPrasyaratBelumLulus(idx));
            }
        }
    }

    /** Menjalankan DFS dan mengubah hasilnya menjadi teks "A, B, C". */
    private String daftarPrasyaratBelumLulus(int idx) {
        for (int i = 0; i < dikunjungi.length; i++) dikunjungi[i] = false;
        nHasilDfs = 0;
        dfsPrasyarat(idx);
        String s = "";
        for (int i = 0; i < nHasilDfs; i++) {
            if (i > 0) s += ", ";
            s += graf.getMK(hasilDfs[i]).getKode();
        }
        return s;
    }

    private String daftarSemuaBelumLulus(int idxSkripsi) {
        String s = "";
        boolean pertama = true;
        for (int i = 0; i < graf.getJumlah(); i++) {
            if (i != idxSkripsi && !lulus[i]) {
                if (!pertama) s += ", ";
                s += graf.getMK(i).getKode();
                pertama = false;
            }
        }
        return s;
    }
}
