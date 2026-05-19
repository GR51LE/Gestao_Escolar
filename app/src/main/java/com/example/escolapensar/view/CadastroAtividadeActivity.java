package com.example.escolapensar.view;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AtividadeController;
import com.example.escolapensar.controller.DisciplinaController;
import com.example.escolapensar.model.Atividade;
import com.example.escolapensar.model.Disciplina;

import java.util.ArrayList;
import java.util.List;

public class CadastroAtividadeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_cadastro_atividade);

        Spinner spDisc = findViewById(R.id.spDisciplina);
        Spinner spTipo = findViewById(R.id.spTipo);
        EditText etTit = findViewById(R.id.etTitulo);
        EditText etDesc = findViewById(R.id.etDescricao);
        DatePicker dp = findViewById(R.id.dpDataEntrega);
        Button btn = findViewById(R.id.btnEnviarValidacao);

        final DisciplinaController dc = new DisciplinaController(this);
        final List<Disciplina> discs = dc.listarDisciplinas();
        List<String> nomes = new ArrayList<>();
        for (Disciplina d : discs) nomes.add(d.getNomeDisciplina());
        spDisc.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, nomes));

        spTipo.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Prova", "Trabalho", "Exercício", "Projeto"}));

        btn.setOnClickListener(v -> {
            if (discs.isEmpty()) {
                Toast.makeText(this, "Cadastre uma disciplina primeiro", Toast.LENGTH_SHORT).show();
                return;
            }
            int idDisc = discs.get(spDisc.getSelectedItemPosition()).getIdDisciplina();
            String tipo = (String) spTipo.getSelectedItem();
            String data = String.format("%04d-%02d-%02d", dp.getYear(), dp.getMonth() + 1, dp.getDayOfMonth());
            Atividade a = new Atividade(0, idDisc, etTit.getText().toString(),
                    etDesc.getText().toString(), data, tipo, "PENDENTE");
            AtividadeController ac = new AtividadeController(this);
            ac.inserirAtividade(a); // RN006 - PENDENTE
            Toast.makeText(this, "Atividade enviada para validação", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
