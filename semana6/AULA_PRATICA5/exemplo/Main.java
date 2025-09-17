package semana6.AULA_PRATICA5.exemplo;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
    Map<Integer, List<Integer>> todasAsTabuadas = new HashMap<Integer, List<Integer>>();
   
    for (int i = 1; i < 11; i++) {
           todasAsTabuadas.put(i, tabuada(i));
        }
    for (int num: todasAsTabuadas.keySet()) {
           System.out.println("Tabuada do " + num + ": " + todasAsTabuadas.get(num));
           for (int valor: todasAsTabuadas.get(num)) {
               System.out.println(num + " x " + (todasAsTabuadas.get(num).indexOf(valor) + 1) + " = " + valor);
           }
        }
    }
    public static List<Integer> tabuada(int num) {
        List<Integer> tabuada = new ArrayList<Integer>();
        for (int i = 1; i < 11; i++) {
            tabuada.add(num * i);
        }
        return tabuada;
    }
}

