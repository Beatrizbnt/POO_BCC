package semana6.AULA_PRATICA5.exercicio1.negocio;

import java.util.List;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Map;
import semana6.AULA_PRATICA5.exercicio1.dados.Contato;


public class ListaTelefonica {
   
    private Map<Character, List<Contato>> contatos;

    public ListaTelefonica() {
        contatos = new HashMap<>();
        for (char i = 'A'; i <= 'Z'; i++) {
            contatos.put(i, new LinkedList<Contato>());
        }
    }

    public boolean adicionarContato(Contato contato) {
        char inicial = contato.getNome().toUpperCase().charAt(0);
        List<Contato> listaPorLetra = contatos.get(inicial);
        
        if (listaPorLetra.contains(contato)) {
            return false;
        }
        
        listaPorLetra.add(contato);
        return true;
    }

    public boolean removerContato(Contato contato) {
        char inicial = contato.getNome().toUpperCase().charAt(0);
        List<Contato> listaPorLetra = contatos.get(inicial);
        
        return listaPorLetra.remove(contato);
    }

    public List<Contato> buscarContatos(char letra) {
        return contatos.get(Character.toUpperCase(letra));
    }

    public Map<Character, List<Contato>> buscarContatos() {
        return contatos;
    }
}
