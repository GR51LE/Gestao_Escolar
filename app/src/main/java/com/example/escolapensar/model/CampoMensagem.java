package com.example.escolapensar.model;

public class CampoMensagem {
    private int idCampoMensagem;
    private int idAluno;
    private int idProfessor;
    private String descricaoMensagem;
    private String dataMensagem;

    public CampoMensagem() {}
    public CampoMensagem(int idCampoMensagem, int idAluno, int idProfessor,
                         String descricaoMensagem, String dataMensagem) {
        this.idCampoMensagem = idCampoMensagem; this.idAluno = idAluno;
        this.idProfessor = idProfessor; this.descricaoMensagem = descricaoMensagem;
        this.dataMensagem = dataMensagem;
    }

    public int getIdCampoMensagem() { return idCampoMensagem; }
    public void setIdCampoMensagem(int v) { this.idCampoMensagem = v; }
    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int v) { this.idAluno = v; }
    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int v) { this.idProfessor = v; }
    public String getDescricaoMensagem() { return descricaoMensagem; }
    public void setDescricaoMensagem(String v) { this.descricaoMensagem = v; }
    public String getDataMensagem() { return dataMensagem; }
    public void setDataMensagem(String v) { this.dataMensagem = v; }
}
