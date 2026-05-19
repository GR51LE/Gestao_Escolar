package com.example.escolapensar.model;

public class Turma {
    private int idTurma;
    private String nomeTurma;
    private String ano;
    private String periodo;

    public Turma() {}
    public Turma(int idTurma, String nomeTurma, String ano, String periodo) {
        this.idTurma = idTurma; this.nomeTurma = nomeTurma; this.ano = ano; this.periodo = periodo;
    }

    public int getIdTurma() { return idTurma; }
    public void setIdTurma(int v) { this.idTurma = v; }
    public String getNomeTurma() { return nomeTurma; }
    public void setNomeTurma(String v) { this.nomeTurma = v; }
    public String getAno() { return ano; }
    public void setAno(String v) { this.ano = v; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String v) { this.periodo = v; }
}
