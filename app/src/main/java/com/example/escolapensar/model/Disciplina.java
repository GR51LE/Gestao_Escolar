package com.example.escolapensar.model;

public class Disciplina {
    private int idDisciplina;
    private String nomeDisciplina;
    private String cargaHoraria;
    private String ano;
    private String periodo;

    public Disciplina() {}
    public Disciplina(int idDisciplina, String nomeDisciplina, String cargaHoraria, String ano, String periodo) {
        this.idDisciplina = idDisciplina; this.nomeDisciplina = nomeDisciplina;
        this.cargaHoraria = cargaHoraria; this.ano = ano; this.periodo = periodo;
    }

    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int v) { this.idDisciplina = v; }
    public String getNomeDisciplina() { return nomeDisciplina; }
    public void setNomeDisciplina(String v) { this.nomeDisciplina = v; }
    public String getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(String v) { this.cargaHoraria = v; }
    public String getAno() { return ano; }
    public void setAno(String v) { this.ano = v; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String v) { this.periodo = v; }
}
