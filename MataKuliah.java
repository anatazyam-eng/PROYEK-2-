public class MataKuliah {
    public final String kode;
    public final String nama;
    public final int sks;
    public final int semester;
    public final String tawaran;   

    public MataKuliah(String kode, String nama, int sks, int semester, String tawaran) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.tawaran = tawaran;
    }

    public boolean ditawarkan(String semesterBerikutnya) {
        return tawaran.equals("KEDUANYA") || tawaran.equals(semesterBerikutnya);
    }
}