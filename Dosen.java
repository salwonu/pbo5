public class Dosen {
    private String nrp;
    private String namaDosen;

    public Dosen(String nrp, String namaDosen) {
        this.nrp = nrp;
        this.namaDosen = namaDosen;
    }

    public void setujuiFRS(FRS frs) {
        frs.setDisetujui(true);
        System.out.println("FRS disetujui oleh Dosen: " + namaDosen);
    }
}
