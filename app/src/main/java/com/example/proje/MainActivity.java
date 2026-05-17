package com.example.proje;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText ed1,ed2;
    Button btgiris,btıptal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ed1=findViewById(R.id.ed1);
        ed2=findViewById(R.id.ed2);
        btgiris=findViewById(R.id.btgiris);
        btıptal=findViewById(R.id.btıptal);

        // GİRİŞ YAP BUTONU
        btgiris.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                if(ed1.getText().toString().length() < 11) {
                    Toast.makeText(MainActivity.this, "T.C. 11 haneli olmalıdır.", Toast.LENGTH_SHORT).show();
                    return;
                } if(ed2.getText().toString().length() < 10) {
                    Toast.makeText(MainActivity.this, "Telefon numarası 10 haneli olmalıdır eksik girmediğinizden emin olunuz.", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent i = new Intent(MainActivity.this,KodActivity.class);
                startActivity(i);

            }
        });

        // İPTAL BUTONU
        btıptal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Kutuları temizler
                ed1.setText("");
                ed2.setText("");
                // İlk kutucuğa odaklanır
                ed1.requestFocus();
            }
        });
    }
}