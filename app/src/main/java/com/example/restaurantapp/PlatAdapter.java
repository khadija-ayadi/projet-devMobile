package com.example.restaurantapp;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Hatha l'adapter elli ya3ref kifech y'affichi kol "Plat" fel list (RecyclerView)
public class PlatAdapter extends RecyclerView.Adapter<PlatAdapter.PlatViewHolder> {

    private static final String TAG = "FirestoreApp";
    private final List<Plat> plats;
    private final OnItemClickListener listener;
    // N'initialisiw Firestore honi zeda
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    // Interface bech na3rfou wa9tech l'user yenzel 3al plat
    public interface OnItemClickListener {
        void onItemClick(Plat plat);
    }

    public PlatAdapter(List<Plat> plats, OnItemClickListener listener) {
        this.plats = plats;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Hna n'importiw el design mta3 kol plat (item_plat.xml)
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_plat, parent, false);
        return new PlatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlatViewHolder holder, int position) {
        Plat plat = plats.get(position);
        holder.tvNom.setText(plat.getNom());
        holder.tvDescription.setText(plat.getDescription());
        holder.tvPrix.setText(plat.getPrix() + " TND");

        // Ki l'utilisateur yenzel 3al plat, na3mlou chwaya logic
        holder.itemView.setOnClickListener(v -> {
            // N3aytou lel listener elli 3rafneh l'fou9
            listener.onItemClick(plat);

            // Test sghir bech nzido user fi Firestore ki nenzlou (juste bech n'testiw)
            Map<String, Object> user = new HashMap<>();
            user.put("first", "Alan");
            user.put("middle", "Mathison");
            user.put("last", "Turing");
            user.put("born", 1912);

            db.collection("users")
                    .add(user)
                    .addOnSuccessListener(documentReference -> {
                        Log.d(TAG, "Document added ID: " + documentReference.getId());
                        Toast.makeText(v.getContext(), "User Added!", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Log.w(TAG, "Error adding document", e);
                    });
        });
    }

    @Override
    public int getItemCount() {
        // Na3tiweh 9adeh men plat 3anna fel list
        return plats.size();
    }

    // El ViewHolder houwa elli chaded el references mta3 el design (TextViews)
    public static class PlatViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom, tvDescription, tvPrix;

        public PlatViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tvNom);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvPrix = itemView.findViewById(R.id.tvPrix);
        }
    }
}