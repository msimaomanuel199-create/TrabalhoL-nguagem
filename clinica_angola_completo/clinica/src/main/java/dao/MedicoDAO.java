package dao;

import connection.Conexao;
import model.Medico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public void salvar(Medico m) throws SQLException {
        String sql = "INSERT INTO medicos (nome, numero_om, especialidade, telefone, email, provincia) " +
                     "VALUES (?,?,?,?,?,?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getNome());
            ps.setString(2, m.getNumeroOm());
            ps.setString(3, m.getEspecialidade());
            ps.setString(4, m.getTelefone());
            ps.setString(5, m.getEmail());
            ps.setString(6, m.getProvincia());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) m.setId(rs.getInt(1));
        }
    }

    public void atualizar(Medico m) throws SQLException {
        String sql = "UPDATE medicos SET nome=?, numero_om=?, especialidade=?, " +
                     "telefone=?, email=?, provincia=? WHERE id=?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNome());
            ps.setString(2, m.getNumeroOm());
            ps.setString(3, m.getEspecialidade());
            ps.setString(4, m.getTelefone());
            ps.setString(5, m.getEmail());
            ps.setString(6, m.getProvincia());
            ps.setInt(7,    m.getId());
            ps.executeUpdate();
        }
    }

    public void inativar(int id) throws SQLException {
        String sql = "UPDATE medicos SET ativo = FALSE WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Medico buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM medicos WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapear(rs) : null;
        }
    }

    public List<Medico> listarTodos() throws SQLException {
        String sql = "SELECT * FROM medicos WHERE ativo = TRUE ORDER BY nome";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return extrairLista(ps.executeQuery());
        }
    }

    public List<Medico> pesquisar(String termo) throws SQLException {
        String sql = "SELECT * FROM medicos WHERE ativo = TRUE AND " +
                     "(LOWER(nome) LIKE ? OR LOWER(especialidade) LIKE ? OR numero_om LIKE ?) ORDER BY nome";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String t = "%" + termo.toLowerCase() + "%";
            ps.setString(1, t);
            ps.setString(2, t);
            ps.setString(3, t);
            return extrairLista(ps.executeQuery());
        }
    }

    private List<Medico> extrairLista(ResultSet rs) throws SQLException {
        List<Medico> lista = new ArrayList<>();
        while (rs.next()) lista.add(mapear(rs));
        return lista;
    }

    private Medico mapear(ResultSet rs) throws SQLException {
        Medico m = new Medico();
        m.setId(rs.getInt("id"));
        m.setNome(rs.getString("nome"));
        m.setNumeroOm(rs.getString("numero_om"));
        m.setEspecialidade(rs.getString("especialidade"));
        m.setTelefone(rs.getString("telefone"));
        m.setEmail(rs.getString("email"));
        m.setProvincia(rs.getString("provincia"));
        m.setAtivo(rs.getBoolean("ativo"));
        return m;
    }
}
