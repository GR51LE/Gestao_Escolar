package com.example.escolapensar.model;

public class Atividade {
    private int idAtividade;
    private int idDisciplina;
    private String titulo;
    private String descricao;
    private String dataEntrega;
    private String tipoAtividade;
    private String status; // PENDENTE / VALIDADA / RECUSADA

    public Atividade() {}
    public Atividade(int idAtividade, int idDisciplina, String titulo, String descricao,
                     String dataEntrega, String tipoAtividade, String status) {
        this.idAtividade = idAtividade; this.idDisciplina = idDisciplina;
        this.titulo = titulo; this.descricao = descricao;
        this.dataEntrega = dataEntrega; this.tipoAtividade = tipoAtividade;
        this.status = status;
    }

    public int getIdAtividade() { return idAtividade; }
    public void setIdAtividade(int v) { this.idAtividade = v; }
    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int v) { this.idDisciplina = v; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String v) { this.titulo = v; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String v) { this.descricao = v; }
    public String getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(String v) { this.dataEntrega = v; }
    public String getTipoAtividade() { return tipoAtividade; }
    public void setTipoAtividade(String v) { this.tipoAtividade = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { this.status = v; }
}
