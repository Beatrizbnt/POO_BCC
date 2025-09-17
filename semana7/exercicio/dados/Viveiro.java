package dados;

import java.util.ArrayList;
import java.util.List;

public class Viveiro {
    protected String nome;
    protected float comprimento;
    protected float largura;
    protected List<Animal> animais = new ArrayList<>();

    public Viveiro() {}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getComprimento() {
        return comprimento;
    }

    public void setComprimento(float comprimento) {
        this.comprimento = comprimento;
    }

    public float getLargura() {
        return largura;
    }

    public void setLargura(float largura) {
        this.largura = largura;
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    public void setAnimais(List<Animal> animais) {
        this.animais = animais;
    }
    

    public float calculaEspacoOcupado() {
        return comprimento * largura;
    }


    public float espacoDisponivel() {
        float ocupado = 0;
        for (Animal a : animais) {
            ocupado += a.calculaEspacoOcupado();
        }
        return calculaEspacoOcupado() - ocupado;
    }

    public boolean adicionarAnimal(Animal animal) {
        if (animal instanceof Peixe) {
            return false;
        }
         return false;
    }

    public List<Animal> getAnimals() {return this.animais;}
}
