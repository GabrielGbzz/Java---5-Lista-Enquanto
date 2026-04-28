package lista_enquanto;

import java.util.Scanner;

public class media_de_notas {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        System.out.println("digite sua nota");
        double x = sm.nextDouble();
        System.out.println("digite sua nota");
        double x2 = sm.nextDouble();
        System.out.println("digite sua nota");
        double x3 = sm.nextDouble();
        System.out.println("digite sua nota");
        double x4 = sm.nextDouble();
        System.out.println("digite sua nota");
       double x5 = sm.nextDouble();
        double media = (x+x2+x3+x4+x5)/5;
       while (media > 0){
            System.out.println("Sua media aritmetica é : " + media);
            break;
        }
        sm.close();
    }
}
