public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String tipe;   

    public MataKuliah(String kode, String nama, int sks, int semester, String tipe) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.tipe = tipe;
    }

    public String getKode()   { 
        return kode; 
    }
    public String getNama()   { 
        return nama; 
    }
    public int getSks()       { 
        return sks; 
    }
    public int getSemester()  { 
        return semester;
    }
    public String getTipe()   { 
        return tipe; 
    }

    public boolean ditawarkanPada(String semesterBerikutnya) {
        return tipe.equalsIgnoreCase("Keduanya") || tipe.equalsIgnoreCase(semesterBerikutnya);
    }
}