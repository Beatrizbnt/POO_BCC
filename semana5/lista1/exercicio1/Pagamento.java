package exercicio1;

public class Pagamento {
    private Aluguel aluguel;
    private String metodoPagamento; // Ex: "Cartão", "Pix", "Dinheiro"
    private boolean pago;

    public Pagamento() {
    }

    public Pagamento(Aluguel aluguel, String metodoPagamento) {
        this.aluguel = aluguel;
        this.metodoPagamento = metodoPagamento;
        this.pago = false;
    }

    public Aluguel getAluguel() {
        return aluguel;
    }

    public void setAluguel(Aluguel aluguel) {
        this.aluguel = aluguel;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pagamento other = (Pagamento) obj;
        if (aluguel == null) {
            if (other.aluguel != null) return false;
        } else if (!aluguel.equals(other.aluguel)) return false;
        if (metodoPagamento == null) {
            if (other.metodoPagamento != null) return false;
        } else if (!metodoPagamento.equals(other.metodoPagamento)) return false;
        return pago == other.pago;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "aluguel=" + aluguel +
                ", metodoPagamento='" + metodoPagamento + '\'' +
                ", pago=" + pago +
                '}';
    }
    


}
