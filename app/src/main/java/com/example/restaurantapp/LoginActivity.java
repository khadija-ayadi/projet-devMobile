package com.example.restaurantapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    //function hethi tkhalini nodkhel lil interface ta client/admin
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // hetha marbout li button client
        Button btnClient = findViewById(R.id.btnClient);

        // hetha marbout li button Admin
        Button btnAdmin = findViewById(R.id.btnAdmin);

        //ki ninzel 3ala button client ihezni li interface ta client
        btnClient.setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class))
        );

        //ki ninzel 3ala button admin ihezni li interface ta admin
        btnAdmin.setOnClickListener(v ->
                startActivity(new Intent(this, AdminActivity.class))
        );
    }
}