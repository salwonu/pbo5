public class MataKuliah {
    private String kodeMK;
    private String namaMK;
    private int sks;

    public MataKuliah(String kodeMK, String namaMK, int sks) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
    }

    public void infoMK() {
        System.out.println(kodeMK + " - " + namaMK + " (" + sks + " SKS)");
    }
}
