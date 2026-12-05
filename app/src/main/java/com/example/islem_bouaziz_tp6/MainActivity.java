package com.example.islem_bouaziz_tp6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nom,prix;
    Button b;
    Helper h=new Helper(MainActivity.this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        nom= findViewById(R.id.nom);
        prix= findViewById(R.id.prix);
        b= findViewById(R.id.add);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomStr = nom.getText().toString().trim();
                String prixStr = prix.getText().toString().trim();
                if (nomStr.isEmpty() || prixStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }
                try {
                    Produit p = new Produit(nomStr, Double.parseDouble(prixStr));
                    h.insertProduct(p);
                    Intent i = new Intent(MainActivity.this, listeProduit.class);
                    startActivity(i);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Prix invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}