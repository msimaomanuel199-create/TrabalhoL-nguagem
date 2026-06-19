package controller;

import dao.ProntuarioDAO;
import model.Prontuario;
import util.Mensagens;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class ProntuarioController {

    private final ProntuarioDAO dao = new ProntuarioDAO();

    public boolean salvar(Prontuario p) {
        if (!validar(p)) return false;
        try {
            dao.salvar(p);
            Mensagens.sucesso("Prontuário registado com sucesso!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao salvar prontuário: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizar(Prontuario p) {
        if (!validar(p)) return false;
        try {
            dao.atualizar(p);
            Mensagens.sucesso("Prontuário actualizado!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro: " + e.getMessage());
            return false;
        }
    }

    public Prontuario buscarPorConsulta(int consultaId) {
        try { return dao.buscarPorConsulta(consultaId); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return null; }
    }

    public List<Prontuario> listarPorPaciente(int pacienteId) {
        try { return dao.listarPorPaciente(pacienteId); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    private boolean validar(Prontuario p) {
        if (p.getDiagnostico() == null || p.getDiagnostico().isBlank()) {
            Mensagens.aviso("O diagnóstico é obrigatório."); return false;
        }
        return true;
    }
}
