package exercicio1;

public class Cliente {
    private String nome;
    private String cpf;

    public Cliente() {
    }

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome(){ 
        return nome; 
    }
    public String getCpf(){ 
        return cpf;
    }

    public void setNome(String nome){ 
        this.nome = nome; 
    }

    public void setCpf(String cpf){ 
        this.cpf = cpf; 
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente cliente = (Cliente) obj;
        return cpf != null ? cpf.equals(cliente.cpf) : cliente.cpf == null;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}