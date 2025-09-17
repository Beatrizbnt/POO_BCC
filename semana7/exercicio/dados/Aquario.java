package dados;

import java.util.ArrayList; 

public class Aquario extends Viveiro {
    private float altura;
    private float temperatura;

    public Aquario() {
      
        this.animais = new ArrayList<Animal>(); 
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public float calculaEspacoOcupado() {
        return largura * comprimento * altura;
    }

    @Override
    public float espacoDisponivel() {
        float ocupado = 0;
        for (Animal a : animais) {
            if (a != null) {
                ocupado += a.calculaEspacoOcupado();
            }
        }
        return calculaEspacoOcupado() - ocupado;
    } 

    @Override
    public boolean adicionarAnimal(Animal animal) {
        if (!(animal instanceof Peixe)) {
            System.err.println("Erro: Apenas peixes podem ser adicionados em aquários.");
            return false;
        }

        Peixe peixe = (Peixe) animal;

        if (Math.abs(this.temperatura - peixe.getTemperaturaIdeal()) > 3) {
            System.err.println("Erro: Temperatura inadequada para o peixe.");
            return false;
        }

        float espacoNecessario = peixe.calculaEspacoOcupado() * 0.7f;
        if (espacoDisponivel() >= espacoNecessario) {
            animais.add(peixe);
            return true;
        } else {
            System.err.println("Erro: Espaço insuficiente no aquário.");
            return false;
        }
    }
}