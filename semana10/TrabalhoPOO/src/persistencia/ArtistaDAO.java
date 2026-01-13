package persistencia;

import dados.Artista;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistaDAO {
    private static ArtistaDAO instance = null;
    private PreparedStatement selectPorNome;
    private PreparedStatement selectPorId;
    private PreparedStatement insert;
    private PreparedStatement selectAll;
    private PreparedStatement selectArtistasDaMusica;
    
    public static ArtistaDAO getInstance() {
        if (instance == null) {
            instance = new ArtistaDAO();
        }
        return instance;
    }
    
    private ArtistaDAO() {
        Connection conn = ConexaoDB.getConexao();
        try {
            selectPorNome = conn.prepareStatement("SELECT * FROM artista WHERE nome = ?");
            selectPorId = conn.prepareStatement("SELECT * FROM artista WHERE id = ?");
            insert = conn.prepareStatement("INSERT INTO artista (nome) VALUES (?)", Statement.RETURN_GENERATED_KEYS);
            selectAll = conn.prepareStatement("SELECT * FROM artista ORDER BY nome");
            selectArtistasDaMusica = conn.prepareStatement(
                "SELECT a.* FROM artista a " +
                "INNER JOIN musica_artista ma ON a.id = ma.artista_id " +
                "WHERE ma.musica_id = ? ORDER BY a.nome");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public int inserir(Artista artista) {
        try {
            insert.setString(1, artista.getNome());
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
    
    public Artista buscarPorNome(String nome) {
        Artista artista = null;
        try {
            selectPorNome.setString(1, nome);
            ResultSet rs = selectPorNome.executeQuery();
            
            if (rs.next()) {
                artista = new Artista();
                artista.setId(rs.getInt("id"));
                artista.setNome(rs.getString("nome"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artista;
    }
    
    public Artista buscarPorId(int id) {
        Artista artista = null;
        try {
            selectPorId.setInt(1, id);
            ResultSet rs = selectPorId.executeQuery();
            
            if (rs.next()) {
                artista = new Artista();
                artista.setId(rs.getInt("id"));
                artista.setNome(rs.getString("nome"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artista;
    }
    
    public List<Artista> listarTodos() {
        List<Artista> artistas = new ArrayList<>();
        try {
            ResultSet rs = selectAll.executeQuery();
            
            while (rs.next()) {
                Artista artista = new Artista();
                artista.setId(rs.getInt("id"));
                artista.setNome(rs.getString("nome"));
                artistas.add(artista);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artistas;
    }
    
    public List<Artista> listarArtistasDaMusica(int musicaId) {
        List<Artista> artistas = new ArrayList<>();
        try {
            selectArtistasDaMusica.setInt(1, musicaId);
            ResultSet rs = selectArtistasDaMusica.executeQuery();
            
            while (rs.next()) {
                Artista artista = new Artista();
                artista.setId(rs.getInt("id"));
                artista.setNome(rs.getString("nome"));
                artistas.add(artista);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artistas;
    }
}