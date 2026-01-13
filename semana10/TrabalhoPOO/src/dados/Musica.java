package dados;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Musica {
    private int id;
    private String titulo;
    private List<Artista> artistas;
    private int duracao; 
    private byte[] arquivoMP3;

    public Musica(String titulo, String caminhoMP3, int duracao) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.artistas = new ArrayList<>();
        this.arquivoMP3 = carregarArquivoMP3(caminhoMP3);
    }

    private byte[] carregarArquivoMP3(String caminho) {
        try {
            Path path = Paths.get(caminho);
            System.out.println("Tentando carregar MP3 de: " + path.toAbsolutePath());
            return Files.readAllBytes(path);
        } catch (IOException e) {
            System.err.println("Erro ao carregar o arquivo MP3: " + e.getMessage());
            return new byte[0];
        }
    }

    public Musica() {
        this.artistas = new java.util.ArrayList<>();
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id =id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public byte[] getArquivoMP3() {
        return arquivoMP3;
    }

    public void setArquivoMP3(byte[] arquivoMP3) {
        this.arquivoMP3 = arquivoMP3;
    }

    public void addArtista(Artista artista) {
        this.artistas.add(artista);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Musica musica = (Musica) o;
        if (this.id != 0 && musica.id != 0) {
            return this.id == musica.id;
        }
        return titulo != null ? titulo.equalsIgnoreCase(musica.titulo) : musica.titulo == null;
    }

    @Override
    public int hashCode() {
        return id != 0 ? id : (titulo != null ? titulo.hashCode() : 0);
    }

    @Override
    public String toString() {
        String nomesArtistas = "";
        if (artistas != null && !artistas.isEmpty()) {
            nomesArtistas = artistas.stream()
                    .map(Artista::getNome)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("");
        }
        return titulo + "\nArtista: " + nomesArtistas + "\nDuração: " + duracao + "s";
    }

}
