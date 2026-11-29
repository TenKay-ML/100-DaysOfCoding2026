import java.util.Scanner;
public class belajar {
    static int hitung(int sisi){
        return sisi * sisi;
    }
    public static void main(String[] args) {
      Scanner al = new Scanner(System.in);

        System.out.print("Masukkan sisi: ");
        int sisi = al.nextInt();
        int luas = hitung(sisi);
        System.out.println("Luas persegi: " + luas);

        al.close();
    }
}
