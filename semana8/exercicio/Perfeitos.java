package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Perfeitos extends Gerador {

    private int somaDivisores(int num) {
        int soma = 1;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) soma += i;
        }
        return soma;
    }

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        int num = 2;
        while (lista.size() < n) {
            if (somaDivisores(num) == num) {
                lista.add(num);
            }
            num++;
        }
        return lista;
    }
}
