public class Main {
    public static void main(String[] args){
        Grupo g = new Grupo();

        Pessoa p1 = new Pessoa();
        p1.setNome("Joao");
        p1.setAltura(1.70f);
        p1.setIdade(22);
        p1.setMassa(69.5f);

        Pessoa p2 = new Pessoa();
        p2.setNome("Maria");
        p2.setAltura(1.50f);
        p2.setIdade(19);
        p2.setMassa(48.7f);

        Pessoa p3 = new Pessoa();
        p3.setNome("Jose");
        p3.setAltura(1.68f);
        p3.setIdade(89);
        p3.setMassa(62.5f);

        Pessoa p4 = new Pessoa();
        p4.setNome("Ana");        
        p4.setAltura(1.80f);
        p4.setIdade(19);
        p4.setMassa(70.5f);

        Pessoa p5 = new Pessoa();
        p5.setNome("Paulo");        
        p5.setAltura(1.60f);
        p5.setIdade(13);
        p5.setMassa(50.5f);

        g.setPessoa(p1);
        g.setPessoa(p2);
        g.setPessoa(p3);
        g.setPessoa(p4);
        g.setPessoa(p5);

        g.ordena();

        for(int i=0; i<5; i++){
            System.out.println(g.getPessoas(i).getNome() + " - IMC: " + g.getPessoas(i).calculaIMC());
        }
    }
}