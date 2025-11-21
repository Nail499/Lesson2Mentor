import java.util.Scanner;

public class Task4_optional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Kompound Faiz Hesablanması ---");


        System.out.println("İlkin əsas məbləği daxil edin:");
        double esas_mebleg = sc.nextDouble();
        System.out.println("Illik faiz derecesini daxil edin:");
        double illik_faiz_derecesi = sc.nextDouble();
        System.out.println("Illeri daxil edin :");
        double illerin_sayi = sc.nextDouble();

        double yekun_mebleg = esas_mebleg * Math.pow((1+illik_faiz_derecesi), illerin_sayi) ;
        Math.round(yekun_mebleg);
        int yekun_mebleg_int=(int) yekun_mebleg;


        System.out.println(" ----- Neticeler ----");
        System.out.println("Ilkin mebleg : " + esas_mebleg + "AZN");
        System.out.println("Faiz derecesi : " +  illik_faiz_derecesi);
        System.out.println("Illerin sayi : " + illerin_sayi);
        System.out.println("Yekun mebleg (yuvarlaqlasdirilmamis : " + yekun_mebleg);
        System.out.println("Yekun mebleg : " + yekun_mebleg_int);





    }
}
