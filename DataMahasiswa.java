public class DataMahasiswa {
    public final String semesterBerikutnya;       // GANJIL atau GENAP
    public final TabelHash<Boolean> lulus;        // himpunan kode MK lulus

    public DataMahasiswa(String semesterBerikutnya, TabelHash<Boolean> lulus) {
        this.semesterBerikutnya = semesterBerikutnya;
        this.lulus = lulus;
    }
}