import java.util.Scanner;

public class seratusharingoding {
  public static void main(String[] args) {
  Scanner al = new Scanner(System.in);
  
  System.out.print("masukkan angka desimal : ");
  double angka = al.nextDouble();

  System.out.println("hasil ceil : "+Math.ceil(angka));
  System.out.println("hasil floor : "+Math.floor(angka));
  System.out.println("hasil round : "+Math.round(angka));
    }
    
}
