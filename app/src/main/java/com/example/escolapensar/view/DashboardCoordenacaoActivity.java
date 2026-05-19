package com.example.escolapensar.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AtividadeController;
import com.example.escolapensar.helper.NotificationHelper;

public class DashboardCoordenacaoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_dashboard_coordenacao);

        RecyclerView rv = findViewById(R.id.rvPendentes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        AtividadeController ac = new AtividadeController(this);
        // TODO adapter — use your RecyclerView.Adapter<VH> e renderize `ac.listarPorStatus("PENDENTE")`
        // ao clicar em Validar:
        //   try { ac.validarAtividade(idAtividade); NotificationHelper.dispararNotificacaoAtividade(this, "Atividade validada", ...); }
        //   catch (Exception e) { Toast ... }
    }
}
