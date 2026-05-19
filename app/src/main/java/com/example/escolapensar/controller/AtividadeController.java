package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Atividade;

import java.util.ArrayList;
import java.util.List;

public class AtividadeController {
    private final DatabaseHelper helper;
    public AtividadeController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    /** RN006 - status inicial PENDENTE */
    public long inserirAtividade(Atividade a) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("id_disciplina", a.getIdDisciplina());
        v.put("titulo", a.getTitulo());
        v.put("descricao", a.getDescricao());
        v.put("dataEntrega", a.getDataEntrega());
        v.put("tipo_atividade", a.getTipoAtividade());
        v.put("status", "PENDENTE");
        return db.insert("Atividade", null, v);
    }

    public List<Atividade> listarAtividadesPorDisciplina(int idDisciplina) {
        List<Atividade> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_atividade,id_disciplina,titulo,descricao,dataEntrega,tipo_atividade,status FROM Atividade WHERE id_disciplina=?",
                new String[]{String.valueOf(idDisciplina)});
        while (c.moveToNext()) {
            list.add(new Atividade(c.getInt(0), c.getInt(1), c.getString(2), c.getString(3),
                    c.getString(4), c.getString(5), c.getString(6)));
        }
        c.close();
        return list;
    }

    public List<Atividade> listarPorStatus(String status) {
        List<Atividade> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_atividade,id_disciplina,titulo,descricao,dataEntrega,tipo_atividade,status FROM Atividade WHERE status=?",
                new String[]{status});
        while (c.moveToNext()) {
            list.add(new Atividade(c.getInt(0), c.getInt(1), c.getString(2), c.getString(3),
                    c.getString(4), c.getString(5), c.getString(6)));
        }
        c.close();
        return list;
    }

    /** RN006 - apenas Coordenação. Bloqueia se já houver 2 provas validadas no mesmo dia. */
    public boolean validarAtividade(int idAtividade) throws Exception {
        SQLiteDatabase db = helper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT tipo_atividade,dataEntrega FROM Atividade WHERE id_atividade=?",
                new String[]{String.valueOf(idAtividade)});
        if (!c.moveToFirst()) { c.close(); throw new Exception("Atividade não encontrada"); }
        String tipo = c.getString(0);
        String data = c.getString(1);
        c.close();

        if ("Prova".equals(tipo) && data != null) {
            String day = data.length() >= 10 ? data.substring(0, 10) : data;
            Cursor cc = db.rawQuery("SELECT COUNT(*) FROM Atividade WHERE tipo_atividade='Prova' AND status='VALIDADA' AND substr(dataEntrega,1,10)=? AND id_atividade<>?",
                    new String[]{day, String.valueOf(idAtividade)});
            cc.moveToFirst();
            int n = cc.getInt(0);
            cc.close();
            if (n >= 2) throw new Exception("Conflito: já há 2 provas validadas neste dia (RN006)");
        }
        ContentValues v = new ContentValues();
        v.put("status", "VALIDADA");
        return db.update("Atividade", v, "id_atividade=?", new String[]{String.valueOf(idAtividade)}) > 0;
    }

    /** RN006 - retorna true se já há 2+ provas no mesmo dia */
    public boolean verificarConflitoProvas(int idAluno, String data) {
        SQLiteDatabase db = helper.getReadableDatabase();
        String day = data == null ? "" : (data.length() >= 10 ? data.substring(0, 10) : data);
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM Atividade WHERE tipo_atividade='Prova' AND status='VALIDADA' AND substr(dataEntrega,1,10)=?",
                new String[]{day});
        c.moveToFirst();
        int n = c.getInt(0);
        c.close();
        return n >= 2;
    }

    public int atualizarAtividade(Atividade a) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("id_disciplina", a.getIdDisciplina());
        v.put("titulo", a.getTitulo());
        v.put("descricao", a.getDescricao());
        v.put("dataEntrega", a.getDataEntrega());
        v.put("tipo_atividade", a.getTipoAtividade());
        v.put("status", a.getStatus());
        return db.update("Atividade", v, "id_atividade=?", new String[]{String.valueOf(a.getIdAtividade())});
    }

    public int deletarAtividade(int idAtividade) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete("Atividade", "id_atividade=?", new String[]{String.valueOf(idAtividade)});
    }
}