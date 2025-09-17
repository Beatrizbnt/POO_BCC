package exercicio2;
import exercicio1.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;


public class Main {

    public static void main(String[] args) {
        Carro carro1 = new Carro("Fusca", "Volkswagen", "ABC-1234", 100.0);
        Carro carro2 = new Carro();
        carro2.setModelo("Civic");
        carro2.setMarca("Honda");
        carro2.setPlaca("XYZ-5678");
        carro2.setPrecoPorDia(150.0);
        Carro carro3 = new Carro("Hilux", "Toyota", "ABC-1834", 400.0);
        Carro carro4 = new Carro("Renegade", "Jeep", "ABC-5678", 300.0);

        Cliente cliente1 = new Cliente("João", "123456789");
        Cliente cliente2 = new Cliente();
        cliente2.setNome("Maria");
        cliente2.setCpf("987654321");
        Cliente cliente3 = new Cliente("José", "123456789");

        Agencia agencia1 = new Agencia("Localiza");
        agencia1.addCarro(carro1);
        agencia1.addCarro(carro2);
        agencia1.addCarro(carro4);
        agencia1.addCliente(cliente1);
        agencia1.addCliente(cliente2);

        Agencia agencia2 = new Agencia();
        agencia2.setNome("Aluga aqui");
        agencia2.addCarro(carro3);
        agencia2.addCliente(cliente3);

        Aluguel aluguel1 = new Aluguel(cliente1, carro1, LocalDate.parse("2023-10-01"), LocalDate.parse("2023-10-05"));
        Aluguel aluguel2 = new Aluguel();
        aluguel2.setCliente(cliente2);
        aluguel2.setCarro(carro2);
        aluguel2.setDataInicio(LocalDate.parse("2023-10-03"));
        aluguel2.setDataFim(LocalDate.parse("2023-10-07"));

        Pagamento pagamento1 = new Pagamento(aluguel1, "Cartão de Crédito");
        Pagamento pagamento2 = new Pagamento();
        pagamento2.setAluguel(aluguel2);
        pagamento2.setMetodoPagamento("Pix");

        System.out.println("Agencias:");
        System.out.println(" - " + agencia1.getNome() 
                           + " | Carros: " + agencia1.getCarros().size() 
                           + " | Clientes: " + agencia1.getClientes().size());
        System.out.println(" - " + agencia2.getNome() 
                           + " | Carros: " + agencia2.getCarros().size() 
                           + " | Clientes: " + agencia2.getClientes().size());

        System.out.println("\nAluguéis:");
        System.out.println(" - " + aluguel1.getCliente().getNome() 
                           + " | " + aluguel1.getCarro().getModelo() 
                           + " | " + aluguel1.getDataInicio() 
                           + " a " + aluguel1.getDataFim());
        System.out.println(" - " + aluguel2.getCliente().getNome() 
                           + " | " + aluguel2.getCarro().getModelo() 
                           + " | " + aluguel2.getDataInicio() 
                           + " a " + aluguel2.getDataFim());

        System.out.println("\nCarros:");
        for (Carro carro : agencia1.getCarros()) {
            System.out.println(" - " + carro.getModelo() + " | " + carro.getMarca() + " | " + carro.getPlaca() + " | " + carro.getPrecoPorDia());
        }
        for (Carro carro : agencia2.getCarros()) {
            System.out.println(" - " + carro.getModelo() + " | " + carro.getMarca() + " | " + carro.getPlaca() + " | " + carro.getPrecoPorDia());
        }

        System.out.println("\nClientes:");
        for (Cliente cliente : agencia1.getClientes()) {
            System.out.println(" - " + cliente.getNome() + " | " + cliente.getCpf());
        }
        for (Cliente cliente : agencia2.getClientes()) {
            System.out.println(" - " + cliente.getNome() + " | " + cliente.getCpf());
        }

        System.out.println("\nPagamentos:");
        System.out.println(" - " + pagamento1.getAluguel().getCliente().getNome() 
                           + " | " + pagamento1.getAluguel().getCarro().getModelo() 
                           + " | " + pagamento1.getMetodoPagamento());
        System.out.println(" - " + pagamento2.getAluguel().getCliente().getNome() 
                           + " | " + pagamento2.getAluguel().getCarro().getModelo() 
                           + " | " + pagamento2.getMetodoPagamento());

    }
}
