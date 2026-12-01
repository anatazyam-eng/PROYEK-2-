import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class PembacaFile {

    private static int hitungBaris(String path) throws IOException {
        int n = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() > 0) n++;
            }
        }
        return n;
    }

    public static GrafMK bacaMatakuliah(String path) throws IOException {
        int jumlahData = hitungBaris(path) - 1;          // dikurangi baris header
        GrafMK graf = new GrafMK(jumlahData);
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();                                // lewati header
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.length() == 0) continue;
                String[] p = line.split(";");
                graf.tambahMK(new MataKuliah(
                        p[0].trim(),
                        p[1].trim(),
                        Integer.parseInt(p[2].trim()),
                        Integer.parseInt(p[3].trim()),
                        p[4].trim()));
            }
        }
        return graf;
    }

    public static void bacaPrasyarat(String path, GrafMK graf) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();                                // lewati header
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.length() == 0) continue;
                String[] p = line.split(";");
                if (!graf.tambahPrasyarat(p[0].trim(), p[1].trim())) {
                    System.err.println("Peringatan: kode tidak dikenal pada prasyarat -> " + line);
                }
            }
        }
    }

    public static DataMahasiswa bacaMahasiswa(String path, GrafMK graf) throws IOException {
        String semester = "";
        boolean[] lulus = new boolean[graf.getJumlah()];
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                int sama = line.indexOf('=');
                if (sama < 0) continue;
                String kunci = line.substring(0, sama).trim().toLowerCase();
                String isi = line.substring(sama + 1).trim();

                if (kunci.equals("semester_berikutnya")) {
                    semester = isi.toLowerCase();
                } else if (kunci.equals("lulus")) {
                    String[] daftar = isi.split(",");
                    for (int i = 0; i < daftar.length; i++) {
                        String kode = daftar[i].trim();
                        if (kode.length() == 0) continue;
                        int idx = graf.cariIndex(kode);
                        if (idx == -1) {
                            System.err.println("Peringatan: kode MK lulus tidak dikenal -> " + kode);
                        } else {
                            lulus[idx] = true;
                        }
                    }
                }
            }
        }
        return new DataMahasiswa(semester, lulus);
    }
}
