package com.example.islem_bouaziz_tp6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailProduit extends AppCompatActivity {
    EditText nom, prix;
    Button mod, supp;
    Helper h = new Helper(DetailProduit.this);
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produit);

        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        mod = findViewById(R.id.mod);
        supp = findViewById(R.id.supp);

        id = getIntent().getIntExtra("id", -1);
        Produit p = h.getOneProduct(id);
        if (p != null) {
            nom.setText(p.getNom());
            prix.setText(String.valueOf(p.getPrix()));
        }

        mod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomStr = nom.getText().toString().trim();
                String prixStr = prix.getText().toString().trim();
                if (nomStr.isEmpty() || prixStr.isEmpty()) {
                    Toast.makeText(DetailProduit.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }
                try {
                    double prixVal = Double.parseDouble(prixStr);
                    Produit updated = new Produit(id, nomStr, prixVal);
                    h.updateProduct(updated);
                    finish();
                } catch (NumberFormatException e) {
                    Toast.makeText(DetailProduit.this, "Prix invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        supp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                h.deleteProduct(id);
                finish();
            }
        });
    }
}
