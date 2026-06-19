package dao;

import connection.Conexao;
import model.Prontuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProntuarioDAO {

    public void salvar(Prontuario p) throws SQLException {
        String sql = "INSERT INTO prontuarios (consulta_id, diagnostico, prescricao, observacoes) " +
                     "VALUES (?,?,?,?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getConsultaId());
            ps.setString(2, p.getDiagnostico());
            ps.setString(3, p.getPrescricao());
            ps.setString(4, p.getObservacoes());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) p.setId(rs.getInt(1));
        }
    }

    public void atualizar(Prontuario p) throws SQLException {
        String sql = "UPDATE prontuarios SET diagnostico=?, prescricao=?, observacoes=? WHERE id=?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getDiagnostico());
            ps.setString(2, p.getPrescricao());
            ps.setString(3, p.getObservacoes());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        }
    }

    public Prontuario buscarPorConsulta(int consultaId) throws SQLException {
        String sql = "SELECT pr.*, p.nome AS nome_paciente, m.nome AS nome_medico, c.data_hora " +
                     "FROM prontuarios pr " +
                     "JOIN consultas c ON pr.consulta_id = c.id " +
                     "JOIN pacientes p ON c.paciente_id  = p.id " +
                     "JOIN medicos m   ON c.medico_id    = m.id " +
                     "WHERE pr.consulta_id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, consultaId);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapear(rs) : null;
        }
    }

    public List<Prontuario> listarPorPaciente(int pacienteId) throws SQLException {
        String sql = "SELECT pr.*, p.nome AS nome_paciente, m.nome AS nome_medico, c.data_hora " +
                     "FROM prontuarios pr " +
                     "JOIN consultas c ON pr.consulta_id = c.id " +
                     "JOIN pacientes p ON c.paciente_id  = p.id " +
                     "JOIN medicos m   ON c.medico_id    = m.id " +
                     "WHERE c.paciente_id = ? ORDER BY c.data_hora DESC";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pacienteId);
            List<Prontuario> lista = new ArrayList<>();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
            return lista;
        }
    }

    private Prontuario mapear(ResultSet rs) throws SQLException {
        Prontuario p = new Prontuario();
        p.setId(rs.getInt("id"));
        p.setConsultaId(rs.getInt("consulta_id"));
        p.setDiagnostico(rs.getString("diagnostico"));
        p.setPrescricao(rs.getString("prescricao"));
        p.setObservacoes(rs.getString("observacoes"));
        Timestamp cr = rs.getTimestamp("criado_em");
        if (cr != null) p.setCriadoEm(cr.toLocalDateTime());
        try { p.setNomePaciente(rs.getString("nome_paciente")); } catch (SQLException ignored) {}
        try { p.setNomeMedico(rs.getString("nome_medico"));     } catch (SQLException ignored) {}
        try {
            Timestamp dc = rs.getTimestamp("data_hora");
            if (dc != null) p.setDataConsulta(dc.toLocalDateTime());
        } catch (SQLException ignored) {}
        return p;
    }
}
