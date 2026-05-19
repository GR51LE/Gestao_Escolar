package com.example.escolapensar.model;

public class DesempenhoAluno {
    private int idDesempenho;
    private int idAluno;
    private int idAtividade;
    private double notas;
    private String periodo;

    public DesempenhoAluno() {}
    public DesempenhoAluno(int idDesempenho, int idAluno, int idAtividade, double notas, String periodo) {
        this.idDesempenho = idDesempenho; this.idAluno = idAluno;
        this.idAtividade = idAtividade; this.notas = notas; this.periodo = periodo;
    }

    public int getIdDesempenho() { return idDesempenho; }
    public void setIdDesempenho(int v) { this.idDesempenho = v; }
    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int v) { this.idAluno = v; }
    public int getIdAtividade() { return idAtividade; }
    public void setIdAtividade(int v) { this.idAtividade = v; }
    public double getNotas() { return notas; }
    public void setNotas(double v) { this.notas = v; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String v) { this.periodo = v; }
}
