package com.example.escolapensar.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AuthController;
import com.example.escolapensar.controller.DesempenhoController;

public class DashboardAlunoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_dashboard_aluno);
        AuthController auth = new AuthController(this);
        int idUsuario = auth.getIdUsuarioSessao(this);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        TextView tvMedia = findViewById(R.id.tvMedia);
        DesempenhoController dc = new DesempenhoController(this);
        double media = dc.calcularMedia(idUsuario, null);
        tvWelcome.setText("Olá, Aluno 👋");
        tvMedia.setText("Média: " + String.format("%.1f", media) + " · " + dc.verificarAprovacao(media));

        FloatingActionButton fab = findViewById(R.id.fabChat);
        fab.setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
    }
}
