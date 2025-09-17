package negocio;

import dados.Cidade;
import dados.Cliente;
import dados.Reserva;
import java.util.ArrayList;
import java.util.List;

public class ReservaPassagem {
    private List<Cidade> listaDeCidades = new ArrayList<>();
    private List<Cliente> listaDeClientes = new ArrayList<>();

 
   public void cadastrarCidade(Cidade cidade) {
    this.listaDeCidades.add(cidade); // Apenas executa a lógica
}

    public void cadastrarCliente(Cliente cliente) {
        this.listaDeClientes.add(cliente);
    }

  
    public void reservarIda(Cliente cliente, Reserva reserva) {
        cliente.reservarIda(reserva);
    }

    public void reservarVolta(Cliente cliente, Reserva ida, Reserva volta) {
        cliente.reservarVolta(ida, volta);
    }


    public Reserva[] mostrarReservas(String cpfCliente) {
        for (Cliente cliente : listaDeClientes) {
            if (cliente.getCpf().equals(cpfCliente)) {
                return cliente.getReservas().toArray(new Reserva[0]);
            }
        }
        return new Reserva[0]; 
    }

    public Cliente[] mostrarClientes() {
        return this.listaDeClientes.toArray(new Cliente[0]);
    }

    public Cidade[] mostrarCidades() {
        return this.listaDeCidades.toArray(new Cidade[0]);
    }
}