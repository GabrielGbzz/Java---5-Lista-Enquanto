package lista_enquanto;

import java.util.Scanner;

public class estoque_de_insumos {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int estoqueTotal = 100; // Estoque inicial

        do {
            System.out.println("Digite a quantidade de matéria-prima usada (0 para sair):");
            n = sm.nextInt();
            estoqueTotal = estoqueTotal - n;
            System.out.println("Estoque restante: " + estoqueTotal);
            if (estoqueTotal <= 0) {
                System.out.println(" Estoque acabou!");
                break;
            }

        } while (n != 0);

        System.out.println("Programa encerrado.");
        sm.close();
    }
}