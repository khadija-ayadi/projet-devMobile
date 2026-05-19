package com.example.restaurantapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {


    // RecyclerView: heya list ta des plat
    private RecyclerView recyclerView;

    // adapter heya bridge binet donées w affichage
    private PlatAdapter adapter;
    private FirebaseFirestore db;
    private List<Plat> listePlats;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);


        // init ta cnnx ta firebase
        db = FirebaseFirestore.getInstance();
        listePlats = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PlatAdapter(listePlats, plat ->
                Toast.makeText(this, plat.getNom(), Toast.LENGTH_SHORT).show()
        );
        recyclerView.setAdapter(adapter);

        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());

        chargerPlatsDepuisFirestore();
    }
    private void chargerPlatsDepuisFirestore() {
        db.collection("plats")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    listePlats.clear();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        Plat plat = doc.toObject(Plat.class);
                        //
                        plat.setId(doc.getId());
                        listePlats.add(plat);
                    }
                    //notifier l'adapter ili donnée tbadel
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Erreur de chargement", Toast.LENGTH_SHORT).show()
                );
    }


    //fonction hethi bach nijmo na3mlo logout mil application w rbatneha bil button btnLogout fi activity_menu
    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}