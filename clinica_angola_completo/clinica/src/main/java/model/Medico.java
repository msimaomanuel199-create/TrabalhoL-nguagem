package model;

public class Medico {
    private int id;
    private String nome;
    private String numeroOm;       // Número da Ordem dos Médicos de Angola
    private String especialidade;
    private String telefone;
    private String email;
    private String provincia;
    private boolean ativo;

    public Medico() { this.ativo = true; }

    public Medico(String nome, String numeroOm, String especialidade, String telefone, String provincia) {
        this.nome = nome;
        this.numeroOm = numeroOm;
        this.especialidade = especialidade;
        this.telefone = telefone;
        this.provincia = provincia;
        this.ativo = true;
    }

    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }

    public String getNome()                 { return nome; }
    public void setNome(String nome)        { this.nome = nome; }

    public String getNumeroOm()                 { return numeroOm; }
    public void setNumeroOm(String numeroOm)    { this.numeroOm = numeroOm; }

    public String getEspecialidade()                    { return especialidade; }
    public void setEspecialidade(String especialidade)  { this.especialidade = especialidade; }

    public String getTelefone()                 { return telefone; }
    public void setTelefone(String telefone)    { this.telefone = telefone; }

    public String getEmail()                { return email; }
    public void setEmail(String email)      { this.email = email; }

    public String getProvincia()                { return provincia; }
    public void setProvincia(String provincia)  { this.provincia = provincia; }

    public boolean isAtivo()                { return ativo; }
    public void setAtivo(boolean ativo)     { this.ativo = ativo; }

    @Override
    public String toString() { return "Dr(a). " + nome + " — " + especialidade; }
}
