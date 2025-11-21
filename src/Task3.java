import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Saniyeni daxil edin:");
        long toplam_saniye=sc.nextLong();

        int saat = (int)(toplam_saniye/3600);

        int qalan_saniye = (int)(toplam_saniye%3600);


        int deqiqe = qalan_saniye/60;

        int saniye = qalan_saniye%60;

        System.out.println(saat + ":" + deqiqe + ":" + saniye);







    }
}
