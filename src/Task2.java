import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Anbar kodu daxil edin:");
        String anbar_kodu = sc.nextLine();
        char kod_herfi =  anbar_kodu.charAt(1);

        int ascii_deyeri = (int)kod_herfi;

        int tehlukesizlik_kodu = (ascii_deyeri/32)-10;

        System.out.println("Orijinal simvol : " + kod_herfi);
        System.out.println("ASCII deyeri: " + ascii_deyeri);
        System.out.println("Tehlukesizlik kodu: " + tehlukesizlik_kodu);
    }
}
