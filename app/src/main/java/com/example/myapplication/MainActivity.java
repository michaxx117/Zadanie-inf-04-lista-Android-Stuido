package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    ListView ListView;
    ArrayList<String> lista;
    ArrayAdapter<String>arrayAdapter;
    EditText editText, editSubText;
    Button buttonDodaj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lista = new ArrayList<>();
        lista.add("Zadanie");
        lista.add("Sprawdzian");
        lista.add("Obiad");
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, lista);
        ListView = findViewById(R.id.Lista);
        editText = findViewById(R.id.editTextText2);
        buttonDodaj = findViewById(R.id.button);
        editSubText = findViewById(R.id.editTextText3);
        ListView.setAdapter(arrayAdapter);

        buttonDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String obowiazek = editText.getText().toString();
                        String opis = editSubText.getText().toString();
                        lista.add(obowiazek + "\n" + opis);
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
    }
}