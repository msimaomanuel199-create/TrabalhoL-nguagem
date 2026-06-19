package model;

import java.time.LocalDateTime;

public class Consulta {
    private int id;
    private int pacienteId;
    private int medicoId;
    private LocalDateTime dataHora;
    private String motivo;
    // AGENDADA | CONFIRMADA | REALIZADA | CANCELADA
    private String status;
    private double valorKz;         // Valor em Kwanzas (AOA)
    private String observacoes;

    // Referências para exibição (não persistidas directamente)
    private String nomePaciente;
    private String nomeMedico;

    public Consulta() { this.status = "AGENDADA"; }

    public Consulta(int pacienteId, int medicoId, LocalDateTime dataHora, String motivo, double valorKz) {
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.dataHora = dataHora;
        this.motivo = motivo;
        this.valorKz = valorKz;
        this.status = "AGENDADA";
    }

    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }

    public int getPacienteId()                  { return pacienteId; }
    public void setPacienteId(int pacienteId)   { this.pacienteId = pacienteId; }

    public int getMedicoId()                    { return medicoId; }
    public void setMedicoId(int medicoId)       { this.medicoId = medicoId; }

    public LocalDateTime getDataHora()                  { return dataHora; }
    public void setDataHora(LocalDateTime dataHora)     { this.dataHora = dataHora; }

    public String getMotivo()                   { return motivo; }
    public void setMotivo(String motivo)        { this.motivo = motivo; }

    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    public double getValorKz()                  { return valorKz; }
    public void setValorKz(double valorKz)      { this.valorKz = valorKz; }

    public String getObservacoes()              { return observacoes; }
    public void setObservacoes(String obs)      { this.observacoes = obs; }

    public String getNomePaciente()                     { return nomePaciente; }
    public void setNomePaciente(String nomePaciente)    { this.nomePaciente = nomePaciente; }

    public String getNomeMedico()               { return nomeMedico; }
    public void setNomeMedico(String nomeMedico){ this.nomeMedico = nomeMedico; }

    @Override
    public String toString() {
        return "Consulta #" + id + " — " + nomePaciente + " | " + dataHora + " | " + status;
    }
}
