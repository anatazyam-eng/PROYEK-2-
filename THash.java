public class THash {
    private static class Simpul {
        final String kunci;
        int nilai;
        Simpul berikut;

        Simpul(String kunci, int nilai, Simpul berikut) {
            this.kunci = kunci;
            this.nilai = nilai;
            this.berikut = berikut;
        }
    }

    private Simpul[] ember = new Simpul[16];
    private int jumlah = 0;

    private static int hash(String kunci, int kapasitas) {
        int h = 5381;
        for (int i = 0; i < kunci.length(); i++) {
            h = h * 33 + kunci.charAt(i);
        }
        int nomor = h % kapasitas;
        if (nomor < 0) {
            nomor = nomor + kapasitas;  
        }
        return nomor;
    }

    public void put(String kunci, int nilai) {
        int b = hash(kunci, ember.length);
        for (Simpul s = ember[b]; s != null; s = s.berikut) {
            if (s.kunci.equals(kunci)) {
                s.nilai = nilai;       
                return;
            }
        }
        ember[b] = new Simpul(kunci, nilai, ember[b]);
        jumlah++;
        if (jumlah > ember.length * 3 / 4) {
            perbesar();
        }
    }

    public int ambil(String kunci) {
        int b = hash(kunci, ember.length);
        for (Simpul s = ember[b]; s != null; s = s.berikut) {
            if (s.kunci.equals(kunci)) {
                return s.nilai;
            }
        }
        return -1;
    }

    public boolean mengandung(String kunci) {
        int b = hash(kunci, ember.length);
        for (Simpul s = ember[b]; s != null; s = s.berikut) {
            if (s.kunci.equals(kunci)) {
                return true;
            }
        }
        return false;
    }

    public int ukuran() {
        return jumlah;
    }

    private void perbesar() {
        Simpul[] baru = new Simpul[ember.length * 2];
        for (int i = 0; i < ember.length; i++) {
            Simpul s = ember[i];
            while (s != null) {
                Simpul berikutnya = s.berikut;
                int b = hash(s.kunci, baru.length);
                s.berikut = baru[b];
                baru[b] = s;
                s = berikutnya;
            }
        }
        ember = baru;
    }
}