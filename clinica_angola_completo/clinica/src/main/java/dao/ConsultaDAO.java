package dao;

import connection.Conexao;
import model.Consulta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public void salvar(Consulta c) throws SQLException {
        String sql = "INSERT INTO consultas (paciente_id, medico_id, data_hora, motivo, status, valor_kz, observacoes) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getPacienteId());
            ps.setInt(2, c.getMedicoId());
            ps.setTimestamp(3, Timestamp.valueOf(c.getDataHora()));
            ps.setString(4, c.getMotivo());
            ps.setString(5, c.getStatus());
            ps.setDouble(6, c.getValorKz());
            ps.setString(7, c.getObservacoes());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) c.setId(rs.getInt(1));
        }
    }

    public void atualizarStatus(int id, String novoStatus) throws SQLException {
        String sql = "UPDATE consultas SET status = ? WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, novoStatus);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void atualizar(Consulta c) throws SQLException {
        String sql = "UPDATE consultas SET paciente_id=?, medico_id=?, data_hora=?, " +
                     "motivo=?, status=?, valor_kz=?, observacoes=? WHERE id=?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getPacienteId());
            ps.setInt(2, c.getMedicoId());
            ps.setTimestamp(3, Timestamp.valueOf(c.getDataHora()));
            ps.setString(4, c.getMotivo());
            ps.setString(5, c.getStatus());
            ps.setDouble(6, c.getValorKz());
            ps.setString(7, c.getObservacoes());
            ps.setInt(8, c.getId());
            ps.executeUpdate();
        }
    }

    /** Verifica se o médico já tem consulta marcada nesse horário (evita conflito). */
    public boolean existeConflito(int medicoId, Timestamp dataHora, int consultaIdIgnorar) throws SQLException {
        String sql = "SELECT id FROM consultas WHERE medico_id = ? AND data_hora = ? " +
                     "AND status NOT IN ('CANCELADA') AND id != ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, medicoId);
            ps.setTimestamp(2, dataHora);
            ps.setInt(3, consultaIdIgnorar);
            return ps.executeQuery().next();
        }
    }

    public List<Consulta> listarTodas() throws SQLException {
        String sql = "SELECT c.*, p.nome AS nome_paciente, m.nome AS nome_medico " +
                     "FROM consultas c " +
                     "JOIN pacientes p ON c.paciente_id = p.id " +
                     "JOIN medicos m   ON c.medico_id   = m.id " +
                     "ORDER BY c.data_hora DESC";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return extrairLista(ps.executeQuery());
        }
    }

    public List<Consulta> listarPorPaciente(int pacienteId) throws SQLException {
        String sql = "SELECT c.*, p.nome AS nome_paciente, m.nome AS nome_medico " +
                     "FROM consultas c " +
                     "JOIN pacientes p ON c.paciente_id = p.id " +
                     "JOIN medicos m   ON c.medico_id   = m.id " +
                     "WHERE c.paciente_id = ? ORDER BY c.data_hora DESC";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pacienteId);
            return extrairLista(ps.executeQuery());
        }
    }

    public List<Consulta> listarPorMedico(int medicoId) throws SQLException {
        String sql = "SELECT c.*, p.nome AS nome_paciente, m.nome AS nome_medico " +
                     "FROM consultas c " +
                     "JOIN pacientes p ON c.paciente_id = p.id " +
                     "JOIN medicos m   ON c.medico_id   = m.id " +
                     "WHERE c.medico_id = ? ORDER BY c.data_hora DESC";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, medicoId);
            return extrairLista(ps.executeQuery());
        }
    }

    public Consulta buscarPorId(int id) throws SQLException {
        String sql = "SELECT c.*, p.nome AS nome_paciente, m.nome AS nome_medico " +
                     "FROM consultas c " +
                     "JOIN pacientes p ON c.paciente_id = p.id " +
                     "JOIN medicos m   ON c.medico_id   = m.id " +
                     "WHERE c.id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapear(rs) : null;
        }
    }

    private List<Consulta> extrairLista(ResultSet rs) throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        while (rs.next()) lista.add(mapear(rs));
        return lista;
    }

    private Consulta mapear(ResultSet rs) throws SQLException {
        Consulta c = new Consulta();
        c.setId(rs.getInt("id"));
        c.setPacienteId(rs.getInt("paciente_id"));
        c.setMedicoId(rs.getInt("medico_id"));
        c.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
        c.setMotivo(rs.getString("motivo"));
        c.setStatus(rs.getString("status"));
        c.setValorKz(rs.getDouble("valor_kz"));
        c.setObservacoes(rs.getString("observacoes"));
        try { c.setNomePaciente(rs.getString("nome_paciente")); } catch (SQLException ignored) {}
        try { c.setNomeMedico(rs.getString("nome_medico"));    } catch (SQLException ignored) {}
        return c;
    }
}
