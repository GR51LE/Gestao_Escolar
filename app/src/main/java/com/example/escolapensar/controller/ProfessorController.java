package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Professor;

import java.util.ArrayList;
import java.util.List;

public class ProfessorController {
    private final DatabaseHelper helper;
    public ProfessorController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    /** RN004 - valida unicidade de CPF antes de inserir */
    public long inserirProfessor(Professor p) throws Exception {
        SQLiteDatabase db = helper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT id_professor FROM Professor WHERE CPF=?", new String[]{p.getCpf()});
        if (c.moveToFirst()) { c.close(); throw new Exception("CPF já cadastrado"); }
        c.close();
        ContentValues v = new ContentValues();
        v.put("nome", p.getNome());
        v.put("email", p.getEmail());
        v.put("CPF", p.getCpf());
        v.put("telefone", p.getTelefone());
        return db.insert("Professor", null, v);
    }

    public List<Professor> listarProfessores() {
        List<Professor> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_professor,nome,email,CPF,telefone FROM Professor", null);
        while (c.moveToNext()) {
            list.add(new Professor(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return list;
    }

    public Professor buscarPorCpf(String cpf) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_professor,nome,email,CPF,telefone FROM Professor WHERE CPF=?", new String[]{cpf});
        Professor p = null;
        if (c.moveToFirst()) {
            p = new Professor(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4));
        }
        c.close();
        return p;
    }

    public int atualizarProfessor(Professor p) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome", p.getNome());
        v.put("email", p.getEmail());
        v.put("CPF", p.getCpf());
        v.put("telefone", p.getTelefone());
        return db.update("Professor", v, "id_professor=?", new String[]{String.valueOf(p.getIdProfessor())});
    }

    public int deletarProfessor(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete("Professor", "id_professor=?", new String[]{String.valueOf(id)});
    }
}