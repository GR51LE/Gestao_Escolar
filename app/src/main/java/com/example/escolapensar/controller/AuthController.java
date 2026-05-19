package com.example.escolapensar.controller;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.escolapensar.helper.HashHelper;

public class AuthController {
    private static final String PREFS = "escola_pensar_session";
    private final DatabaseHelper helper;

    public AuthController(Context ctx) { this.helper = new DatabaseHelper(ctx); }

    /** RF002, RN002 - retorna o perfil ("ALUNO","PROFESSOR","COORDENACAO","ADM") ou null se inválido */
    public String autenticar(String identificador, String senhaHash) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT perfil FROM Usuario WHERE identificador=? AND senha_hash=?",
                new String[]{identificador, senhaHash});
        String perfil = null;
        if (c.moveToFirst()) perfil = c.getString(0);
        c.close();
        return perfil;
    }

    /** RNF002 - hash SHA-256 */
    public String hashSenha(String senha) { return HashHelper.sha256(senha); }

    /** Cadastra usuário no banco local */
    public long cadastrarUsuario(String perfil, String identificador, String senha, int refId) throws Exception {
        SQLiteDatabase db = helper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT id_usuario FROM Usuario WHERE identificador=?", new String[]{identificador});
        if (c.moveToFirst()) { c.close(); throw new Exception("Identificador já cadastrado"); }
        c.close();
        ContentValues v = new ContentValues();
        v.put("perfil", perfil);
        v.put("identificador", identificador);
        v.put("senha_hash", hashSenha(senha));
        v.put("ref_id", refId);
        return db.insert("Usuario", null, v);
    }

    public void salvarSessao(Context ctx, String perfil, int idUsuario) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().putString("perfil", perfil).putInt("idUsuario", idUsuario).putBoolean("logado", true).apply();
    }

    public void limparSessao(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().clear().apply();
    }

    public boolean getSessaoAtiva(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean("logado", false);
    }

    public String getPerfilSessao(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString("perfil", null);
    }

    public int getIdUsuarioSessao(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getInt("idUsuario", 0);
    }
}