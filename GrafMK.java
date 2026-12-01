public class GrafMK {
    private MataKuliah[] node;
    private Edge[] prasyarat;   
    private int jumlah;        

    public GrafMK(int kapasitas) {
        node = new MataKuliah[kapasitas];
        prasyarat = new Edge[kapasitas];
        jumlah = 0;
    }

    public int tambahMK(MataKuliah mk) {
        node[jumlah] = mk;
        prasyarat[jumlah] = null;
        jumlah++;
        return jumlah - 1;
    }

    public int cariIndex(String kode) {
        for (int i = 0; i < jumlah; i++) {
            if (node[i].getKode().equalsIgnoreCase(kode)) {
                return i;
            }
        }
        return -1;
    }

    public boolean tambahPrasyarat(String kodePra, String kodeMK) {
        int pra = cariIndex(kodePra);
        int mk = cariIndex(kodeMK);
        if (pra == -1 || mk == -1) {
            return false;
        }
        prasyarat[mk] = new Edge(pra, prasyarat[mk]);
        return true;
    }

    public MataKuliah getMK(int indeks)   { 
        return node[indeks]; 
    }
    public Edge getPrasyarat(int indeks)  { 
        return prasyarat[indeks]; 
    }
    public int getJumlah()  {
        return jumlah; 
    }
}
