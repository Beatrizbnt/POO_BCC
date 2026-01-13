package dados;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private Integer id;
    private String nome;
    private Usuario usuario;
    private List<Musica> musicas;

    public Playlist(String nome, Usuario usuario) {
        this.nome = nome;
        this.usuario = usuario;
        this.musicas = new ArrayList<>();
    }

    public Playlist() {
        this.musicas = new ArrayList<>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    public void addMusica(Musica musica) {
        if (musica != null && !this.musicas.contains(musica)) {
            this.musicas.add(musica);
        }
    }

    @Override
    public String toString() {
        String titulosMusicas = musicas.stream()
                .map(Musica::getTitulo)
                .reduce((a, b) -> a + ", " + b)
                .orElse("");
        return nome + ", \nPlaylist de: " + usuario.getNome() + ", \nMúsicas da playlist:\n " + titulosMusicas;
    }
}