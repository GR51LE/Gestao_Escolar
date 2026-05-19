package com.example.escolapensar.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AlunoController;
import com.example.escolapensar.controller.AuthController;
import com.example.escolapensar.controller.ProfessorController;
import com.example.escolapensar.model.Aluno;
import com.example.escolapensar.model.Professor;

public class CadastroUsuarioActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_cadastro_usuario);

        Spinner sp = findViewById(R.id.spPerfil);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Aluno", "Professor", "Coordenação", "ADM"});
        sp.setAdapter(adapter);

        EditText etNome = findViewById(R.id.etNome);
        EditText etCPF = findViewById(R.id.etCPF);
        EditText etMat = findViewById(R.id.etMatricula);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etTel = findViewById(R.id.etTelefone);
        EditText etSenha = findViewById(R.id.etSenha);
        EditText etConf = findViewById(R.id.etConfirmarSenha);
        Button btn = findViewById(R.id.btnSalvarUsuario);

        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                etMat.setVisibility(pos == 0 ? View.VISIBLE : View.GONE);
            }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });

        btn.setOnClickListener(v -> {
            String perfil = ((String) sp.getSelectedItem()).toUpperCase().replace("Ç","C").replace("Ã","A");
            if (perfil.startsWith("COORDENAC")) perfil = "COORDENACAO";
            if (perfil.equals("ALUNO")) {
                salvarAluno(etNome, etCPF, etMat, etEmail, etTel, etSenha, etConf);
            } else if (perfil.equals("PROFESSOR")) {
                salvarProfessor(etNome, etCPF, etEmail, etTel, etSenha, etConf);
            } else {
                // ADM / Coordenação — cadastra apenas no Usuario (auth)
                try {
                    AuthController auth = new AuthController(this);
                    if (!etSenha.getText().toString().equals(etConf.getText().toString())) {
                        Toast.makeText(this, "Senhas diferentes", Toast.LENGTH_SHORT).show(); return;
                    }
                    auth.cadastrarUsuario(perfil, etCPF.getText().toString(), etSenha.getText().toString(), 0);
                    Toast.makeText(this, "Usuário cadastrado", Toast.LENGTH_SHORT).show();
                    finish();
                } catch (Exception e) { Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show(); }
            }
        });
    }

    private void salvarAluno(EditText etNome, EditText etCPF, EditText etMat, EditText etEmail,
                             EditText etTel, EditText etSenha, EditText etConf) {
        if (TextUtils.isEmpty(etNome.getText()) || TextUtils.isEmpty(etCPF.getText())
                || TextUtils.isEmpty(etMat.getText())) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show(); return;
        }
        if (!etSenha.getText().toString().equals(etConf.getText().toString())) {
            Toast.makeText(this, "Senhas diferentes", Toast.LENGTH_SHORT).show(); return;
        }
        Aluno a = new Aluno(0, etNome.getText().toString(), etEmail.getText().toString(),
                etCPF.getText().toString(), etTel.getText().toString(), etMat.getText().toString());
        try {
            AlunoController ac = new AlunoController(this);
            long id = ac.inserirAluno(a); // RN004
            AuthController auth = new AuthController(this);
            auth.cadastrarUsuario("ALUNO", etMat.getText().toString(), etSenha.getText().toString(), (int) id);
            Toast.makeText(this, "Aluno cadastrado", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) { Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show(); }
    }

    private void salvarProfessor(EditText etNome, EditText etCPF, EditText etEmail,
                                  EditText etTel, EditText etSenha, EditText etConf) {
        if (!etSenha.getText().toString().equals(etConf.getText().toString())) {
            Toast.makeText(this, "Senhas diferentes", Toast.LENGTH_SHORT).show(); return;
        }
        Professor p = new Professor(0, etNome.getText().toString(), etEmail.getText().toString(),
                etCPF.getText().toString(), etTel.getText().toString());
        try {
            ProfessorController pc = new ProfessorController(this);
            long id = pc.inserirProfessor(p);
            AuthController auth = new AuthController(this);
            auth.cadastrarUsuario("PROFESSOR", etCPF.getText().toString(), etSenha.getText().toString(), (int) id);
            Toast.makeText(this, "Professor cadastrado", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) { Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show(); }
    }
}
