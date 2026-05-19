package com.example.escolapensar.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.escolapensar.R;

public class DashboardDocenteActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_dashboard_docente);
        Button btnNova = findViewById(R.id.btnNovaAtividade);
        Button btnCal = findViewById(R.id.btnAbrirCalendario);
        btnNova.setOnClickListener(v -> startActivity(new Intent(this, CadastroAtividadeActivity.class)));
        btnCal.setOnClickListener(v -> startActivity(new Intent(this, CalendarioAtividadesActivity.class)));
    }
}
