package com.example.escolapensar.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AlunoController;

public class DashboardAdminActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_dashboard_admin);
        RecyclerView rv = findViewById(R.id.rvUsuarios);
        rv.setLayoutManager(new LinearLayoutManager(this));
        // TODO: adapter com lista de todos perfis (AlunoController, ProfessorController) + editar/excluir
        FloatingActionButton fab = findViewById(R.id.fabNovoUsuario);
        fab.setOnClickListener(v -> startActivity(new Intent(this, CadastroUsuarioActivity.class)));
    }
}
