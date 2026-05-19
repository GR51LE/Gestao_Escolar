package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Frequencia;

import java.util.ArrayList;
import java.util.List;

public class FrequenciaController {
    private final DatabaseHelper helper;
    public FrequenciaController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    public long registrarFrequencia(Frequencia f) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("id_aluno", f.getIdAluno());
        v.put("id_disciplina", f.getIdDisciplina());
        v.put("id_turma", f.getIdTurma());
        v.put("dataFrequencia", f.getDataFrequencia());
        v.put("faltas", f.getFaltas());
        return db.insert("Frequencia", null, v);
    }

    public List<Frequencia> listarFaltasPorAluno(int idAluno) {
        List<Frequencia> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_frequencia,id_aluno,id_disciplina,id_turma,dataFrequencia,faltas FROM Frequencia WHERE id_aluno=?",
                new String[]{String.valueOf(idAluno)});
        while (c.moveToNext()) {
            list.add(new Frequencia(c.getInt(0), c.getInt(1), c.getInt(2), c.getInt(3), c.getString(4), c.getInt(5)));
        }
        c.close();
        return list;
    }

    public int calcularTotalFaltas(int idAluno, int idDisciplina) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT SUM(faltas) FROM Frequencia WHERE id_aluno=? AND id_disciplina=?",
                new String[]{String.valueOf(idAluno), String.valueOf(idDisciplina)});
        int total = 0;
        if (c.moveToFirst() && !c.isNull(0)) total = c.getInt(0);
        c.close();
        return total;
    }
}