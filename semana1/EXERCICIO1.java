import java.util.Scanner;
public class EXERCICIO1 { 
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        float valores[] = new float [5];
        float soma = 0;

        for ( int i = 0; i < 5; i++) {
            System.out.println("Digite um valor" + (i+1)+":");
            valores[i] = Float.parseFloat(leitor.nextLine());
            soma += valores[i];
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("Valor " + (i+1) + ": " + valores[i]);
        }

        float media = soma/5;
        System.out.println("A média é: " + media);
        leitor.close();
    }
}

