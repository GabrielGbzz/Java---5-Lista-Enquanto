package lista_enquanto;

public class soma_de_pares {
    public static void main(String[] args) {

        int soma = 0;
        int x = 2;

        while (x <= 50) {
            soma += x;
            x += 2;
            System.out.println(soma);
        }
    }
}
