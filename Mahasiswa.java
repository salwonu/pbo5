import java.util.ArrayList;

public class Mahasiswa {
    private String nrp;
    private String nama;
    private ArrayList<FRS> daftarFRS;

    public Mahasiswa(String nrp, String nama) {
        this.nrp = nrp;
        this.nama = nama;
        this.daftarFRS = new ArrayList<>();
    }

    public void tambahFRS(FRS frs) {
        daftarFRS.add(frs);
    }

    public void lihatSemuaFRS() {
        System.out.println("FRS milik: " + nama + " (" + nrp + ")");
        for (FRS f : daftarFRS) {
            f.tampilkanFRS();
            System.out.println();
        }
    }

    public String getNama() {
        return nama;
    }

    public String getNrp() {
        return nrp;
    }
}
