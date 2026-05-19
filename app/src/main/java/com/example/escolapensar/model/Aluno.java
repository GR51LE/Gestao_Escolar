package com.example.escolapensar.model;

public class Aluno {
    private int idAluno;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private String matricula;

    public Aluno() {}

    public Aluno(int idAluno, String nome, String email, String cpf, String telefone, String matricula) {
        this.idAluno = idAluno; this.nome = nome; this.email = email;
        this.cpf = cpf; this.telefone = telefone; this.matricula = matricula;
    }

    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int v) { this.idAluno = v; }
    public String getNome() { return nome; }
    public void setNome(String v) { this.nome = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getCpf() { return cpf; }
    public void setCpf(String v) { this.cpf = v; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String v) { this.telefone = v; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String v) { this.matricula = v; }
}
