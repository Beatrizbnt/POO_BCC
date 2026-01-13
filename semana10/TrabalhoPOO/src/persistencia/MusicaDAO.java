package persistencia;

import dados.Artista;
import dados.Musica;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MusicaDAO {
    private static MusicaDAO instance = null;
    private PreparedStatement selectPorId;
    private PreparedStatement selectPorTitulo;
    private PreparedStatement insert;
    private PreparedStatement selectAll;
    private PreparedStatement insertMusicaArtista;
    private PreparedStatement selectFavoritas;
    private PreparedStatement insertFavorita;
    private PreparedStatement deleteFavorita;
    
    public static MusicaDAO getInstance() {
        if (instance == null) {
            instance = new MusicaDAO();
        }
        return instance;
    }
    
    private MusicaDAO() {
        Connection conn = ConexaoDB.getConexao();
        try {
            selectPorId = conn.prepareStatement("SELECT * FROM musica WHERE id = ?");
            selectPorTitulo = conn.prepareStatement("SELECT * FROM musica WHERE titulo = ?");
            insert = conn.prepareStatement("INSERT INTO musica (titulo, duracao, arquivo_mp3) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            selectAll = conn.prepareStatement("SELECT * FROM musica ORDER BY titulo");
            insertMusicaArtista = conn.prepareStatement("INSERT INTO musica_artista (musica_id, artista_id) VALUES (?, ?)");
            selectFavoritas = conn.prepareStatement(
                "SELECT m.* FROM musica m " +
                "INNER JOIN musica_favorita mf ON m.id = mf.musica_id " +
                "WHERE mf.usuario_id = ? ORDER BY m.titulo");
            insertFavorita = conn.prepareStatement("INSERT INTO musica_favorita (usuario_id, musica_id) VALUES (?, ?)");
            deleteFavorita = conn.prepareStatement("DELETE FROM musica_favorita WHERE usuario_id = ? AND musica_id = ?");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public int inserir(Musica musica) {
        try {
            insert.setString(1, musica.getTitulo());
            insert.setInt(2, musica.getDuracao());
            insert.setBytes(3, musica.getArquivoMP3());
            insert.executeUpdate();
            
            ResultSet rs = insert.getGeneratedKeys();
            if (rs.next()) {
                int musicaId = rs.getInt(1);
                
                // Insere os artistas da música
                if (musica.getArtistas() != null) {
                    for (Artista artista : musica.getArtistas()) {
                        insertMusicaArtista.setInt(1, musicaId);
                        insertMusicaArtista.setInt(2, artista.getId());
                        insertMusicaArtista.executeUpdate();
                    }
                }
                
                return musicaId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public Musica buscarPorId(int id) {
        Musica musica = null;
        try {
            selectPorId.setInt(1, id);
            ResultSet rs = selectPorId.executeQuery();
            
            if (rs.next()) {
                musica = new Musica();
                musica.setId(rs.getInt("id"));
                musica.setTitulo(rs.getString("titulo"));
                musica.setDuracao(rs.getInt("duracao"));
                musica.setArquivoMP3(rs.getBytes("arquivo_mp3"));
                musica.setArtistas(ArtistaDAO.getInstance().listarArtistasDaMusica(id));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return musica;
    }
    
    public Musica buscarPorTitulo(String titulo) {
        Musica musica = null;
        try {
            
            selectPorTitulo.setString(1, titulo);
            ResultSet rs = selectPorTitulo.executeQuery();
            
            if (rs.next()) {
                musica = new Musica();
                musica.setId(rs.getInt("id"));
                musica.setTitulo(rs.getString("titulo"));
                musica.setDuracao(rs.getInt("duracao"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return musica;
    }

    public List<Musica> listarTodas() {
        List<Musica> musicas = new ArrayList<>();
        try {
            ResultSet rs = selectAll.executeQuery();
            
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
    
    public List<Musica> listarFavoritas(int usuarioId) {
        List<Musica> musicas = new ArrayList<>();
        try {
            selectFavoritas.setInt(1, usuarioId);
            ResultSet rs = selectFavoritas.executeQuery();
            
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
    
    public void adicionarFavorita(int usuarioId, int musicaId) {
        try {
            insertFavorita.setInt(1, usuarioId);
            insertFavorita.setInt(2, musicaId);
            insertFavorita.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void removerFavorita(int usuarioId, int musicaId) {
        try {
            deleteFavorita.setInt(1, usuarioId);
            deleteFavorita.setInt(2, musicaId);
            deleteFavorita.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}