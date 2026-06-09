public class Manusia {
    private String nama;
    private int umur;

    public Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }
    
    public void cetakData() {
        System.out.println("Data User: " + nama + ", Usia: " + umur);
    }
}