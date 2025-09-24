package semana8.exercicio;

public class Main {
    public static void main(String[] args) {
        Gerador g;

        g = new Naturais();
        System.out.println("Naturais: " + g.gerar(10));

        g = new Fibonacci();
        System.out.println("Fibonacci: " + g.gerar(10));

        g = new Fatoriais();
        System.out.println("Fatoriais: " + g.gerar(6));

        g = new Primos();
        System.out.println("Primos: " + g.gerar(10));

        g = new Quadrados();
        System.out.println("Quadrados: " + g.gerar(10));

        g = new Abundantes();
        System.out.println("Abundantes: " + g.gerar(5));

        g = new Perfeitos();
        System.out.println("Perfeitos: " + g.gerar(3));
    }
}
