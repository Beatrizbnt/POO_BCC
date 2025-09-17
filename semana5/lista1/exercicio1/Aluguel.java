package exercicio1;
import java.time.LocalDate;

public class Aluguel {
    private Cliente cliente;
    private Carro carro;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    public Aluguel() {
    }

    public Aluguel(Cliente cliente, Carro carro, LocalDate dataInicio, LocalDate dataFim) {
        this.cliente = cliente;
        this.carro = carro;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aluguel other = (Aluguel) obj;
        if (carro.equals(other.carro) &&
            (dataInicio.isBefore(other.dataFim) && dataFim.isAfter(other.dataInicio))) {
            throw new IllegalArgumentException("Este carro já está alugado para essa data");
        }
        return false;
    }

    @Override
    public String toString() {
        return "Aluguel{" +
                "cliente=" + cliente +
                ", carro=" + carro +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                '}';
    }
}
