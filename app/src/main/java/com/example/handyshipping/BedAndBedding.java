package com.example.handyshipping;



import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BedAndBedding extends AppCompatActivity {


        private int countSingleBed = 0;
        private int countDoubleBed = 0;
        private int countQueenBed = 0;
        private int countKingBed = 0;
        private int countBunkBed = 0;

        private TextView txtCountSingleBed;
        private TextView txtCountDoubleBed;
        private TextView txtCountQueenBed;
        private TextView txtCountKingBed;
        private TextView txtCountBunkBed;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_bed_and_bedding);

            txtCountSingleBed = findViewById(R.id.txt_count_single_bed);
            txtCountDoubleBed = findViewById(R.id.txt_count_double_bed);
            txtCountQueenBed = findViewById(R.id.txt_count_queen_bed);
            txtCountKingBed = findViewById(R.id.txt_count_king_bed);
            txtCountBunkBed = findViewById(R.id.txt_count_bunk_bed);

            setupButtons(R.id.btn_minus_single_bed, R.id.btn_plus_single_bed, txtCountSingleBed, "single_bed");
            setupButtons(R.id.btn_minus_double_bed, R.id.btn_plus_double_bed, txtCountDoubleBed, "double_bed");
            setupButtons(R.id.btn_minus_queen_bed, R.id.btn_plus_queen_bed, txtCountQueenBed, "queen_bed");
            setupButtons(R.id.btn_minus_king_bed, R.id.btn_plus_king_bed, txtCountKingBed, "king_bed");
            setupButtons(R.id.btn_minus_bunk_bed, R.id.btn_plus_bunk_bed, txtCountBunkBed, "bunk_bed");
        }

        private void setupButtons(int minusId, int plusId, TextView textView, String countType) {
            Button btnMinus = findViewById(minusId);
            Button btnPlus = findViewById(plusId);

            btnMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    decreaseCount(countType);
                    updateTextView(textView, countType);
                }
            });

            btnPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    increaseCount(countType);
                    updateTextView(textView, countType);
                }
            });
        }

        private void decreaseCount(String countType) {
            switch (countType) {
                case "single_bed":
                    if (countSingleBed > 0) countSingleBed--;
                    break;
                case "double_bed":
                    if (countDoubleBed > 0) countDoubleBed--;
                    break;
                case "queen_bed":
                    if (countQueenBed > 0) countQueenBed--;
                    break;
                case "king_bed":
                    if (countKingBed > 0) countKingBed--;
                    break;
                case "bunk_bed":
                    if (countBunkBed > 0) countBunkBed--;
                    break;
            }
        }

        private void increaseCount(String countType) {
            switch (countType) {
                case "single_bed":
                    countSingleBed++;
                    break;
                case "double_bed":
                    countDoubleBed++;
                    break;
                case "queen_bed":
                    countQueenBed++;
                    break;
                case "king_bed":
                    countKingBed++;
                    break;
                case "bunk_bed":
                    countBunkBed++;
                    break;
            }
        }

        private void updateTextView(TextView textView, String countType) {
            switch (countType) {
                case "single_bed":
                    textView.setText(String.valueOf(countSingleBed));
                    break;
                case "double_bed":
                    textView.setText(String.valueOf(countDoubleBed));
                    break;
                case "queen_bed":
                    textView.setText(String.valueOf(countQueenBed));
                    break;
                case "king_bed":
                    textView.setText(String.valueOf(countKingBed));
                    break;
                case "bunk_bed":
                    textView.setText(String.valueOf(countBunkBed));
                    break;
            }
        }
    }
