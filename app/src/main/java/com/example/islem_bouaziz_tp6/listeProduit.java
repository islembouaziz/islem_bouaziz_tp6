package com.example.islem_bouaziz_tp6;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class listeProduit extends AppCompatActivity {
    ListView lv;
    Helper h = new Helper(listeProduit.this);
    SimpleCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_produit);

        lv = findViewById(R.id.lv);
        loadProducts();

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent i = new Intent(listeProduit.this, DetailProduit.class);
                i.putExtra("id", (int) id);
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        Cursor c = h.getAllProducts();
        if (adapter == null) {
            adapter = new SimpleCursorAdapter(
                    listeProduit.this,
                    R.layout.item,
                    c,
                    new String[]{"_id", "nom", "prix"},
                    new int[]{R.id.id, R.id.nom, R.id.prix},
                    0
            );
            lv.setAdapter(adapter);
        } else {
            adapter.changeCursor(c);
        }
    }
}
