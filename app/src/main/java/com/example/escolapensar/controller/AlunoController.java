package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class AlunoController {
    private final DatabaseHelper helper;

    public AlunoController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    /** RN004 - valida unicidade de CPF e matrícula antes de inserir */
    public long inserirAluno(Aluno a) throws Exception {
        SQLiteDatabase db = helper.getWritableDatabase();
        if (existeCpf(db, a.getCpf())) throw new Exception("CPF já cadastrado");
        if (existeMatricula(db, a.getMatricula())) throw new Exception("Matrícula já cadastrada");

        ContentValues v = new ContentValues();
        v.put("nome", a.getNome());
        v.put("email", a.getEmail());
        v.put("CPF", a.getCpf());
        v.put("telefone", a.getTelefone());
        v.put("matricula", a.getMatricula());
        return db.insert("Aluno", null, v);
    }

    private boolean existeCpf(SQLiteDatabase db, String cpf) {
        Cursor c = db.rawQuery("SELECT id_aluno FROM Aluno WHERE CPF=?", new String[]{cpf});
        boolean has = c.moveToFirst();
        c.close();
        return has;
    }

    private boolean existeMatricula(SQLiteDatabase db, String mat) {
        Cursor c = db.rawQuery("SELECT id_aluno FROM Aluno WHERE matricula=?", new String[]{mat});
        boolean has = c.moveToFirst();
        c.close();
        return has;
    }

    public List<Aluno> listarAlunos() {
        List<Aluno> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_aluno,nome,email,CPF,telefone,matricula FROM Aluno", null);
        while (c.moveToNext()) {
            list.add(new Aluno(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5)));
        }
        c.close();
        return list;
    }

    public Aluno buscarPorMatricula(String matricula) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id_aluno,nome,email,CPF,telefone,matricula FROM Aluno WHERE matricula=?",
                new String[]{matricula});
        Aluno a = null;
        if (c.moveToFirst()) {
            a = new Aluno(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5));
        }
        c.close();
        return a;
    }

    public int atualizarAluno(Aluno a) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome", a.getNome());
        v.put("email", a.getEmail());
        v.put("CPF", a.getCpf());
        v.put("telefone", a.getTelefone());
        v.put("matricula", a.getMatricula());
        return db.update("Aluno", v, "id_aluno=?", new String[]{String.valueOf(a.getIdAluno())});
    }

    public int deletarAluno(int idAluno) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete("Aluno", "id_aluno=?", new String[]{String.valueOf(idAluno)});
    }
}