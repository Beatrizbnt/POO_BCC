package semana8.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Primos extends Gerador {

    private boolean isPrimo(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    @Override
    public List<Integer> gerar(int n) {
        List<Integer> lista = new ArrayList<>();
        int num = 2;
        while (lista.size() < n) {
            if (isPrimo(num)) lista.add(num);
            num++;
        }
        return lista;
    }
}
