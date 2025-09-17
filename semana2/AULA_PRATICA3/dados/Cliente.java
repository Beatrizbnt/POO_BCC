package dados;

import java.util.ArrayList;
import java.util.List;

public class Cliente{
    private String nome;
    private String cpf;
    private String endereco;
    private String telefone;

     private List<Reserva> reservas = new ArrayList<>();

    public Cliente() {}

     public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void reservarIda(Reserva reserva){
        this.reservas.add(reserva);
    }
    public void reservarVolta(Reserva ida, Reserva volta){
        ida.setVolta(volta);
        this.reservas.add(volta);
    }

    public String toString(){
        return "Nome: " + nome + ", CPF: " + cpf + ", Endereço: " + endereco + ", Telefone: " + telefone;
    }

    public boolean equals (Object o){
        if(o instanceof Cliente){
            Cliente c =(Cliente) o;
            if(c.getNome().equals(c.getNome())){
                return true;
            }
        }
        return false;
    }

     
}