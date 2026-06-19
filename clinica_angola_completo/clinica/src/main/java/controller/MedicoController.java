package controller;

import dao.MedicoDAO;
import model.Medico;
import util.Mensagens;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class MedicoController {

    private final MedicoDAO dao = new MedicoDAO();

    public boolean salvar(Medico m) {
        if (!validar(m)) return false;
        try {
            dao.salvar(m);
            Mensagens.sucesso("Médico registado com sucesso!");
            return true;
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                Mensagens.erro("Já existe um médico com este número da Ordem dos Médicos.");
            } else {
                Mensagens.erro("Erro ao salvar: " + e.getMessage());
            }
            return false;
        }
    }

    public boolean atualizar(Medico m) {
        if (!validar(m)) return false;
        try {
            dao.atualizar(m);
            Mensagens.sucesso("Dados do médico actualizados!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean inativar(int id) {
        if (!Mensagens.confirmar("Inactivar este médico?")) return false;
        try {
            dao.inativar(id);
            Mensagens.sucesso("Médico inactivado.");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro: " + e.getMessage());
            return false;
        }
    }

    public List<Medico> listarTodos() {
        try { return dao.listarTodos(); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    public List<Medico> pesquisar(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();
        try { return dao.pesquisar(termo); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return Collections.emptyList(); }
    }

    public Medico buscarPorId(int id) {
        try { return dao.buscarPorId(id); }
        catch (SQLException e) { Mensagens.erro("Erro: " + e.getMessage()); return null; }
    }

    private boolean validar(Medico m) {
        if (m.getNome() == null || m.getNome().isBlank()) {
            Mensagens.aviso("O nome do médico é obrigatório."); return false;
        }
        if (m.getNumeroOm() == null || m.getNumeroOm().isBlank()) {
            Mensagens.aviso("O número da Ordem dos Médicos é obrigatório."); return false;
        }
        if (m.getEspecialidade() == null || m.getEspecialidade().isBlank()) {
            Mensagens.aviso("A especialidade é obrigatória."); return false;
        }
        return true;
    }
}
