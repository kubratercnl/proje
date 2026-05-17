package com.example.proje;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Toast;

public class KodActivity extends AppCompatActivity {

    ImageView i7, i8, i9, i10;
    RadioButton rb1, rb2, rb3, rb4;
    Button bt1onay, bt2secilen;

    int sayac = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kod);

        i7 = findViewById(R.id.i7);
        i8 = findViewById(R.id.i8);
        i9 = findViewById(R.id.i9);
        i10 = findViewById(R.id.i10);


        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        rb4 = findViewById(R.id.rb4);
        bt1onay = findViewById(R.id.bt1onay);
        bt2secilen = findViewById(R.id.bt2secilen);

        // ONAYLAYINIZ BUTONU
        bt1onay.setOnClickListener(view ->{
        if (!rb1.isChecked() && !rb2.isChecked() && !rb3.isChecked() && !rb4.isChecked()) {
            Toast.makeText(getApplicationContext(), "Lütfen önce bir aday seçiniz!", Toast.LENGTH_SHORT).show();
            return; // Seçim yoksa aşağıya geçme
        }

        if (sayac == 0) {
            Toast.makeText(getApplicationContext(), "Oyunuz Onaylandı", Toast.LENGTH_SHORT).show();

            //Seçimleri kilitle
            rb1.setEnabled(false);
            rb2.setEnabled(false);
            rb3.setEnabled(false);
            rb4.setEnabled(false);

            sayac = 1;  // onaylandı dedik

        }
        else {
            Toast.makeText(getApplicationContext(),"Zaten oy verdiniz!", Toast.LENGTH_SHORT).show();
        }
        });

        bt2secilen.setOnClickListener(view ->{
                // Sadece bu satır yeterli, alttaki hatalı olanı sildik
                Intent intent = new Intent(KodActivity.this, KodActivity3.class);
        startActivity(intent);

        });
    }
}

