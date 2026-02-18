package com.example.lab3_dev;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.text.Spannable;


public class RecapActivity extends AppCompatActivity {

    private TextView texteRecap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recap);

        // Configuration de la barre noire
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Récapitulatif");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
        }

        // Initialisation
        texteRecap = findViewById(R.id.texte_recap);

        // Récupérer les données
        Intent intent = getIntent();

        String nom = intent.getStringExtra("nom");
        String email = intent.getStringExtra("email");
        String telephone = intent.getStringExtra("telephone");
        String adresse = intent.getStringExtra("adresse");
        String ville = intent.getStringExtra("ville");

        // Construction du texte
        String texte =
                "\n\n" +
                "INFORMATIONS PERSONNELLES\n\n" +
                        "\n\n" +
                        "👤 NOM COMPLET :\n" + getValeurSecure(nom) + "\n\n" +
                        "📧 EMAIL :\n" + getValeurSecure(email) + "\n\n" +
                        "📞 TÉLÉPHONE :\n" + getValeurSecure(telephone) + "\n\n" +
                        "🏠 ADRESSE :\n" + getValeurSecure(adresse) + "\n\n" +
                        "🏙️ VILLE :\n" + getValeurSecure(ville) + "\n\n" +
                        " ";

        // Créer un SpannableString pour appliquer le style gras et centré
        SpannableString spannableString = new SpannableString(texte);

        // Trouver la position de "INFORMATIONS PERSONNELLES"
        int start = texte.indexOf("INFORMATIONS PERSONNELLES");
        int end = start + "INFORMATIONS PERSONNELLES".length();

        // Appliquer le style gras
        spannableString.setSpan(new StyleSpan(android.graphics.Typeface.BOLD),
                start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        texteRecap.setText(spannableString);
    }

    // Gestion du clic sur la flèche
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private String getValeurSecure(String valeur) {
        return (valeur != null && !valeur.isEmpty()) ? valeur : "Non renseigné";
    }
}