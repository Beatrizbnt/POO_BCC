package semana6.AULA_PRATICA5.exercicio1.apresentacao;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import semana6.AULA_PRATICA5.exercicio1.dados.Contato;
import semana6.AULA_PRATICA5.exercicio1.negocio.ListaTelefonica;

public class Main {

    private static ListaTelefonica listaTelefonica = new ListaTelefonica();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        adicionarContato();
                        break;
                    case 2:
                        removerContato();
                        break;
                    case 3:
                        exibirContatos();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                opcao = -1;
            }
            System.out.println();
        }
    }

    private static void exibirMenu() {
        System.out.println("--- Agenda Telefônica ---");
        System.out.println("1. Adicionar Contato");
        System.out.println("2. Remover Contato");
        System.out.println("3. Exibir Todos os Contatos");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    public static Contato novoContato() {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        int telefone = -1;
        
        while(telefone == -1) {
            try {
                System.out.print("Digite o telefone: ");
                telefone = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Telefone inválido. Por favor, digite apenas números.");
            }
        }
        
        return new Contato(nome, telefone);
    }
    
    public static void adicionarContato() {
        System.out.println("\n--- Adicionar Novo Contato ---");
        Contato contato = novoContato();
        if (listaTelefonica.adicionarContato(contato)) {
            System.out.println("Contato adicionado com sucesso!");
        } else {
            System.out.println("Erro: Contato já existente.");
        }
    }
    
    public static void exibirContatos() {
        System.out.println("\n--- Lista de Contatos ---");
        Map<Character, List<Contato>> contatos = listaTelefonica.buscarContatos();
        boolean agendaVazia = true;

        for (char i = 'A'; i <= 'Z'; i++) {
            List<Contato> contatosDaLetra = contatos.get(i);
            if (contatosDaLetra != null && !contatosDaLetra.isEmpty()) {
                agendaVazia = false;
                System.out.println(i + ":");
                for (Contato contato : contatosDaLetra) {
                    System.out.println("  " + contato.getNome() + ": " + contato.getTelefone());
                }
            }
        }

        if (agendaVazia) {
            System.out.println("A agenda está vazia.");
        }
    }

    public static void exibirContatos(char letra) {
        List<Contato> contatosDaLetra = listaTelefonica.buscarContatos(letra);
        if (contatosDaLetra == null || contatosDaLetra.isEmpty()) {
            System.out.println("Nenhum contato encontrado com a inicial '" + letra + "'.");
            return;
        }

        System.out.println("Contatos com a inicial '" + letra + "':");
        for (int i = 0; i < contatosDaLetra.size(); i++) {
            Contato contato = contatosDaLetra.get(i);
            System.out.println((i + 1) + ". " + contato.getNome() + ": " + contato.getTelefone());
        }
    }

    public static void removerContato() {
        System.out.println("\n--- Remover Contato ---");
        System.out.print("Digite a inicial do contato que deseja remover: ");
        String input = scanner.nextLine();

        if (input.length() != 1) {
            System.out.println("Entrada inválida. Por favor, digite apenas uma letra.");
            return;
        }

        char inicial = input.toUpperCase().charAt(0);
        List<Contato> contatosParaRemover = listaTelefonica.buscarContatos(inicial);

        if (contatosParaRemover == null || contatosParaRemover.isEmpty()) {
            System.out.println("Nenhum contato encontrado com essa inicial.");
            return;
        }

        exibirContatos(inicial);
        
        System.out.print("Escolha o número do contato para remover (ou 0 para cancelar): ");
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            if (escolha > 0 && escolha <= contatosParaRemover.size()) {
                Contato contatoRemovido = contatosParaRemover.get(escolha - 1);
                if (listaTelefonica.removerContato(contatoRemovido)) {
                    System.out.println("Contato '" + contatoRemovido.getNome() + "' removido com sucesso!");
                } else {
                    System.out.println("Não foi possível remover o contato.");
                }
            } else if (escolha != 0) {
                System.out.println("Número inválido.");
            } else {
                System.out.println("Operação de remoção cancelada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
        }
    }
}
