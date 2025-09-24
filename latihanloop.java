import java.util.Scanner;

public class latihanloop {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int uangSaku,jumlahKelas, jumlahSiswa, totalSiswa = 0;
        double pajak, pajakPersen = 0.01, uangDiterima, uangPerSiswa;

        System.out.print("masukkan uang saku perkelas : ");
        uangSaku = scanner.nextInt();

        System.out.print("masukkan jumlah kelas : ");
        jumlahKelas = scanner.nextInt();
        for (int i = 1; i <= jumlahKelas; i++) {
            System.out.print("masukkan jumlah siswa kelas " + i + ": " );
            jumlahSiswa = scanner.nextInt();

        
        totalSiswa += jumlahSiswa;
        uangPerSiswa = uangSaku / jumlahSiswa;
        pajak = uangPerSiswa * pajakPersen;
        uangDiterima = uangPerSiswa - pajak;

        System.out.printf("uang yang diterima per siswa kelas %d adalah : %.1f\n " , i , uangDiterima);
        System.out.println("total jumlah siswa adalah : " + totalSiswa);

        
        }

        scanner.close();

    }
    
}
