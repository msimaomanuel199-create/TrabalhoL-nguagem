package controller;

import dao.ConsultaDAO;
import model.Consulta;
import util.Mensagens;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;

public class ConsultaController {

    private final ConsultaDAO dao = new ConsultaDAO();

    public boolean agendar(Consulta c) {
        if (!validar(c)) return false;
        try {
            if (dao.existeConflito(c.getMedicoId(), Timestamp.valueOf(c.getDataHora()), 0)) {
                Mensagens.aviso("O médico já tem uma consulta agendada nesse horário.\nEscolha outro horário.");
                return false;
            }
            dao.salvar(c);
            Mensagens.sucesso("Consulta agendada com sucesso!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao agendar: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizar(Consulta c) {
        if (!validar(c)) return false;
        try {
            if (dao.existeConflito(c.getMedicoId(), Timestamp.valueOf(c.getDataHora()), c.getId())) {
                Mensagens.aviso("Conflito de horário detectado para este médico.");
                return false;
            }
            dao.atualizar(c);
            Mensagens.sucesso("Consulta actualizada!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean cancelar(int id) {
        if (!Mensagens.confirmar("Confirma o cancelamento desta consulta?")) return false;
        try {
            dao.atualizarStatus(id, "CANCELADA");
            Mensagens.sucesso("Consulta cancelada.");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao cancelar: " + e.getMessage());
            return false;
        }
    }

    public boolean marcarRealizada(int id) {
        try {
            dao.atualizarStatus(id, "REALIZADA");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro: " + e.getMessage());
            return false;
        }
    }

    public List<Consulta> listarTodas() {
        try { return dao.listarTodas(); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    public List<Consulta> listarPorPaciente(int pacienteId) {
        try { return dao.listarPorPaciente(pacienteId); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    public List<Consulta> listarPorMedico(int medicoId) {
        try { return dao.listarPorMedico(medicoId); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    public Consulta buscarPorId(int id) {
        try { return dao.buscarPorId(id); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return null; }
    }

    private boolean validar(Consulta c) {
        if (c.getPacienteId() <= 0) {
            Mensagens.aviso("Seleccione um paciente."); return false;
        }
        if (c.getMedicoId() <= 0) {
            Mensagens.aviso("Seleccione um médico."); return false;
        }
        if (c.getDataHora() == null) {
            Mensagens.aviso("Defina a data e hora da consulta."); return false;
        }
        if (c.getDataHora().isBefore(java.time.LocalDateTime.now())) {
            Mensagens.aviso("A data da consulta não pode ser no passado."); return false;
        }
        return true;
    }
}
