import java.util.Scanner;
public class bilanganterbesar13 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); 
        System.out.print("Masukkan angka pertama: ");
        int angkapertama = sc.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int angkakedua = sc.nextInt();
        System.out.print("Masukkan angka ketiga: ");
        int angkaketiga = sc.nextInt();

            if(angkapertama > angkakedua && angkapertama > angkaketiga){
                System.out.println("Angka terbesar adalah: "+ angkapertama +"");
            } else if(angkakedua > angkapertama && angkakedua > angkaketiga){
                System.out.println("Angka terbesar adalah: "+ angkakedua +"");
            } else if(angkaketiga > angkapertama && angkaketiga > angkakedua){
                System.out.println("Angka terbesar adalah: "+ angkaketiga +"");
            } else if(angkapertama == angkakedua && angkapertama > angkaketiga){
                System.out.println("Ada beberapa angka terbesar");
                System.out.println("Angka-angka terbesar adalah angka pertama dan angka kedua: " + angkapertama);
            } else if(angkapertama == angkaketiga && angkapertama > angkakedua){
                System.out.println("Ada beberapa angka terbesar");
                System.out.println("Angka-angka terbesar adalah angka pertama dan angka ketiga: " + angkapertama);
            } else if(angkakedua == angkaketiga && angkakedua > angkapertama){
                System.out.println("Ada beberapa angka terbesar");
                System.out.println("Angka-angka terbesar adalah angka kedua dan angka ketiga: " + angkakedua);
            } else if(angkapertama == angkakedua && angkapertama ==  angkaketiga){
                System.out.println("Semua angka bernilai sama: " + angkapertama);
            } 
    }
    
}