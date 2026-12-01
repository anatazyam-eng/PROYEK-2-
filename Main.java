import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Cara pakai: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>");
            return;
        }
        try {
            GrafMK graf = PembacaFile.bacaMatakuliah(args[0]);
            PembacaFile.bacaPrasyarat(args[1], graf);
            DataMahasiswa mhs = PembacaFile.bacaMahasiswa(args[2], graf);

            if (!mhs.semesterBerikutnya.equals("ganjil") && !mhs.semesterBerikutnya.equals("genap")) {
                System.out.println("Isi semester_berikutnya harus 'ganjil' atau 'genap'.");
                return;
            }

            Rekomendasi rek = new Rekomendasi(graf, mhs.lulus, mhs.semesterBerikutnya);
            rek.hitung();
            rek.cetak();
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}
