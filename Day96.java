
import java.util.Scanner;

public class seratusharingoding {

    static int luasPersegi(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner al = new Scanner(System.in);

        System.out.print("Masukkan sisi persegi: ");
        int sisi = al.nextInt();

        int hasil = luasPersegi(sisi);

        System.out.println("Luas persegi adalah: " + hasil);
    }
}
