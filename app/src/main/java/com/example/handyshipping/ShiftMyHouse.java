package com.example.handyshipping;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

public class ShiftMyHouse extends AppCompatActivity {
   // private TextView txtNext;

    CardView shiftMyHome;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shift_my_house);

      //  txtNext = findViewById(R.id.next_button);
        shiftMyHome = findViewById(R.id.next_button);
        shiftMyHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ShiftMyHouse.this, details.class);
                startActivity(intent);
                finish();
            }
        });
    }
}