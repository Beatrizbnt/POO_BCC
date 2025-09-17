import java.util.Scanner;
public class EXERCICIO2 {
    public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    String nomes[] = new String[5];
    int idades[] = new int[5];

    for (int i = 0; i < 5; i++) {
        System.out.println("Digite o nome da pessoa " + (i + 1) + ":");
        nomes[i] = leitor.nextLine();
        System.out.println("Digite a idade da pessoa " + (i + 1) + ":");
        idades[i] = Integer.parseInt(leitor.nextLine());
    }

    for(int i=0;i<4;i++) {
        for(int j=i+1;j<5;j++) {
            if(idades[i] < idades[j]) {
                // Troca de idades
                int tempIdade = idades[i];
                idades[i] = idades[j];
                idades[j] = tempIdade;

                // Troca de nomes
                String tempNome = nomes[i];
                nomes[i] = nomes[j];
                nomes[j] = tempNome;
            }
        }
        
    }
    for (int i = 0; i < 5; i++) {
            System.out.println("Pessoa " + (i + 1) + ": " + nomes[i] + ", Idade: " + idades[i]);
    }
    leitor.close();
    }
}
