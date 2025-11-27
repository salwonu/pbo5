public class Main {
    public static void main(String[] args) {

        // Buat mahasiswa
        Mahasiswa m1 = new Mahasiswa("5027231023", "Salwa");

        // Buat dosen
        Dosen d1 = new Dosen("19781234", "Bapak Arif");

        // Buat mata kuliah
        MataKuliah mk1 = new MataKuliah("IF201", "Pemrograman Berorientasi Objek", 3);
        MataKuliah mk2 = new MataKuliah("IF202", "Struktur Data", 3);

        // Buat FRS
        FRS frs1 = new FRS("FRS-01", 5);
        frs1.tambahMataKuliah(mk1);
        frs1.tambahMataKuliah(mk2);

        // Tambahkan ke mahasiswa
        m1.tambahFRS(frs1);

        // Dosen menyetujui
        d1.setujuiFRS(frs1);

        // Tampilkan data
        m1.lihatSemuaFRS();
    }
}
