package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.DesempenhoAluno;

import java.util.ArrayList;
import java.util.List;

public class DesempenhoController {
    private final DatabaseHelper helper;
    public DesempenhoController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    public long inserirDesempenho(DesempenhoAluno d) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("id_aluno", d.getIdAluno());
        v.put("id_atividade", d.getIdAtividade());
        v.put("notas", d.getNotas());
        v.put("periodo", d.getPeriodo());
        return db.insert("DesempenhoAluno", null, v);
    }

    /** RN003 - soma das notas / quantidade */
    public double calcularMedia(int idAluno, String periodo) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c;
        if (periodo == null || periodo.isEmpty()) {
            c = db.rawQuery("SELECT AVG(notas) FROM DesempenhoAluno WHERE id_aluno=?",
                    new String[]{String.valueOf(idAluno)});
        } else {
            c = db.rawQuery("SELECT AVG(notas) FROM DesempenhoAluno WHERE id_aluno=? AND periodo=?",
                    new String[]{String.valueOf(idAluno), periodo});
        }
        double m = 0.0;
        if (c.moveToFirst() && !c.isNull(0)) m = c.getDouble(0);
        c.close();
        return m;
    }

    /** RN003 - aprovado se média ≥ 6.0 */
    public String verificarAprovacao(double media) {
        return media >= 6.0 ? "Aprovado" : "Reprovado";
    }

    public List<DesempenhoAluno> listarDesempenhoPorAluno(int idAluno) {
        List<DesempenhoAluno> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_desempenho,id_aluno,id_atividade,notas,periodo FROM DesempenhoAluno WHERE id_aluno=?",
                new String[]{String.valueOf(idAluno)});
        while (c.moveToNext()) {
            list.add(new DesempenhoAluno(c.getInt(0), c.getInt(1), c.getInt(2), c.getDouble(3), c.getString(4)));
        }
        c.close();
        return list;
    }
}