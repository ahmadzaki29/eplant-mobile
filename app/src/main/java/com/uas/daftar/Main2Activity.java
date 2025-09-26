package com.uas.daftar;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class Main2Activity extends AppCompatActivity {

    LinearLayout personLinearLayout;
    FloatingActionButton favorite;
    CardView aglonemaCardView;
    CardView kambojaCardview;
    CardView pothijauCardview;
    CardView potorangeCardview;
    CardView pupukpetroCardview;
    CardView pupuknpkCardview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        personLinearLayout = findViewById(R.id.person_linear_layout);
        favorite = findViewById(R.id.favorite);
        aglonemaCardView = findViewById(R.id.aglonema_card_view);
        kambojaCardview = findViewById(R.id.kamboja_view);
        pothijauCardview = findViewById(R.id.pot_hijau_view);
        potorangeCardview = findViewById(R.id.pot_orange_view);
        pupukpetroCardview = findViewById(R.id.pupuk_petro_view);
        pupuknpkCardview = findViewById(R.id.pupuk_npk_view);
        personLinearLayout.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main3Activity.class);
            startActivity(intent);
        });
        favorite.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main4Activity.class);
            startActivity(intent);
        });
        aglonemaCardView.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main5Activity.class);
            startActivity(intent);
        });
        kambojaCardview.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main6Activity.class);
            startActivity(intent);
        });
        pothijauCardview.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main7Activity.class);
            startActivity(intent);
        });
        potorangeCardview.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main8Activity.class);
            startActivity(intent);
        });
        pupukpetroCardview.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main9Activity.class);
            startActivity(intent);
        });
        pupuknpkCardview.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), Main10Activity.class);
            startActivity(intent);
        });

    }
}
