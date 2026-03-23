package com.example.kolejne;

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

public class MainActivity extends AppCompatActivity {
    private ArrayList<Zwierzeta> zwierzetaArrayList;
    private ArrayAdapter<Zwierzeta> arrayAdapter;
    private ListView listView;
    private EditText editTextImie, editTextGatunek, editTextWiek;
    Button button, buttonUsun;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        zwierzetaArrayList = new ArrayList<>();
        zwierzetaArrayList.add(new Zwierzeta("clivia", 2, "pies"));
        zwierzetaArrayList.add(new Zwierzeta("kora", 2, "kot"));
        zwierzetaArrayList.add(new Zwierzeta("aigo", 2, "pies"));
        zwierzetaArrayList.add(new Zwierzeta("benek", 10, "pies"));

        arrayAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, zwierzetaArrayList

        );
        listView = findViewById(R.id.listViewZwierezta);
        listView.setAdapter(arrayAdapter);

        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        if(zwierzetaArrayList.get(i).isCzyZaadoptowany()){
                            zwierzetaArrayList.get(i).setCzyZaadoptowany(false);
                        }else{
                            zwierzetaArrayList.get(i).setCzyZaadoptowany(true);
                        }
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );

        editTextGatunek = findViewById(R.id.editTextTextGatunek);
        editTextImie = findViewById(R.id.editTextTextImie);
        editTextWiek = findViewById(R.id.editTextTextWiek);
        button = findViewById(R.id.button);

        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                       String imie = editTextImie.getText().toString();
                       int wiek = Integer.parseInt(editTextWiek.getText().toString());
                       String gatunek = editTextGatunek.getText().toString();

                       zwierzetaArrayList.add(new Zwierzeta(imie, wiek, gatunek));

                       arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
        buttonUsun = findViewById(R.id.buttonUsun);

        buttonUsun.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        zwierzetaArrayList.removeIf(Zwierzeta::isCzyZaadoptowany);
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
    }
}