package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Quadrados extends Gerador {

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            lista.add(i * i);
        }
        return lista;
    }
}
