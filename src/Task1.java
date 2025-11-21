import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        System.out.println(" --- Beynəlxalq Göndərişin Qiymətləndirilməsi --- ");

        Scanner sc = new Scanner(System.in);
        System.out.println("Uzunlugu daxil edin(sm):");
        double uzunluq = sc.nextDouble();
        System.out.println("Enini daxil edin(sm):");
        double en = sc.nextDouble();
        System.out.println("Hundurluyu daxil edin(sm):");
        double hundurluk = sc.nextDouble();


        double gonderis_hecmi = uzunluq * hundurluk * en;
        double hecm_cekisi = gonderis_hecmi / 6000;

        double yekun_qiymet = hecm_cekisi * 1.5;

        System.out.println(" --- Hesablama Neticesi --- ");
        System.out.println("Həcm (sm³):" + gonderis_hecmi);
        System.out.println("Həcm çəkisi(kg):" + hecm_cekisi);
        System.out.println("Yekun göndəriş qiyməti:" + yekun_qiymet + " AZN");

    }
}
