package com.example.escolapensar.controller;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import com.example.escolapensar.helper.HashHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "escola_pensar.db";
    public static final int DB_VERSION = 1;

    public DatabaseHelper(Context ctx) {
        super(ctx, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS Aluno (" +
                "id_aluno INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome VARCHAR(255) NOT NULL, " +
                "email VARCHAR(255) NOT NULL, " +
                "CPF VARCHAR(20) NOT NULL, " +
                "telefone VARCHAR(20) NOT NULL, " +
                "matricula VARCHAR(20) NOT NULL)");

        db.execSQL("CREATE TABLE IF NOT EXISTS Professor (" +
                "id_professor INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome VARCHAR(255) NOT NULL, " +
                "email VARCHAR(255) NOT NULL, " +
                "CPF VARCHAR(20) NOT NULL, " +
                "telefone VARCHAR(20) NOT NULL)");

        db.execSQL("CREATE TABLE IF NOT EXISTS Turma (" +
                "id_turma INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome_turma VARCHAR(255) NOT NULL, " +
                "ano TEXT, " +
                "periodo VARCHAR(50))");

        db.execSQL("CREATE TABLE IF NOT EXISTS Disciplina (" +
                "id_disciplina INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome_disciplina VARCHAR(255) NOT NULL, " +
                "carga_horaria VARCHAR(50), " +
                "ano TEXT, " +
                "periodo VARCHAR(50))");

        db.execSQL("CREATE TABLE IF NOT EXISTS Atividade (" +
                "id_atividade INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_disciplina INTEGER, " +
                "titulo VARCHAR(255), " +
                "descricao VARCHAR(255), " +
                "dataEntrega TEXT, " +
                "tipo_atividade VARCHAR(50), " +
                "status VARCHAR(20) DEFAULT 'PENDENTE', " +
                "FOREIGN KEY(id_disciplina) REFERENCES Disciplina(id_disciplina))");

        db.execSQL("CREATE TABLE IF NOT EXISTS DesempenhoAluno (" +
                "id_desempenho INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_aluno INTEGER, " +
                "id_atividade INTEGER, " +
                "notas REAL, " +
                "periodo VARCHAR(50), " +
                "FOREIGN KEY(id_aluno) REFERENCES Aluno(id_aluno), " +
                "FOREIGN KEY(id_atividade) REFERENCES Atividade(id_atividade))");

        db.execSQL("CREATE TABLE IF NOT EXISTS Frequencia (" +
                "id_frequencia INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_aluno INTEGER, " +
                "id_disciplina INTEGER, " +
                "id_turma INTEGER, " +
                "dataFrequencia TEXT, " +
                "faltas INTEGER, " +
                "FOREIGN KEY(id_aluno) REFERENCES Aluno(id_aluno), " +
                "FOREIGN KEY(id_disciplina) REFERENCES Disciplina(id_disciplina), " +
                "FOREIGN KEY(id_turma) REFERENCES Turma(id_turma))");

        db.execSQL("CREATE TABLE IF NOT EXISTS CampoMensagem (" +
                "id_campoMensagem INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_aluno INTEGER, " +
                "id_professor INTEGER, " +
                "descricaoMensagem VARCHAR(255), " +
                "dataMensagem TEXT, " +
                "FOREIGN KEY(id_aluno) REFERENCES Aluno(id_aluno), " +
                "FOREIGN KEY(id_professor) REFERENCES Professor(id_professor))");

        // Tabela auxiliar de Usuários (para autenticação local)
        db.execSQL("CREATE TABLE IF NOT EXISTS Usuario (" +
                "id_usuario INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "perfil VARCHAR(20) NOT NULL, " +
                "identificador VARCHAR(255) NOT NULL UNIQUE, " +
                "senha_hash VARCHAR(255) NOT NULL, " +
                "ref_id INTEGER)");
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        seedAdmin(db);
    }

    /** Cria usuário ADM padrão se não existir */
    private void seedAdmin(SQLiteDatabase db) {
        android.database.Cursor c = db.rawQuery(
                "SELECT id_usuario FROM Usuario WHERE perfil = 'ADM' LIMIT 1", null);
        boolean exists = c.moveToFirst();
        c.close();
        if (!exists) {
            ContentValues v = new ContentValues();
            v.put("perfil", "ADM");
            v.put("identificador", "000.000.000-00");
            v.put("senha_hash", HashHelper.sha256("admin123"));
            v.put("ref_id", 0);
            db.insert("Usuario", null, v);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS CampoMensagem");
        db.execSQL("DROP TABLE IF EXISTS Frequencia");
        db.execSQL("DROP TABLE IF EXISTS DesempenhoAluno");
        db.execSQL("DROP TABLE IF EXISTS Atividade");
        db.execSQL("DROP TABLE IF EXISTS Disciplina");
        db.execSQL("DROP TABLE IF EXISTS Turma");
        db.execSQL("DROP TABLE IF EXISTS Professor");
        db.execSQL("DROP TABLE IF EXISTS Aluno");
        db.execSQL("DROP TABLE IF EXISTS Usuario");
        onCreate(db);
    }
}