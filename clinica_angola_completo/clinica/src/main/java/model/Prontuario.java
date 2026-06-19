package model;

import java.time.LocalDateTime;

public class Prontuario {
    private int id;
    private int consultaId;
    private String diagnostico;
    private String prescricao;
    private String observacoes;
    private LocalDateTime criadoEm;

    // Para exibição
    private String nomePaciente;
    private String nomeMedico;
    private LocalDateTime dataConsulta;

    public Prontuario() {}

    public Prontuario(int consultaId, String diagnostico, String prescricao, String observacoes) {
        this.consultaId = consultaId;
        this.diagnostico = diagnostico;
        this.prescricao = prescricao;
        this.observacoes = observacoes;
    }

    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }

    public int getConsultaId()                  { return consultaId; }
    public void setConsultaId(int consultaId)   { this.consultaId = consultaId; }

    public String getDiagnostico()              { return diagnostico; }
    public void setDiagnostico(String d)        { this.diagnostico = d; }

    public String getPrescricao()               { return prescricao; }
    public void setPrescricao(String p)         { this.prescricao = p; }

    public String getObservacoes()              { return observacoes; }
    public void setObservacoes(String o)        { this.observacoes = o; }

    public LocalDateTime getCriadoEm()              { return criadoEm; }
    public void setCriadoEm(LocalDateTime c)        { this.criadoEm = c; }

    public String getNomePaciente()                     { return nomePaciente; }
    public void setNomePaciente(String nomePaciente)    { this.nomePaciente = nomePaciente; }

    public String getNomeMedico()               { return nomeMedico; }
    public void setNomeMedico(String nomeMedico){ this.nomeMedico = nomeMedico; }

    public LocalDateTime getDataConsulta()              { return dataConsulta; }
    public void setDataConsulta(LocalDateTime d)        { this.dataConsulta = d; }
}
