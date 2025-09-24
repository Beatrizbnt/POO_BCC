package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Fibonacci extends Gerador {

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            lista.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        return lista;
    }
}
