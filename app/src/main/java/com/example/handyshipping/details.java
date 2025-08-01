package com.example.handyshipping;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class details extends AppCompatActivity {

        private int countLedBelow40 = 0;
        private int countLed4250 = 0;
        private int countLedAbove52 = 0;
        private int countCrtTv = 0;
        private int countSingleDoorFridge = 0;

        private TextView txtCountLedBelow40;
        private TextView txtCountLed4250;
        private TextView txtCountLedAbove52;
        private TextView txtCountCrtTv;
        private TextView txtCountSingleDoorFridge;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_details);

            txtCountLedBelow40 = findViewById(R.id.txt_count_led_below_40);
            txtCountLed4250 = findViewById(R.id.txt_count_led_42_50);
            txtCountLedAbove52 = findViewById(R.id.txt_count_led_above_52);
            txtCountCrtTv = findViewById(R.id.txt_count_crt_tv);
            txtCountSingleDoorFridge = findViewById(R.id.txt_count_single_door_fridge);

            setupButtons(R.id.btn_minus_led_below_40, R.id.btn_plus_led_below_40, txtCountLedBelow40, "led_below_40");
            setupButtons(R.id.btn_minus_led_42_50, R.id.btn_plus_led_42_50, txtCountLed4250, "led_42_50");
            setupButtons(R.id.btn_minus_led_above_52, R.id.btn_plus_led_above_52, txtCountLedAbove52, "led_above_52");
            setupButtons(R.id.btn_minus_crt_tv, R.id.btn_plus_crt_tv, txtCountCrtTv, "crt_tv");
            setupButtons(R.id.btn_minus_single_door_fridge, R.id.btn_plus_single_door_fridge, txtCountSingleDoorFridge, "single_door_fridge");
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
                case "led_below_40":
                    if (countLedBelow40 > 0) countLedBelow40--;
                    break;
                case "led_42_50":
                    if (countLed4250 > 0) countLed4250--;
                    break;
                case "led_above_52":
                    if (countLedAbove52 > 0) countLedAbove52--;
                    break;
                case "crt_tv":
                    if (countCrtTv > 0) countCrtTv--;
                    break;
                case "single_door_fridge":
                    if (countSingleDoorFridge > 0) countSingleDoorFridge--;
                    break;
            }
        }

        private void increaseCount(String countType) {
            switch (countType) {
                case "led_below_40":
                    countLedBelow40++;
                    break;
                case "led_42_50":
                    countLed4250++;
                    break;
                case "led_above_52":
                    countLedAbove52++;
                    break;
                case "crt_tv":
                    countCrtTv++;
                    break;
                case "single_door_fridge":
                    countSingleDoorFridge++;
                    break;
            }
        }

        private void updateTextView(TextView textView, String countType) {
            switch (countType) {
                case "led_below_40":
                    textView.setText(String.valueOf(countLedBelow40));
                    break;
                case "led_42_50":
                    textView.setText(String.valueOf(countLed4250));
                    break;
                case "led_above_52":
                    textView.setText(String.valueOf(countLedAbove52));
                    break;
                case "crt_tv":
                    textView.setText(String.valueOf(countCrtTv));
                    break;
                case "single_door_fridge":
                    textView.setText(String.valueOf(countSingleDoorFridge));
                    break;
            }
        }
    }
