package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Naturais extends Gerador {

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            lista.add(i);
        }
        return lista;
    }
}
