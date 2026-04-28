package lista_enquanto;
import java.util.Scanner;
public class somatorio_personalizado {


    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        System.out.println("Digite seu numero ");
        int x = sm.nextInt();
        int soma = 0;
        int i = 1;
        while(i <= x){
            soma = soma + i;
            System.out.println(soma);
            i++;
        }
        System.out.println("O resultado da soma do seu numero é: " + soma);
        sm.close();


    }

}
