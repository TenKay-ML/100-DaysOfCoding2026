import java.util.Scanner;

public class seratusharingoding {
    static int persegi(int sisi){
        return sisi * sisi;
    }
    public static void main(String[] args) throws Exception {
        Scanner al = new Scanner(System.in);

        int sisi = al.nextInt();
        System.out.println("luas persegi adalah : "+persegi(sisi)+" cm");

     
    } 
}
