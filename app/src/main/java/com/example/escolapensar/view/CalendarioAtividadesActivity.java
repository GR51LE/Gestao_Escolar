package com.example.escolapensar.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.escolapensar.R;
//import com.example.escolapensar.api.CalendarApi;

public class CalendarioAtividadesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_calendario);

        CalendarView cv = findViewById(R.id.calendario);
        final TextView tvData = findViewById(R.id.tvDataSelecionada);
        RecyclerView rv = findViewById(R.id.rvEventosDia);
        rv.setLayoutManager(new LinearLayoutManager(this));
        Button btn = findViewById(R.id.btnConectarGoogle);

        cv.setOnDateChangeListener((view, y, m, d) ->
                tvData.setText(String.format("Eventos de %02d/%02d/%d", d, m + 1, y)));

        btn.setOnClickListener(v -> new Thread(() -> {
            try {
//                String url = CalendarApi.getAuthUrl();
                runOnUiThread(() -> startActivity(new Intent(Intent.ACTION_VIEW)));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Configure credenciais Google no backend .env", Toast.LENGTH_LONG).show());
            }
        }).start());
    }
}
