package model;

import java.time.LocalDate;

public class Paciente {
    private int id;
    private String nome;
    private String bi;              // Bilhete de Identidade angolano
    private LocalDate dataNascimento;
    private String sexo;            // "M" ou "F"
    private String telefone;
    private String email;
    private String provincia;       // Uma das 18 províncias de Angola
    private String municipio;
    private String bairro;
    private String endereco;
    private String tipoSanguineo;
    private String historicoMedico;
    private String alergias;
    private boolean ativo;

    public Paciente() { this.ativo = true; }

    public Paciente(String nome, String bi, LocalDate dataNascimento, String sexo,
                    String telefone, String provincia) {
        this.nome = nome;
        this.bi = bi;
        this.dataNascimento = dataNascimento;
        this.sexo = sexo;
        this.telefone = telefone;
        this.provincia = provincia;
        this.ativo = true;
    }

    // Getters e Setters
    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getNome()                   { return nome; }
    public void setNome(String nome)          { this.nome = nome; }

    public String getBi()                     { return bi; }
    public void setBi(String bi)              { this.bi = bi; }

    public LocalDate getDataNascimento()                    { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getSexo()                   { return sexo; }
    public void setSexo(String sexo)          { this.sexo = sexo; }

    public String getTelefone()               { return telefone; }
    public void setTelefone(String telefone)  { this.telefone = telefone; }

    public String getEmail()                  { return email; }
    public void setEmail(String email)        { this.email = email; }

    public String getProvincia()              { return provincia; }
    public void setProvincia(String provincia){ this.provincia = provincia; }

    public String getMunicipio()              { return municipio; }
    public void setMunicipio(String municipio){ this.municipio = municipio; }

    public String getBairro()                 { return bairro; }
    public void setBairro(String bairro)      { this.bairro = bairro; }

    public String getEndereco()               { return endereco; }
    public void setEndereco(String endereco)  { this.endereco = endereco; }

    public String getTipoSanguineo()                    { return tipoSanguineo; }
    public void setTipoSanguineo(String tipoSanguineo)  { this.tipoSanguineo = tipoSanguineo; }

    public String getHistoricoMedico()                      { return historicoMedico; }
    public void setHistoricoMedico(String historicoMedico)  { this.historicoMedico = historicoMedico; }

    public String getAlergias()               { return alergias; }
    public void setAlergias(String alergias)  { this.alergias = alergias; }

    public boolean isAtivo()                  { return ativo; }
    public void setAtivo(boolean ativo)       { this.ativo = ativo; }

    @Override
    public String toString() { return nome + " (BI: " + bi + ")"; }
}
