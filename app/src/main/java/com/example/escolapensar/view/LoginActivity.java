package com.example.escolapensar.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.escolapensar.R;
//import com.example.escolapensar.api.ApiClient;
//import com.example.escolapensar.api.AuthApi;
import com.example.escolapensar.controller.AuthController;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);
//        ApiClient.init(this);

        EditText etIdent = findViewById(R.id.etIdentificador);
        EditText etSenha = findViewById(R.id.etSenha);
        Button btn = findViewById(R.id.btnLogin);
        AuthController auth = new AuthController(this);

        btn.setOnClickListener(v -> {
            final String ident = etIdent.getText().toString().trim();
            final String senha = etSenha.getText().toString();
            if (TextUtils.isEmpty(ident) || TextUtils.isEmpty(senha)) {
                Toast.makeText(this, "Preencha CPF/Matrícula e senha", Toast.LENGTH_SHORT).show();
                return;
            }
            btn.setEnabled(false);

            // Tenta login remoto (FastAPI). Fallback: local SQLite.
            new Thread(() -> {
                String perfil = auth.autenticar(ident, auth.hashSenha(senha));
                    if (perfil != null) {
                        auth.salvarSessao(this, perfil, 0);
                        runOnUiThread(() -> redirectDashboard(perfil));
                    } else {
                        runOnUiThread(() -> {
                            Toast.makeText(this, "Credenciais inválidas", Toast.LENGTH_SHORT).show();
                            btn.setEnabled(true);
                        });
                    }
//                try {
//                    AuthApi.LoginResult r = AuthApi.login(ident, senha);
//                    ApiClient.saveToken(this, r.token);
//                    auth.salvarSessao(this, r.role, 0);
//                    runOnUiThread(() -> redirectDashboard(r.role));
//                } catch (Exception ex) {
//                    // fallback local (RN001/RN002)
//
//                }
            }).start();
        });
    }

    private void redirectDashboard(String perfil) {
        Intent i;
        switch (perfil) {
            case "ALUNO": i = new Intent(this, DashboardAlunoActivity.class); break;
            case "PROFESSOR": i = new Intent(this, DashboardDocenteActivity.class); break;
            case "COORDENACAO": i = new Intent(this, DashboardCoordenacaoActivity.class); break;
            case "ADM": i = new Intent(this, DashboardAdminActivity.class); break;
            default:
                Toast.makeText(this, "Perfil inválido", Toast.LENGTH_SHORT).show(); return;
        }
        startActivity(i);
        finish();
    }
}
