import java.util.Scanner;
public class bonuskaryawan13 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai kinerja (skala 1-100): ");
        int nilaikinerja = sc.nextInt();
        System.out.print("Masukkan lama bekerja (dalam tahun): ");
        int lamabekerja = sc.nextInt();
        System.out.print("Masukkan gaji pokok: ");
        double gajipokok = sc.nextDouble();
        System.out.print("Masukkan status sertifikasi (ya/tidak): ");
        String sertifikasi = sc.next();

        if(nilaikinerja < 70){
            System.out.print("Karyawan tidak mendapat bonus");
        }

        double bonus = 0;
        if(nilaikinerja >= 70){
            if(nilaikinerja >= 90){
              if(lamabekerja < 2){
                    bonus = 0.01 * gajipokok; //1%
                } else if(lamabekerja >= 2 && lamabekerja <5){
                    bonus = 0.03 * gajipokok; //3%
                } else if(lamabekerja >= 5){
                    bonus = 0.05 * gajipokok; //5%
                }
        } 

        if(nilaikinerja >= 90){
            if(lamabekerja < 2){
                bonus = 0.02 * gajipokok; //2%
            } else if(lamabekerja >= 2 && lamabekerja < 5){
                bonus = 0.04 * gajipokok; //4%
            } else if(lamabekerja >= 5){
                bonus = 0.07 * gajipokok; //7%
            }
        } 
        
        if(nilaikinerja >= 70 && sertifikasi.equalsIgnoreCase("ya")) {
           bonus = 500000;
        }
        }

    System.out.println("========== HASIL PERHITUNGAN BONUS ==========");
        System.out.println("Nilai kinerja : " + nilaikinerja);
        System.out.println("Lama bekerja : " + lamabekerja + " tahun");
        System.out.println("Jumlah gaji pokok : " + gajipokok);
        System.out.println("Status sertifikasi : " + sertifikasi);
        System.out.println("---------------------------------------");
        System.out.println("Total bonus: Rp"+ (int) bonus);
    }
}

