import java.util.Scanner;

public class latihanloop2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int jumlahDesa, beras, jumlahWarga, totalWarga = 0;
        double pajak, pajakPersen = 0.02, totalSumbangan, sumbanganPerWarga;

        System.out.print("masukkan jumlah sumbangan beras(kg): ");
        beras = scanner .nextInt();

        System.out.print("masukkan jumlah desa : ");
        jumlahDesa = scanner.nextInt();
        for (int i = 1; i <= jumlahDesa; i++) {
            System.out.print("masukkan jumlah warga desa ke " + i + ": ");
            jumlahWarga = scanner.nextInt();

        totalWarga += jumlahWarga;
        sumbanganPerWarga = beras / jumlahWarga;
        pajak = sumbanganPerWarga * pajakPersen;
        totalSumbangan = sumbanganPerWarga - pajak;

        System.out.printf("jumlah beras yang diterima oleh warga desa %d adalah : %.2f\n " , i , totalSumbangan , "kg ");
        System.out.println("total seluruh warga adalah " + totalWarga);

        }

        scanner.close();
    }
    
}
