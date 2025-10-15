import java.util.Scanner;
public class kalkulatorbmi13 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan berat badan (kg): ");
        double beratbadan = sc.nextDouble();
        System.out.print("Masukkan tinggi badan (m): ");
        double tinggibadan = sc.nextDouble();
        
        double bmi = beratbadan / (tinggibadan * tinggibadan);
        System.out.print("Nilai BMI adalah: " + bmi);

        if(bmi < 18.5){
            System.out.println("\nKurang berat badan (Underweight) - Risiko kesehatan: Kekurangan gizi, osteoporosis, penurunan sistem kekebalan tubuh.");
        } else if(bmi >= 18.5 && bmi < 25){
            System.out.println("\nBerat badan normal (Normal weight) - Risiko kesehatan: Relatif rendah.");
        } else if(bmi >= 25 && bmi < 30){
            System.out.println("\nKelebihan berat badan (Overweight) - Risiko kesehatan: Meningkatnya risiko penyakit jantung, diabetes, dan tekanan darah tinggi.");
        } else if(bmi >= 30){
            System.out.println("\nObesitas (Obese) - Risiko kesehatan: Risiko tinggi penyakit jantung, diabetes, tekanan darah tinggi, masalah pernapasan, dan beberapa jenis kanker.");
        }
    }
}
