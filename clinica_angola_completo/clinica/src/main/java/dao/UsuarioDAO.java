package dao;

import connection.Conexao;
import model.Usuario;
import util.Mensagens;

import java.sql.*;

public class UsuarioDAO {

    /** Autentica o utilizador e devolve o objecto Usuario, ou null se inválido. */
    public Usuario autenticar(String username, String senhaHash) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND senha = ? AND ativo = TRUE";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, senhaHash);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapear(rs);
            }
        }
        return null;
    }

    /** Salva um novo utilizador na base de dados. */
    public void salvar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, username, senha, perfil) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getUsername());
            ps.setString(3, u.getSenha());
            ps.setString(4, u.getPerfil());
            ps.executeUpdate();
        }
    }

    /** Verifica se um username já existe. */
    public boolean usernameExiste(String username) throws SQLException {
        String sql = "SELECT id FROM usuarios WHERE username = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setNome(rs.getString("nome"));
        u.setUsername(rs.getString("username"));
        u.setSenha(rs.getString("senha"));
        u.setPerfil(rs.getString("perfil"));
        u.setAtivo(rs.getBoolean("ativo"));
        return u;
    }
}
