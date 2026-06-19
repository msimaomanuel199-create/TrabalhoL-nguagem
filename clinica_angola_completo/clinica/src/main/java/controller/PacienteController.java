package controller;

import dao.PacienteDAO;
import model.Paciente;
import util.Mensagens;
import util.ValidadorBI;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class PacienteController {

    private final PacienteDAO dao = new PacienteDAO();

    public boolean salvar(Paciente p) {
        if (!validar(p)) return false;
        try {
            dao.salvar(p);
            Mensagens.sucesso("Paciente registado com sucesso!");
            return true;
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                Mensagens.erro("Já existe um paciente com este Bilhete de Identidade.");
            } else {
                Mensagens.erro("Erro ao salvar paciente: " + e.getMessage());
            }
            return false;
        }
    }

    public boolean atualizar(Paciente p) {
        if (!validar(p)) return false;
        try {
            dao.atualizar(p);
            Mensagens.sucesso("Dados do paciente actualizados!");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean inativar(int id) {
        if (!Mensagens.confirmar("Tem a certeza que pretende inactivar este paciente?")) return false;
        try {
            dao.inativar(id);
            Mensagens.sucesso("Paciente inactivado.");
            return true;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao inactivar: " + e.getMessage());
            return false;
        }
    }

    public List<Paciente> listarTodos() {
        try { return dao.listarTodos(); }
        catch (SQLException e) { Mensagens.erro("Erro ao listar pacientes: " + e.getMessage()); return Collections.emptyList(); }
    }

    public List<Paciente> pesquisar(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();
        try { return dao.pesquisar(termo); }
        catch (SQLException e) { Mensagens.erro("Erro na pesquisa: " + e.getMessage()); return Collections.emptyList(); }
    }

    public Paciente buscarPorId(int id) {
        try { return dao.buscarPorId(id); }
        catch (SQLException e) { Mensagens.erro("Erro ao buscar paciente: " + e.getMessage()); return null; }
    }

    private boolean validar(Paciente p) {
        if (p.getNome() == null || p.getNome().isBlank()) {
            Mensagens.aviso("O nome do paciente é obrigatório."); return false;
        }
        if (p.getSexo() == null || p.getSexo().isBlank()) {
            Mensagens.aviso("O sexo é obrigatório."); return false;
        }
        if (p.getBi() != null && !p.getBi().isBlank() && !ValidadorBI.validar(p.getBi())) {
            Mensagens.aviso("Bilhete de Identidade inválido.\nFormato esperado: 9 dígitos + código de província + 3 dígitos\nExemplo: 003456789LA041");
            return false;
        }
        return true;
    }
}
