package com.example.escolapensar.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.escolapensar.R;
//import com.example.escolapensar.API.ApiClient;
import com.example.escolapensar.controller.AuthController;

public class SplashActivity extends AppCompatActivity {
    private static final int SPLASH_TIME_OUT = 5000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                Intent i = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(i);

                finish();
            }
        }, SPLASH_TIME_OUT);
    }
//    @Override
//    protected void onCreate(Bundle b) {
//        super.onCreate(b);
//        setContentView(R.layout.activity_splash);
////        ApiClient.init(this);
//        AuthController auth = new AuthController(this);
//
//        new Handler().postDelayed(() -> {
//            Intent i;
//            if (auth.getSessaoAtiva(this)) {
//                String perfil = auth.getPerfilSessao(this);
//                i = perfil == null ? new Intent(this, LoginActivity.class) : dashboardPara(perfil);
//            } else {
//                i = new Intent(this, LoginActivity.class);
//            }
//            startActivity(i);
//            finish();
//        }, 2000);
//    }
//
//    private Intent dashboardPara(String perfil) {
//        switch (perfil) {
//            case "ALUNO": return new Intent(this, DashboardAlunoActivity.class);
//            case "PROFESSOR": return new Intent(this, DashboardDocenteActivity.class);
//            case "COORDENACAO": return new Intent(this, DashboardCoordenacaoActivity.class);
//            case "ADM": return new Intent(this, DashboardAdminActivity.class);
//            default: return new Intent(this, LoginActivity.class);
//        }
//    }
}
