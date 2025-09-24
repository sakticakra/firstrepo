import java.util.Scanner; 
 
public class danaDesa { 
 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
         
        int danaBantuan; 
        int jumlahDesa; 
        int wargaDesa; 
        double danaPerWarga; 
        double danaDiterima; 
        double pajak; 
        double pajakPersen = 0.02; 
 
        System.out.print("masukkan dana bantuan per desa: "); 
        danaBantuan = scanner.nextInt(); 
 
        System.out.print("masukkan jumlah desa: "); 
        jumlahDesa = scanner.nextInt(); 
 
        for (int i = 1; i <= jumlahDesa; i++) { 
            System.out.print("jumlah warga desa ke-" + i + ": "); 
            wargaDesa = scanner.nextInt(); 
        
        danaPerWarga =  danaBantuan / wargaDesa; 
        pajak = danaPerWarga * pajakPersen; 
        danaDiterima = danaPerWarga - pajak; 
 
        System.out.printf("Setiap warga desa ke-%d menerima: Rp %.2f\n", i, danaDiterima); 
        } 
        scanner.close(); 
    } 
} 
