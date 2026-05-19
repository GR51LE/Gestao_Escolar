package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.CampoMensagem;

import java.util.ArrayList;
import java.util.List;

public class MensagemController {
    private final DatabaseHelper helper;
    public MensagemController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    public long enviarMensagem(CampoMensagem m) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("id_aluno", m.getIdAluno());
        v.put("id_professor", m.getIdProfessor());
        v.put("descricaoMensagem", m.getDescricaoMensagem());
        v.put("dataMensagem", m.getDataMensagem());
        return db.insert("CampoMensagem", null, v);
    }

    public List<CampoMensagem> listarMensagensDoAluno(int idAluno) {
        return query("SELECT id_campoMensagem,id_aluno,id_professor,descricaoMensagem,dataMensagem FROM CampoMensagem WHERE id_aluno=? ORDER BY dataMensagem ASC",
                new String[]{String.valueOf(idAluno)});
    }

    public List<CampoMensagem> listarMensagensDoProfessor(int idProfessor) {
        return query("SELECT id_campoMensagem,id_aluno,id_professor,descricaoMensagem,dataMensagem FROM CampoMensagem WHERE id_professor=? ORDER BY dataMensagem ASC",
                new String[]{String.valueOf(idProfessor)});
    }

    private List<CampoMensagem> query(String sql, String[] args) {
        List<CampoMensagem> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery(sql, args);
        while (c.moveToNext()) {
            list.add(new CampoMensagem(c.getInt(0), c.getInt(1), c.getInt(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return list;
    }
}