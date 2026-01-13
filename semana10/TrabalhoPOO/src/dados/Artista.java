package dados;

import java.util.ArrayList;
import java.util.List;


public class Artista {
    private int id;
    private String nome;  
    private List<Musica> musicas;  

    public Artista(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>(); 
    }

    public Artista() {
        this.musicas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
    }

    public void addMusica(Musica musica) {
        if (musica != null && !this.musicas.contains(musica)) {
            this.musicas.add(musica);
        }
    }

    @Override
    public String toString() {
        return nome;
    }
}