package com.example.lab3_dev;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText editNomComplet, editEmail, editTelephone, editAdresse, editVille;
    private Button btnEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Optionnel: Personnaliser la barre de titre
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Formulaire Rania");
            getSupportActionBar().setBackgroundDrawable(getResources().getDrawable(R.color.purple));
        }

        initViews();
        setupListeners();
    }

    private void initViews() {
        editNomComplet = findViewById(R.id.edit_nom_complet);
        editEmail = findViewById(R.id.edit_email);
        editTelephone = findViewById(R.id.edit_telephone);
        editAdresse = findViewById(R.id.edit_adresse);
        editVille = findViewById(R.id.edit_ville);
        btnEnvoyer = findViewById(R.id.btn_envoyer);
    }

    private void setupListeners() {
        btnEnvoyer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validerFormulaire()) {
                    envoyerDonnees();
                }
            }
        });
    }

    private boolean validerFormulaire() {
        String nom = editNomComplet.getText().toString().trim();
        String email = editEmail.getText().toString().trim();

        if (TextUtils.isEmpty(nom)) {
            editNomComplet.setError("Le nom est obligatoire");
            editNomComplet.requestFocus();
            return false;
        }

        if (TextUtils.isEmpty(email)) {
            editEmail.setError("L'email est obligatoire");
            editEmail.requestFocus();
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.setError("Email invalide");
            editEmail.requestFocus();
            return false;
        }

        return true;
    }

    private void envoyerDonnees() {
        Intent intent = new Intent(MainActivity.this, RecapActivity.class);

        intent.putExtra("nom", editNomComplet.getText().toString().trim());
        intent.putExtra("email", editEmail.getText().toString().trim());
        intent.putExtra("telephone", editTelephone.getText().toString().trim());
        intent.putExtra("adresse", editAdresse.getText().toString().trim());
        intent.putExtra("ville", editVille.getText().toString().trim());

        startActivity(intent);
    }
}