import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Soal 6: Konstruktor
        Manusia ryan = new Manusia("Ryan Putra Adivara", 19);
        ryan.cetakData();

        // Soal 7: Input Interaktif
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan warna untuk Rectangle: ");
        String warnaInput = sc.nextLine();
        
        Rectangle kotak = new Rectangle(warnaInput);
        kotak.howToColor();
        kotak.compareTo(1); // Contoh kategori

        // Soal 8: Objek berbeda
        Triangle segitiga = new Triangle();
        segitiga.howToColor();
    }
}