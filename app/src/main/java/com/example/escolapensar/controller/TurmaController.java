package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Turma;

import java.util.ArrayList;
import java.util.List;

public class TurmaController {
    private final DatabaseHelper helper;
    public TurmaController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    public long inserirTurma(Turma t) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome_turma", t.getNomeTurma());
        v.put("ano", t.getAno());
        v.put("periodo", t.getPeriodo());
        return db.insert("Turma", null, v);
    }

    public List<Turma> listarTurmas() {
        List<Turma> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_turma,nome_turma,ano,periodo FROM Turma", null);
        while (c.moveToNext()) {
            list.add(new Turma(c.getInt(0), c.getString(1), c.getString(2), c.getString(3)));
        }
        c.close();
        return list;
    }

    public Turma buscarTurmaPorId(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_turma,nome_turma,ano,periodo FROM Turma WHERE id_turma=?",
                new String[]{String.valueOf(id)});
        Turma t = null;
        if (c.moveToFirst()) t = new Turma(c.getInt(0), c.getString(1), c.getString(2), c.getString(3));
        c.close();
        return t;
    }

    public int atualizarTurma(Turma t) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome_turma", t.getNomeTurma());
        v.put("ano", t.getAno());
        v.put("periodo", t.getPeriodo());
        return db.update("Turma", v, "id_turma=?", new String[]{String.valueOf(t.getIdTurma())});
    }

    public int deletarTurma(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete("Turma", "id_turma=?", new String[]{String.valueOf(id)});
    }
}