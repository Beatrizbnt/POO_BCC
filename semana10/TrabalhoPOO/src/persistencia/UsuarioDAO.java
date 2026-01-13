package persistencia;

import dados.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private static UsuarioDAO instance = null;
    private PreparedStatement selectPorEmail;
    private PreparedStatement selectPorId;
    private PreparedStatement insert;
    private PreparedStatement selectAll;
    
    public static UsuarioDAO getInstance() {
        if (instance == null) {
            instance = new UsuarioDAO();
        }
        return instance;
    }
    
    private UsuarioDAO() {
        Connection conn = ConexaoDB.getConexao();
        try {
            selectPorEmail = conn.prepareStatement("SELECT * FROM usuario WHERE email = ?");
            selectPorId = conn.prepareStatement("SELECT * FROM usuario WHERE id = ?");
            insert = conn.prepareStatement("INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            selectAll = conn.prepareStatement("SELECT * FROM usuario ORDER BY nome");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public int inserir(Usuario usuario) {
        try {
            insert.setString(1, usuario.getNome());
            insert.setString(2, usuario.getEmail());
            insert.setString(3, usuario.getSenha());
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
    
    public Usuario buscarPorEmail(String email) {
        Usuario usuario = null;
        try {
            selectPorEmail.setString(1, email);
            ResultSet rs = selectPorEmail.executeQuery();
            
            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }
    
    public Usuario buscarPorId(int id) {
        Usuario usuario = null;
        try {
            selectPorId.setInt(1, id);
            ResultSet rs = selectPorId.executeQuery();
            
            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }
    
    public List<Usuario> listarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            ResultSet rs = selectAll.executeQuery();
            
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }
}