package dao;

import connection.Conexao;
import model.Paciente;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void salvar(Paciente p) throws SQLException {
        String sql = "INSERT INTO pacientes (nome, bi, data_nascimento, sexo, telefone, email, " +
                     "provincia, municipio, bairro, endereco, tipo_sanguineo, historico_medico, alergias) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1,  p.getNome());
            ps.setString(2,  p.getBi());
            ps.setDate(3,    p.getDataNascimento() != null ? Date.valueOf(p.getDataNascimento()) : null);
            ps.setString(4,  p.getSexo());
            ps.setString(5,  p.getTelefone());
            ps.setString(6,  p.getEmail());
            ps.setString(7,  p.getProvincia());
            ps.setString(8,  p.getMunicipio());
            ps.setString(9,  p.getBairro());
            ps.setString(10, p.getEndereco());
            ps.setString(11, p.getTipoSanguineo());
            ps.setString(12, p.getHistoricoMedico());
            ps.setString(13, p.getAlergias());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) p.setId(rs.getInt(1));
        }
    }

    public void atualizar(Paciente p) throws SQLException {
        String sql = "UPDATE pacientes SET nome=?, bi=?, data_nascimento=?, sexo=?, telefone=?, " +
                     "email=?, provincia=?, municipio=?, bairro=?, endereco=?, tipo_sanguineo=?, " +
                     "historico_medico=?, alergias=? WHERE id=?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1,  p.getNome());
            ps.setString(2,  p.getBi());
            ps.setDate(3,    p.getDataNascimento() != null ? Date.valueOf(p.getDataNascimento()) : null);
            ps.setString(4,  p.getSexo());
            ps.setString(5,  p.getTelefone());
            ps.setString(6,  p.getEmail());
            ps.setString(7,  p.getProvincia());
            ps.setString(8,  p.getMunicipio());
            ps.setString(9,  p.getBairro());
            ps.setString(10, p.getEndereco());
            ps.setString(11, p.getTipoSanguineo());
            ps.setString(12, p.getHistoricoMedico());
            ps.setString(13, p.getAlergias());
            ps.setInt(14,    p.getId());
            ps.executeUpdate();
        }
    }

    /** Inactiva o paciente em vez de o eliminar (boas práticas clínicas). */
    public void inativar(int id) throws SQLException {
        String sql = "UPDATE pacientes SET ativo = FALSE WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Paciente buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapear(rs) : null;
        }
    }

    /** Pesquisa por nome OU por BI (parcial, insensível a maiúsculas). */
    public List<Paciente> pesquisar(String termo) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE ativo = TRUE AND " +
                     "(LOWER(nome) LIKE ? OR bi LIKE ?) ORDER BY nome";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String t = "%" + termo.toLowerCase() + "%";
            ps.setString(1, t);
            ps.setString(2, t);
            return extrairLista(ps.executeQuery());
        }
    }

    public List<Paciente> listarTodos() throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE ativo = TRUE ORDER BY nome";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return extrairLista(ps.executeQuery());
        }
    }

    private List<Paciente> extrairLista(ResultSet rs) throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        while (rs.next()) lista.add(mapear(rs));
        return lista;
    }

    private Paciente mapear(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setBi(rs.getString("bi"));
        Date dn = rs.getDate("data_nascimento");
        if (dn != null) p.setDataNascimento(dn.toLocalDate());
        p.setSexo(rs.getString("sexo"));
        p.setTelefone(rs.getString("telefone"));
        p.setEmail(rs.getString("email"));
        p.setProvincia(rs.getString("provincia"));
        p.setMunicipio(rs.getString("municipio"));
        p.setBairro(rs.getString("bairro"));
        p.setEndereco(rs.getString("endereco"));
        p.setTipoSanguineo(rs.getString("tipo_sanguineo"));
        p.setHistoricoMedico(rs.getString("historico_medico"));
        p.setAlergias(rs.getString("alergias"));
        p.setAtivo(rs.getBoolean("ativo"));
        return p;
    }
}
