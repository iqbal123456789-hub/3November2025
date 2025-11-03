import java.util.Scanner;
import java.util.scanner;

public class UjiUKL {
    
    double panjang, lebar, tinggi;
    double berat, jarak;
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Masukkan panjang paket : ");
    double panjang = input.nextDouble();
    System.out.print("Masukkan lebar paket :");
    double lebar = input.nextDouble();
    System.out.print("Masukkan tinggi paket : ");
    double tinggi = input.nextDouble();
    System.out.print("Masukkan berat paket : ");
    double berat = input.nextDouble();
    System.out.print("Masukkan jarak tempuh paket : ");
    double jarak = input.nextDouble();

    double volume = panjang * lebar * tinggi;
    double harga = (jarak > 10) ? 6000 : 4250;
    System.out.println("Volume paket: " + volume + " cm3"); 

     System.out.println();
     System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();
        
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan genap.");
        } else {
            System.out.println(bilangan + " adalah bilangan ganjil.");
        }
        
        input.close(); 
    }
}
