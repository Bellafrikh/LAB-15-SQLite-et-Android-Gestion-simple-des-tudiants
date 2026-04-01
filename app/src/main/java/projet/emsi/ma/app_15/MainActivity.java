package projet.emsi.ma.app_15;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import projet.emsi.ma.app_15.classes.Etudiant;
import projet.emsi.ma.app_15.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    // 1. Déclarer les composants de l'interface
    private EditText nom, prenom, idSearch;
    private Button bn, load, delete;
    private TextView res;
    private EtudiantService es;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialiser le service et les composants
        es = new EtudiantService(this);

        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        idSearch = findViewById(R.id.id);
        bn = findViewById(R.id.bn); // Bouton Ajouter
        load = findViewById(R.id.load); // Bouton Chercher
        delete = findViewById(R.id.delete); // Bouton Supprimer
        res = findViewById(R.id.res); // Zone de texte pour le résultat

        // 3. Action du bouton AJOUTER
        bn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = nom.getText().toString();
                String p = prenom.getText().toString();

                if (!n.isEmpty() && !p.isEmpty()) {
                    es.create(new Etudiant(n, p));
                    Toast.makeText(MainActivity.this, "Étudiant ajouté !", Toast.LENGTH_SHORT).show();

                    // Vider les champs après ajout
                    nom.setText("");
                    prenom.setText("");

                    // Log pour vérifier dans la console
                    Log.d(TAG, "Ajout de : " + n + " " + p);
                } else {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 4. Action du bouton CHERCHER
        load.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = idSearch.getText().toString();
                if (!idStr.isEmpty()) {
                    int id = Integer.parseInt(idStr);
                    Etudiant e = es.findById(id);
                    if (e != null) {
                        res.setText("Résultat : " + e.getNom() + " " + e.getPrenom());
                        res.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    } else {
                        res.setText("Étudiant non trouvé !");
                        res.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                    }
                }
            }
        });

        // 5. Action du bouton SUPPRIMER
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = idSearch.getText().toString();
                if (!idStr.isEmpty()) {
                    int id = Integer.parseInt(idStr);
                    Etudiant e = es.findById(id);
                    if (e != null) {
                        es.delete(e);
                        res.setText("Étudiant supprimé avec succès");
                        idSearch.setText("");
                    } else {
                        Toast.makeText(MainActivity.this, "ID introuvable", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}