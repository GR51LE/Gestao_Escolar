package com.example.escolapensar.model;

public class Professor {
    private int idProfessor;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;

    public Professor() {}
    public Professor(int idProfessor, String nome, String email, String cpf, String telefone) {
        this.idProfessor = idProfessor; this.nome = nome; this.email = email;
        this.cpf = cpf; this.telefone = telefone;
    }

    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int v) { this.idProfessor = v; }
    public String getNome() { return nome; }
    public void setNome(String v) { this.nome = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getCpf() { return cpf; }
    public void setCpf(String v) { this.cpf = v; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String v) { this.telefone = v; }
}
