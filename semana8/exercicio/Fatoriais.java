package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Fatoriais extends Gerador {

    private int fatorial(int num) {
        int fat = 1;
        for (int i = 2; i <= num; i++) {
            fat *= i;
        }
        return fat;
    }

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            lista.add(fatorial(i));
        }
        return lista;
    }
}

