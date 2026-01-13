package dados;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private Integer id;
    private String nome;
    private String email;
    private String senha;
    private List<Playlist> playlists;
    private List<Musica> musicasFavoritas;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.playlists = new ArrayList<>();
        this.musicasFavoritas = new ArrayList<>();
    }

    public Usuario() {
        this.playlists = new ArrayList<>();
        this.musicasFavoritas = new ArrayList<>();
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public List<Musica> getMusicasFavoritas() {
        return musicasFavoritas;
    }

    public void addMusicaFavorita(Musica musica) {
        if (musica != null && !this.musicasFavoritas.contains(musica)) {
            this.musicasFavoritas.add(musica);
        }
    }

    public void addPlaylist(Playlist playlist) {
        if (playlist != null && !this.playlists.contains(playlist)) {
            this.playlists.add(playlist);
        }
    }

    @Override
    public String toString() {
        return "Usuário: " + nome + " | Email: " + email;
    }
}