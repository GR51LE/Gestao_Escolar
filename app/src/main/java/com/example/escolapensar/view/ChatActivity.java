package com.example.escolapensar.view;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.escolapensar.R;
import com.example.escolapensar.controller.AuthController;
import com.example.escolapensar.controller.MensagemController;
import com.example.escolapensar.model.CampoMensagem;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_chat);

        final RecyclerView rv = findViewById(R.id.rvMensagens);
        rv.setLayoutManager(new LinearLayoutManager(this));
        EditText et = findViewById(R.id.etMensagem);
        ImageButton send = findViewById(R.id.btnEnviar);
        ImageButton anexo = findViewById(R.id.btnAnexar);

        AuthController auth = new AuthController(this);
        final int idUsuario = auth.getIdUsuarioSessao(this);
        final MensagemController mc = new MensagemController(this);
        // TODO: adapter de mensagens renderizando bolhas via item_mensagem.xml

        send.setOnClickListener(v -> {
            String txt = et.getText().toString().trim();
            if (txt.isEmpty()) return;
            CampoMensagem m = new CampoMensagem(0, idUsuario, 0, txt,
                    new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date()));
            mc.enviarMensagem(m);
            et.setText("");
        });

        anexo.setOnClickListener(v -> {
            // TODO: abrir Intent.ACTION_OPEN_DOCUMENT (IMG, PDF, DOCX)
        });
    }
}
