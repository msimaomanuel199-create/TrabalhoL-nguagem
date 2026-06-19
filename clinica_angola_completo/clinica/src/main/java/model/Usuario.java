package model;

public class Usuario {
    private int id;
    private String nome;
    private String username;
    private String senha;
    private String perfil;   // "ADMIN", "MEDICO", "RECEPCAO"
    private boolean ativo;

    public Usuario() {}

    public Usuario(String nome, String username, String senha, String perfil) {
        this.nome = nome;
        this.username = username;
        this.senha = senha;
        this.perfil = perfil;
        this.ativo = true;
    }

    // Getters e Setters
    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getNome()              { return nome; }
    public void setNome(String nome)     { this.nome = nome; }

    public String getUsername()              { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSenha()             { return senha; }
    public void setSenha(String senha)   { this.senha = senha; }

    public String getPerfil()            { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }

    public boolean isAtivo()           { return ativo; }
    public void setAtivo(boolean ativo){ this.ativo = ativo; }

    @Override
    public String toString() {
        return nome + " [" + perfil + "]";
    }
}
