import java.util.Scanner;

public class GajiKaryawan27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int gajiPokok;
        double bonus, totGaji;
        double tunjTransp =600000;
        double tunjMkn = 400000;

        System.out.print("Masukkan gaji pokok : ");
        gajiPokok = scanner.nextInt();

        bonus = 0.5 * gajiPokok;
        totGaji = gajiPokok + bonus + tunjMkn + tunjTransp - (0.1 * gajiPokok);
        
        System.out.println("bonus bulanan anda adalah : " + (int)bonus);
        System.out.println("gaji yang diterima adalah : " + (int)totGaji);

        scanner.close();

    }
    
}
