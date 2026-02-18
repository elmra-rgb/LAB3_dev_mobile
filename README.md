# LAB 3 – Formulaire et navigation entre activités

## Aperçu de l'application

Une application Android à deux écrans permettant de saisir des informations personnelles et de les afficher sous forme de récapitulatif.

| Écran Formulaire | Écran Récapitulatif |
|------------------|---------------------|
| <img src="screenshots/from.png" width="300"> | <img src="screenshots/recap.png" width="300"> |

## Fonctionnalités

- **Écran 1 (Formulaire)** : saisie des informations (nom, email, téléphone, adresse, ville)
- **Validation** : nom et email obligatoires, format email valide
- **Navigation** : passage des données via Intent explicite
- **Écran 2 (Récapitulatif)** : affichage des données avec mise en forme
- **Retour** : flèche de retour dans l'ActionBar

## Structure du projet

```
app/
├── src/main/
│   ├── java/com.example.lab3_dev/
│   │   ├── MainActivity.java
│   │   └── RecapActivity.java
│   ├── res/layout/
│   │   ├── activity_main.xml
│   │   └── activity_recap.xml
│   └── AndroidManifest.xml
```

## Code source complet

### 1. Fichier de configuration – `AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.example.lab3_dev">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="Formulaire Rania"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.AppCompat.Light.DarkActionBar">

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".RecapActivity"
            android:exported="true"
            android:parentActivityName=".MainActivity" />

    </application>

</manifest>
```

### 2. Écran Formulaire – `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="20dp"
    android:fitsSystemWindows="true"
    android:clipToPadding="false">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:paddingTop="?attr/actionBarSize">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Nom & Prénom"
            android:textStyle="bold"
            android:layout_marginTop="8dp"/>

        <EditText
            android:id="@+id/edit_nom_complet"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Ex : Rania Elhezzam"
            android:inputType="textPersonName"/>

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Email"
            android:textStyle="bold"
            android:layout_marginTop="8dp"/>

        <EditText
            android:id="@+id/edit_email"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Ex : raniaidri66@gmail.com"
            android:inputType="textEmailAddress"/>

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Téléphone"
            android:textStyle="bold"
            android:layout_marginTop="8dp"/>

        <EditText
            android:id="@+id/edit_telephone"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Ex : +212600000000"
            android:inputType="phone"/>

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Adresse"
            android:textStyle="bold"
            android:layout_marginTop="8dp"/>

        <EditText
            android:id="@+id/edit_adresse"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Ex : Marrakech Maroc"
            android:inputType="textPostalAddress"/>

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Ville"
            android:textStyle="bold"
            android:layout_marginTop="8dp"/>

        <EditText
            android:id="@+id/edit_ville"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Ex : Marrakech"
            android:inputType="textCapWords"/>

        <Button
            android:id="@+id/btn_envoyer"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Envoyer"
            android:layout_marginTop="20dp"
            android:layout_marginBottom="20dp"/>
    </LinearLayout>
</ScrollView>
```

### 3. Écran Récapitulatif – `activity_recap.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="#f5f5f5">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:padding="20dp"
        android:paddingTop="?attr/actionBarSize">

        <TextView
            android:id="@+id/titre_recap"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Récapitulatif des informations"
            android:textStyle="bold"
            android:textSize="20sp"
            android:textColor="#6200EE"
            android:layout_marginBottom="20dp"
            android:gravity="center"/>

        <ScrollView
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:background="@android:color/white"
            android:elevation="2dp"
            android:padding="5dp">

            <TextView
                android:id="@+id/texte_recap"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:textSize="16sp"
                android:lineSpacingExtra="8dp"
                android:padding="20dp"
                android:textColor="#333333"/>
        </ScrollView>

    </LinearLayout>
</LinearLayout>
```

### 4. Logique Formulaire – `MainActivity.java`

```java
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

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Formulaire Rania");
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
```

### 5. Logique Récapitulatif – `RecapActivity.java`

```java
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

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Récapitulatif");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
        }

        texteRecap = findViewById(R.id.texte_recap);
        Intent intent = getIntent();

        String nom = intent.getStringExtra("nom");
        String email = intent.getStringExtra("email");
        String telephone = intent.getStringExtra("telephone");
        String adresse = intent.getStringExtra("adresse");
        String ville = intent.getStringExtra("ville");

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

        SpannableString spannableString = new SpannableString(texte);
        int start = texte.indexOf("INFORMATIONS PERSONNELLES");
        int end = start + "INFORMATIONS PERSONNELLES".length();
        spannableString.setSpan(new StyleSpan(android.graphics.Typeface.BOLD),
                start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        texteRecap.setText(spannableString);
    }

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
```

## Comment exécuter l'application

1. **Créer un projet** Android Studio avec "Empty Activity" (Java)
2. **Remplacer** les fichiers par ceux fournis ci-dessus
3. **Vérifier** que le package name correspond à `com.example.lab3_dev`
4. **Compiler** et exécuter sur un émulateur ou appareil physique
5. **Tester** : saisir des données → cliquer "Envoyer" → consulter le récapitulatif → retour avec la flèche

## Points techniques abordés

- **Layouts XML** : ScrollView, LinearLayout, EditText, Button
- **Intent explicite** : navigation entre activités
- **Extras** : passage de données avec putExtra/getStringExtra
- **ActionBar** : personnalisation et gestion du retour
- **Validation** : champs obligatoires et format email
- **SpannableString** : mise en forme partielle du texte

---

**Auteur** : Rania Elhezzam  
**Date** : 18 février 2026
