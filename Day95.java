/**
 * belajar
 */
import java.util.Scanner;
public class belajar {

   static int tambah(int a, int b) {
      return a + b;
   }
   static int kurang(int a, int b) {
      return a - b;
   }
   static int kali(int a, int b) {
      return a * b;
   }
   static double bagi(int a, int b) {
      return (double) a / b;
   }
   public static void main(String[] args) {
    Scanner al = new Scanner(System.in);
      
      System.out.print("Masukkan angka pertama: ");
      int a = al.nextInt();
      System.out.print("Masukkan angka kedua: ");
      int b = al.nextInt();

      System.out.println("Hasil tambah: " + tambah(a, b));
      System.out.println("Hasil kurang: " + kurang(a, b));
      System.out.println("Hasil kali: " + kali(a, b));
      System.out.println("Hasil bagi: " + bagi(a, b));
   }
}
