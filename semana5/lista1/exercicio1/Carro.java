package exercicio1;

public class Carro {
    private String modelo;
    private String marca;
    private String placa;
    private double precoPorDia;
    private boolean disponivel;

    public Carro(){}

    public Carro(String modelo, String marca, String placa, double precoPorDia) {
        this.modelo = modelo;
        this.marca = marca;
        this.placa = placa;
        this.precoPorDia = precoPorDia;
        this.disponivel = true;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getPrecoPorDia() {
        return precoPorDia;
    }

    public void setPrecoPorDia(double precoPorDia) {
        this.precoPorDia = precoPorDia;
    }

    public boolean isDisponivel() {
        if (disponivel) {
            System.out.println("O carro " + modelo + " está disponível.");
        } else {
            System.out.println("O carro " + modelo + " não está disponível.");
        }
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Carro carro = (Carro) obj;
        return placa != null && placa.equals(carro.placa);
    }

    @Override
    public String toString() {
        return "Carro{" +
                "modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                ", placa='" + placa + '\'' +
                ", precoPorDia=" + precoPorDia +
                ", disponivel=" + disponivel +
                '}';
    }
}
