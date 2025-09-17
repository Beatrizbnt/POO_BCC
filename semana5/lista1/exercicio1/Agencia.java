package exercicio1;

import java.util.List;
import java.util.ArrayList;

public class Agencia {
    private String nome;
    private List<Carro> carros;
    private List<Cliente> clientes;

    public Agencia(){
        this.carros = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public Agencia(String nome) {
        this.nome = nome;
        this.carros = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Carro> getCarros() {
        return carros;
    }

    public void setCarros(List<Carro> carros) {
        this.carros = carros;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
    public void addCarro(Carro carro) {
        this.carros.add(carro);
    }

    public void addCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Agencia agencia = (Agencia) obj;
        return nome != null ? nome.equals(agencia.nome) : agencia.nome == null;
    }

    @Override
    public String toString() {
        return "nome: " + nome + "\n" +
                "carros: " + carros + "\n" +
                "clientes: " + clientes + "\n";
    }
}
