package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Disciplina;

import java.util.ArrayList;
import java.util.List;

public class DisciplinaController {
    private final DatabaseHelper helper;
    public DisciplinaController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    public long inserirDisciplina(Disciplina d) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome_disciplina", d.getNomeDisciplina());
        v.put("carga_horaria", d.getCargaHoraria());
        v.put("ano", d.getAno());
        v.put("periodo", d.getPeriodo());
        return db.insert("Disciplina", null, v);
    }

    public List<Disciplina> listarDisciplinas() {
        List<Disciplina> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_disciplina,nome_disciplina,carga_horaria,ano,periodo FROM Disciplina", null);
        while (c.moveToNext()) {
            list.add(new Disciplina(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return list;
    }

    public Disciplina buscarDisciplinaPorId(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_disciplina,nome_disciplina,carga_horaria,ano,periodo FROM Disciplina WHERE id_disciplina=?",
                new String[]{String.valueOf(id)});
        Disciplina d = null;
        if (c.moveToFirst()) d = new Disciplina(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4));
        c.close();
        return d;
    }

    public int atualizarDisciplina(Disciplina d) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome_disciplina", d.getNomeDisciplina());
        v.put("carga_horaria", d.getCargaHoraria());
        v.put("ano", d.getAno());
        v.put("periodo", d.getPeriodo());
        return db.update("Disciplina", v, "id_disciplina=?", new String[]{String.valueOf(d.getIdDisciplina())});
    }

    public int deletarDisciplina(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete("Disciplina", "id_disciplina=?", new String[]{String.valueOf(id)});
    }
}