
package lista_enquanto;

import java.util.Scanner;

public class multiplos_de_5 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        System.out.println("Digite seu numero limite");
        int x = sm.nextInt();
        int cont = 0;
        while ( x >= cont){
            if (cont%5 == 0){
                System.out.println(cont);
            }
            cont++;
        }
        sm.close();
    }
}




