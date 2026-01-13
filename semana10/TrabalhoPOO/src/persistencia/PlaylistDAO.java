package persistencia;

import dados.Musica;
import dados.Playlist;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO {
    private static PlaylistDAO instance = null;
    private PreparedStatement selectPorUsuario;
    private PreparedStatement insert;
    private PreparedStatement deletePlaylist;
    private PreparedStatement insertPlaylistMusica;
    private PreparedStatement deletePlaylistMusica;
    private PreparedStatement selectMusicasDaPlaylist;
    
    public static PlaylistDAO getInstance() {
        if (instance == null) {
            instance = new PlaylistDAO();
        }
        return instance;
    }
    
    private PlaylistDAO() {
        Connection conn = ConexaoDB.getConexao();
        try {
            selectPorUsuario = conn.prepareStatement("SELECT * FROM playlist WHERE usuario_id = ? ORDER BY nome");
            insert = conn.prepareStatement("INSERT INTO playlist (nome, usuario_id) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
            deletePlaylist = conn.prepareStatement("DELETE FROM playlist WHERE id = ?");
            insertPlaylistMusica = conn.prepareStatement("INSERT INTO playlist_musica (playlist_id, musica_id) VALUES (?, ?)");
            deletePlaylistMusica = conn.prepareStatement("DELETE FROM playlist_musica WHERE playlist_id = ? AND musica_id = ?");
            selectMusicasDaPlaylist = conn.prepareStatement(
                "SELECT m.* FROM musica m " +
                "INNER JOIN playlist_musica pm ON m.id = pm.musica_id " +
                "WHERE pm.playlist_id = ? ORDER BY m.titulo");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public int inserir(Playlist playlist, int usuarioId) {
        try {
            insert.setString(1, playlist.getNome());
            insert.setInt(2, usuarioId);
            insert.executeUpdate();
            
            ResultSet rs = insert.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public List<Playlist> listarPlaylistsDoUsuario(int usuarioId) {
        List<Playlist> playlists = new ArrayList<>();
        try {
            selectPorUsuario.setInt(1, usuarioId);
            ResultSet rs = selectPorUsuario.executeQuery();
            
            while (rs.next()) {
                Playlist playlist = new Playlist();
                int playlistId = rs.getInt("id");
                playlist.setId(playlistId);
                playlist.setNome(rs.getString("nome"));
                
                List<Musica> musicas = listarMusicasDaPlaylist(playlistId);
                for (Musica m : musicas) {
                    playlist.addMusica(m);
                }
                
                playlists.add(playlist);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return playlists;
    }
    
    public List<Musica> listarMusicasDaPlaylist(int playlistId) {
        List<Musica> musicas = new ArrayList<>();
        try {
            selectMusicasDaPlaylist.setInt(1, playlistId);
            ResultSet rs = selectMusicasDaPlaylist.executeQuery();
            
            while (rs.next()) {
                Musica musica = new Musica();
                int id = rs.getInt("id");
                musica.setId(id);
                musica.setTitulo(rs.getString("titulo"));
                musica.setDuracao(rs.getInt("duracao"));
                musica.setArquivoMP3(rs.getBytes("arquivo_mp3"));
                musica.setArtistas(ArtistaDAO.getInstance().listarArtistasDaMusica(id));
                musicas.add(musica);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return musicas;
    }
    
    public void adicionarMusica(int playlistId, int musicaId) {
        try {
            insertPlaylistMusica.setInt(1, playlistId);
            insertPlaylistMusica.setInt(2, musicaId);
            insertPlaylistMusica.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void removerMusica(int playlistId, int musicaId) {
        try {
            deletePlaylistMusica.setInt(1, playlistId);
            deletePlaylistMusica.setInt(2, musicaId);
            deletePlaylistMusica.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deletar(int playlistId) {
        try {
            deletePlaylist.setInt(1, playlistId);
            deletePlaylist.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}