import java.util.ArrayList;

public class FRS {
    private String kodeFRS;
    private int semester;
    private boolean disetujui;
    private ArrayList<MataKuliah> daftarMK;

    public FRS(String kodeFRS, int semester) {
        this.kodeFRS = kodeFRS;
        this.semester = semester;
        this.daftarMK = new ArrayList<>();
        this.disetujui = false;
    }

    public void tambahMataKuliah(MataKuliah mk) {
        daftarMK.add(mk);
    }

    public void tampilkanFRS() {
        System.out.println("Kode FRS : " + kodeFRS);
        System.out.println("Semester : " + semester);
        System.out.println("Status   : " + (disetujui ? "Disetujui" : "Belum Disetujui"));
        System.out.println("Mata Kuliah:");
        for (MataKuliah mk : daftarMK) {
            mk.infoMK();
        }
    }

    public void setDisetujui(boolean status) {
        this.disetujui = status;
    }
}
