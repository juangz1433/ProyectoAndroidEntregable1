package com.ejemplo.entregable1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAccion = findViewById(R.id.btnAccion);
        Button btnEs = findViewById(R.id.btnEs);
        Button btnEn = findViewById(R.id.btnEn);
        Button btnFr = findViewById(R.id.btnFr);
        Button btnDe = findViewById(R.id.btnDe);

        btnAccion.setOnClickListener(v ->
                Toast.makeText(this, getString(R.string.mensaje_toast), Toast.LENGTH_SHORT).show()
        );

        btnEs.setOnClickListener(v -> cambiarIdioma("es"));
        btnEn.setOnClickListener(v -> cambiarIdioma("en"));
        btnFr.setOnClickListener(v -> cambiarIdioma("fr"));
        btnDe.setOnClickListener(v -> cambiarIdioma("de"));
    }

    private void cambiarIdioma(String codigoIdioma) {
        LocaleListCompat locales = LocaleListCompat.forLanguageTags(codigoIdioma);
        AppCompatDelegate.setApplicationLocales(locales);
    }
}
