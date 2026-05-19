package com.example.escolapensar.model;

public class Frequencia {
    private int idFrequencia;
    private int idAluno;
    private int idDisciplina;
    private int idTurma;
    private String dataFrequencia;
    private int faltas;

    public Frequencia() {}
    public Frequencia(int idFrequencia, int idAluno, int idDisciplina, int idTurma,
                      String dataFrequencia, int faltas) {
        this.idFrequencia = idFrequencia; this.idAluno = idAluno;
        this.idDisciplina = idDisciplina; this.idTurma = idTurma;
        this.dataFrequencia = dataFrequencia; this.faltas = faltas;
    }

    public int getIdFrequencia() { return idFrequencia; }
    public void setIdFrequencia(int v) { this.idFrequencia = v; }
    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int v) { this.idAluno = v; }
    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int v) { this.idDisciplina = v; }
    public int getIdTurma() { return idTurma; }
    public void setIdTurma(int v) { this.idTurma = v; }
    public String getDataFrequencia() { return dataFrequencia; }
    public void setDataFrequencia(String v) { this.dataFrequencia = v; }
    public int getFaltas() { return faltas; }
    public void setFaltas(int v) { this.faltas = v; }
}
