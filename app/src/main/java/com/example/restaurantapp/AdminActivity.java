package com.example.restaurantapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

// Hathi l'activity mta3 l'admin bech yzid biha makla jdida lel menu
public class AdminActivity extends AppCompatActivity {

    private EditText etNom, etDescription, etPrix;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // N7ottou el design mta3 l'interface admin
        setContentView(R.layout.activity_admin);

        // init Firestore
        db = FirebaseFirestore.getInstance();

        // Narbtou el variables mte3na bel components elli fel XML (id)
        etNom = findViewById(R.id.etNom);
        etDescription = findViewById(R.id.etDescription);
        etPrix = findViewById(R.id.etPrix);
        Button btnAjouter = findViewById(R.id.btnAjouter);
        Button btnLogout = findViewById(R.id.btnLogout);

        // Ki l'admin yenzel 3al bouton "Ajouter", n3aytou lel fonction bech tzid el plat
        btnAjouter.setOnClickListener(v -> ajouterPlat());
        
        // Ki nenzel 3al logout, nkharjouh mel application w nraj3ouh lel login
        btnLogout.setOnClickListener(v -> logout());
    }

    // Hathi el fonction elli tzid el makla (plat) lel Firestore
    private void ajouterPlat() {
        // Nakhthou el klem elli ktebhom l'admin (esm el makla, description, w soum)
        String nom = etNom.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String prixStr = etPrix.getText().toString().trim();

        // Nthabtou ken fama blasa fergha, nwarriw message bech y3abbihom
        if (nom.isEmpty() || description.isEmpty() || prixStr.isEmpty()) {
            Toast.makeText(this, "complete!", Toast.LENGTH_SHORT).show();
            return;
        }

        // N7adhrou el data mte3na fi Map bech naba3thouha lel Firestore
        Map<String, Object> plat = new HashMap<>();
        plat.put("nom", nom);
        plat.put("description", description);
        plat.put("prix", Double.parseDouble(prixStr));
        plat.put("disponible", true);

        // Nzido el plat fi collection "plats"
        db.collection("plats")
                .add(plat)
                .addOnSuccessListener(ref -> {
                    // Ken tzed , nwarriw message w nfarghou el blayes
                    Toast.makeText(this, "Plat added successfully!", Toast.LENGTH_SHORT).show();
                    etNom.setText("");
                    etDescription.setText("");
                    etPrix.setText("");
                })
                .addOnFailureListener(e ->
                        // Ken fama mochkla, nwarriw chnouwa el ghalat
                        Toast.makeText(this, "error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }

    // Fonction bech nkharjou mel interface admin w nraj3ouh lel Login
    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        // Nams7ou el history bech ma3adech yarja3 b el bouton "back"
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
