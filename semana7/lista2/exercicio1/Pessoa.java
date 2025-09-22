package semana7.lista2.exercicio1;

public class Pessoa implements Comparable<Pessoa> {
    private String nome;
    private int idade;
    private String cpf;
    private String cidade;

    public Pessoa(String nome, int idade, String cpf, String cidade) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.cidade = cidade;
    }

    
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    
    @Override
    public String toString() {
        return nome + ", " + idade + ", " + cpf + ", " + cidade + ";";
    }

    
    @Override
    public int compareTo(Pessoa outraPessoa) {
        return this.nome.compareTo(outraPessoa.getNome());
    }
}