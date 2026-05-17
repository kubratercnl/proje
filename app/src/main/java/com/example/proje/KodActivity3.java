package com.example.proje;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

public class KodActivity3 extends AppCompatActivity {

    ImageView i2;
    TextView kazananad;
    Button btkazanan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kod3);


       i2=findViewById(R.id.i2);
       kazananad=findViewById(R.id.kazananad);
       btkazanan=findViewById(R.id.btkazanan);


        btkazanan.setOnClickListener(view -> {

            // Kazanan aday görseli
            i2.setImageResource(R.drawable.adamm1);

            // Kazanan aday adı
            kazananad.setText("Kazanan Aday: Aday 1");




        });
}
}