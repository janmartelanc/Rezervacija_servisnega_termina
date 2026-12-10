package com.example.rezervacija_servisnega_termina;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAPRAVA = "com.example.mojitservis.NAPRAVA";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }

        ImageButton imgRacunalnik = findViewById(R.id.imgRacunalnik);
        ImageButton imgTelefon = findViewById(R.id.imgTelefon);
        ImageButton imgTiskalnik = findViewById(R.id.imgTiskalnik);

        View cardRacunalnik = findViewById(R.id.cardRacunalnik);
        View cardTelefon = findViewById(R.id.cardTelefon);
        View cardTiskalnik = findViewById(R.id.cardTiskalnik);

        View.OnClickListener racunalnikListener = v -> odpriRezervacijo(getString(R.string.naprava_racunalnik));
        View.OnClickListener telefonListener = v -> odpriRezervacijo(getString(R.string.naprava_telefon));
        View.OnClickListener tiskalnikListener = v -> odpriRezervacijo(getString(R.string.naprava_tiskalnik));

        imgRacunalnik.setOnClickListener(racunalnikListener);
        cardRacunalnik.setOnClickListener(racunalnikListener);

        imgTelefon.setOnClickListener(telefonListener);
        cardTelefon.setOnClickListener(telefonListener);

        imgTiskalnik.setOnClickListener(tiskalnikListener);
        cardTiskalnik.setOnClickListener(tiskalnikListener);
    }

    private void odpriRezervacijo(String naprava) {
        Intent intent = new Intent(MainActivity.this, RezervacijaActivity.class);
        intent.putExtra(EXTRA_NAPRAVA, naprava);
        startActivity(intent);
    }
}