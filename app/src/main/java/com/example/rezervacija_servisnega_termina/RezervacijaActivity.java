package com.example.rezervacija_servisnega_termina;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    private String izbranaNaprava = "";
    private String izbranaVrstaPosega = "";
    private String izbranNacinKontakta = "";

    private int izbranoLeto = -1;
    private int izbraniMesec = -1;
    private int izbraniDan = -1;
    private int izbranaUra = -1;
    private int izbranaMinuta = -1;

    private EditText etImePriimek, etEposta, etTelefon, etOpisTezave;
    private TextView tvIzbraniDatum, tvIzbranaUra;
    private RadioGroup rgNacinKontakta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rezervacija);

        // Prejem podatka iz MainActivity
        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_NAPRAVA)) {
            izbranaNaprava = getIntent().getStringExtra(MainActivity.EXTRA_NAPRAVA);
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(getString(R.string.naslov_rezervacija_format, izbranaNaprava));
        }

        etImePriimek = findViewById(R.id.etImePriimek);
        etEposta = findViewById(R.id.etEposta);
        etTelefon = findViewById(R.id.etTelefon);
        etOpisTezave = findViewById(R.id.etOpisTezave);
        tvIzbraniDatum = findViewById(R.id.tvIzbraniDatum);
        tvIzbranaUra = findViewById(R.id.tvIzbranaUra);
        rgNacinKontakta = findViewById(R.id.rgNacinKontakta);
        Spinner spinnerVrstaPosega = findViewById(R.id.spinnerVrstaPosega);
        Button btnPotrdi = findViewById(R.id.btnPotrdiRezervacijo);

        // Nastavitev Spinnerja
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.vrste_posega,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerVrstaPosega.setAdapter(adapter);
        spinnerVrstaPosega.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                izbranaVrstaPosega = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Izbira datuma in ure
        tvIzbraniDatum.setOnClickListener(v -> odpriDatePicker());
        tvIzbranaUra.setOnClickListener(v -> odpriTimePicker());

        // Izbira načina kontakta (RadioGroup)
        rgNacinKontakta.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton izbranGumb = findViewById(checkedId);
            if (izbranGumb != null) {
                izbranNacinKontakta = izbranGumb.getText().toString();
                Toast.makeText(
                        this,
                        getString(R.string.toast_izbran_kontakt, izbranNacinKontakta),
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Potrditev rezervacije
        btnPotrdi.setOnClickListener(v -> preveriInPrikaziPovzetek());
    }

    private void odpriDatePicker() {
        Calendar danes = Calendar.getInstance();
        int leto = (izbranoLeto != -1) ? izbranoLeto : danes.get(Calendar.YEAR);
        int mesec = (izbraniMesec != -1) ? izbraniMesec : danes.get(Calendar.MONTH);
        int dan = (izbraniDan != -1) ? izbraniDan : danes.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    izbranoLeto = year;
                    izbraniMesec = month;
                    izbraniDan = dayOfMonth;
                    String oblikovanDatum = String.format(Locale.getDefault(), "%02d. %02d. %d", dayOfMonth, month + 1, year);
                    tvIzbraniDatum.setText(oblikovanDatum);
                },
                leto, mesec, dan
        );
        datePicker.show();
    }

    private void odpriTimePicker() {
        Calendar zdaj = Calendar.getInstance();
        int ura = (izbranaUra != -1) ? izbranaUra : zdaj.get(Calendar.HOUR_OF_DAY);
        int minuta = (izbranaMinuta != -1) ? izbranaMinuta : zdaj.get(Calendar.MINUTE);

        TimePickerDialog timePicker = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    izbranaUra = hourOfDay;
                    izbranaMinuta = minute;
                    String oblikovanaUra = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                    tvIzbranaUra.setText(oblikovanaUra);
                },
                ura, minuta, true
        );
        timePicker.show();
    }

    private void preveriInPrikaziPovzetek() {
        String ime = etImePriimek.getText().toString().trim();
        String eposta = etEposta.getText().toString().trim();
        String telefon = etTelefon.getText().toString().trim();
        String opis = etOpisTezave.getText().toString().trim();

        if (TextUtils.isEmpty(ime)) {
            etImePriimek.setError(getString(R.string.napaka_obvezno_polje));
            etImePriimek.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(eposta) || !Patterns.EMAIL_ADDRESS.matcher(eposta).matches()) {
            etEposta.setError(getString(R.string.napaka_neveljavna_eposta));
            etEposta.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(telefon)) {
            etTelefon.setError(getString(R.string.napaka_obvezno_polje));
            etTelefon.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(opis)) {
            etOpisTezave.setError(getString(R.string.napaka_obvezno_polje));
            etOpisTezave.requestFocus();
            return;
        }
        if (izbranoLeto == -1 || izbranaUra == -1) {
            Toast.makeText(this, R.string.napaka_manjka_termin, Toast.LENGTH_SHORT).show();
            return;
        }

        // Preverjanje, ali je izbrani datum v preteklosti
        Calendar izbraniDatumCal = Calendar.getInstance();
        izbraniDatumCal.set(izbranoLeto, izbraniMesec, izbraniDan, 0, 0, 0);
        izbraniDatumCal.set(Calendar.MILLISECOND, 0);

        Calendar danesCal = Calendar.getInstance();
        danesCal.set(Calendar.HOUR_OF_DAY, 0);
        danesCal.set(Calendar.MINUTE, 0);
        danesCal.set(Calendar.SECOND, 0);
        danesCal.set(Calendar.MILLISECOND, 0);

        if (izbraniDatumCal.before(danesCal)) {
            Toast.makeText(this, R.string.napaka_datum_preteklost, Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(izbranNacinKontakta)) {
            Toast.makeText(this, R.string.napaka_manjka_kontakt, Toast.LENGTH_SHORT).show();
            return;
        }

        // Povzetek v AlertDialog
        String povzetek = izbranaNaprava + " • " + izbranaVrstaPosega + "\n"
                + ime + "\n"
                + tvIzbraniDatum.getText() + " ob " + tvIzbranaUra.getText() + "\n"
                + "Način kontakta: " + izbranNacinKontakta + "\n\n"
                + getString(R.string.dialog_vprasanje);

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_naslov)
                .setMessage(povzetek)
                .setPositiveButton(R.string.dialog_potrdi, (dialog, which) ->
                        Toast.makeText(this, R.string.toast_uspesna_oddaja, Toast.LENGTH_LONG).show()
                )
                .setNegativeButton(R.string.dialog_preklici, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}