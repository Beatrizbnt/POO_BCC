package negocio;

import dados.*;
import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;
import persistencia.*;
import java.io.ByteArrayInputStream;
import java.util.List;

public class Sistema {
    private UsuarioDAO usuarioDAO;
    private ArtistaDAO artistaDAO;
    private MusicaDAO musicaDAO;
    private PlaylistDAO playlistDAO;

    public Sistema() {
        this.usuarioDAO = UsuarioDAO.getInstance();
        this.artistaDAO = ArtistaDAO.getInstance();
        this.musicaDAO = MusicaDAO.getInstance();
        this.playlistDAO = PlaylistDAO.getInstance();
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode estar vazio!");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode estar vazio!");
        }
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode estar vazia!");
        }
        
        if (usuarioDAO.buscarPorEmail(email) != null) {
            throw new IllegalArgumentException("Email já cadastrado!");
        }
        
        Usuario usuario = new Usuario(nome, email, senha);
        int id = usuarioDAO.inserir(usuario);
        usuario.setId(id);
        return usuario;
    }

    public Usuario login(String email, String senha) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode estar vazio!");
        }
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode estar vazia!");
        }
        
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        
        if (usuario != null && usuario.getSenha().equals(senha)) {
            // Carrega playlists e favoritas do banco
            List<Playlist> playlists = playlistDAO.listarPlaylistsDoUsuario(usuario.getId());
            List<Musica> favoritas = musicaDAO.listarFavoritas(usuario.getId());
            
            // Associa ao usuário
            for (Playlist p : playlists) {
                usuario.addPlaylist(p);
            }
            for (Musica m : favoritas) {
                usuario.addMusicaFavorita(m);
            }
            
            return usuario;
        }
        
        return null;
    }

    public void cadastrarMusica(Musica musica) {
        if (musica == null) throw new IllegalArgumentException("Música inválida");
        if (musica.getTitulo() == null || musica.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título obrigatório");
        }
        
        if (musicaDAO.buscarPorTitulo(musica.getTitulo()) != null) {
            throw new IllegalArgumentException("Música já cadastrada no sistema!");
        }
        
        int id = musicaDAO.inserir(musica);
        musica.setId(id);
    }

    
    public Artista cadastrarArtista(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do artista não pode estar vazio!");
        }
        
        Artista existente = artistaDAO.buscarPorNome(nome);
        if (existente != null) {
            throw new IllegalArgumentException("Artista já cadastrado!");
        }
        
        Artista artista = new Artista(nome);
        int id = artistaDAO.inserir(artista);
        artista.setId(id);
        return artista;
    }
    
    public List<Artista> listarArtistas() {
        return artistaDAO.listarTodos();
    }

    
    public List<Musica> listarMusicas() {
        return musicaDAO.listarTodas();
    }
    
    public void tocarPreview(Musica musica) {
        try {
            if (musica == null) {
                throw new IllegalArgumentException("Música não pode ser nula!");
            }
            
            byte[] arquivoMP3 = musica.getArquivoMP3();
            
            if (arquivoMP3 == null || arquivoMP3.length == 0) {
                throw new IllegalStateException("Arquivo MP3 não carregado!");
            }
            
            ByteArrayInputStream inputStream = new ByteArrayInputStream(arquivoMP3);
            Player player = new Player(inputStream);
            
            System.out.println("Tocando preview de: " + musica.getTitulo());
            player.play(300);
            
        } catch (JavaLayerException e) {
            throw new RuntimeException("Erro ao reproduzir áudio", e);
        }
    }
    
   public Playlist criarPlaylist(String nome, Usuario usuario) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode estar vazio!");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário inválido!");
        }
    
        for (Playlist p : usuario.getPlaylists()) {
            if (p.getNome().equalsIgnoreCase(nome.trim())) {
                throw new IllegalArgumentException("Você já possui uma playlist com este nome!");
            }
        }
        
        Playlist playlist = new Playlist(nome, usuario);
        int id = playlistDAO.inserir(playlist, usuario.getId());
        playlist.setId(id);
        usuario.addPlaylist(playlist);
        return playlist;
    }


    public void removerPlaylist(Playlist playlist, Usuario usuario) {
        if (playlist == null || usuario == null) {
            throw new IllegalArgumentException("Playlist ou usuário inválidos!");
        }
        
        playlistDAO.deletar(playlist.getId());
        
        usuario.getPlaylists().remove(playlist);
    }

    public boolean adicionarMusicaPlaylist(Usuario usuario, String nomePlaylist, Musica musica) {
        if (usuario == null || musica == null) {
            throw new IllegalArgumentException("Usuário ou música inválidos!");
        }
        
        for (Playlist p : usuario.getPlaylists()) {
            if (p.getNome().equalsIgnoreCase(nomePlaylist)) {
                if (p.getMusicas().contains(musica)) {
                    throw new IllegalArgumentException("Esta música já está nesta playlist!");
                }
                
                playlistDAO.adicionarMusica(p.getId(), musica.getId());
                p.addMusica(musica);
                return true;
            }
        }
        return false;
    }
    
    public boolean removerMusicaPlaylist(Usuario usuario, String nomePlaylist, Musica musica) {
        if (usuario == null || musica == null) {
            throw new IllegalArgumentException("Usuário ou música inválidos!");
        }
        
        for (Playlist p : usuario.getPlaylists()) {
            if (p.getNome().equalsIgnoreCase(nomePlaylist)) {
                playlistDAO.removerMusica(p.getId(), musica.getId());
                p.getMusicas().remove(musica);
                return true;
            }
        }
        
        return false;
    }
    
    public void adicionarFavorita(Usuario usuario, Musica musica) {
        if (usuario == null || musica == null) {
            throw new IllegalArgumentException("Usuário ou música inválidos!");
        }
        
        if (usuario.getMusicasFavoritas().contains(musica)) {
             throw new IllegalArgumentException("Esta música já é favorita!");
        }
        
        musicaDAO.adicionarFavorita(usuario.getId(), musica.getId());
        usuario.addMusicaFavorita(musica);
    }
    
    
    public void removerFavorita(Usuario usuario, Musica musica) {
        if (usuario == null || musica == null) {
            throw new IllegalArgumentException("Usuário ou música inválidos!");
        }
        
        musicaDAO.removerFavorita(usuario.getId(), musica.getId());
        usuario.getMusicasFavoritas().remove(musica);
    }
}