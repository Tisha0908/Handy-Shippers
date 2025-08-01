package com.example.handyshipping;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class buttonplus extends AppCompatActivity {

        private int countSingleSeater = 0;
        private int countTwoSeater = 0;
        private int countThreeSeater = 0;
        private int countReclinerChair = 0;
        private int countOttoman = 0;

        private TextView txtSingleSeater;
        private TextView txtTwoSeater;
        private TextView txtThreeSeater;
        private TextView txtReclinerChair;
        private TextView txtOttoman;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_buttonplus);

            txtSingleSeater = findViewById(R.id.txt_single_seater);
            txtTwoSeater = findViewById(R.id.txt_two_seater);
            txtThreeSeater = findViewById(R.id.txt_three_seater);
            txtReclinerChair = findViewById(R.id.txt_recliner_chair);
            txtOttoman = findViewById(R.id.txt_ottoman);

            setupButtons(R.id.btn_minus_single_seater, R.id.btn_plus_single_seater, txtSingleSeater, "single_seater");
            setupButtons(R.id.btn_minus_two_seater, R.id.btn_plus_two_seater, txtTwoSeater, "two_seater");
            setupButtons(R.id.btn_minus_three_seater, R.id.btn_plus_three_seater, txtThreeSeater, "three_seater");
            setupButtons(R.id.btn_minus_recliner_chair, R.id.btn_plus_recliner_chair, txtReclinerChair, "recliner_chair");
            setupButtons(R.id.btn_minus_ottoman, R.id.btn_plus_ottoman, txtOttoman, "ottoman");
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
                case "single_seater":
                    if (countSingleSeater > 0) countSingleSeater--;
                    break;
                case "two_seater":
                    if (countTwoSeater > 0) countTwoSeater--;
                    break;
                case "three_seater":
                    if (countThreeSeater > 0) countThreeSeater--;
                    break;
                case "recliner_chair":
                    if (countReclinerChair > 0) countReclinerChair--;
                    break;
                case "ottoman":
                    if (countOttoman > 0) countOttoman--;
                    break;
            }
        }

        private void increaseCount(String countType) {
            switch (countType) {
                case "single_seater":
                    countSingleSeater++;
                    break;
                case "two_seater":
                    countTwoSeater++;
                    break;
                case "three_seater":
                    countThreeSeater++;
                    break;
                case "recliner_chair":
                    countReclinerChair++;
                    break;
                case "ottoman":
                    countOttoman++;
                    break;
            }
        }

        private void updateTextView(TextView textView, String countType) {
            switch (countType) {
                case "single_seater":
                    textView.setText(String.valueOf(countSingleSeater));
                    break;
                case "two_seater":
                    textView.setText(String.valueOf(countTwoSeater));
                    break;
                case "three_seater":
                    textView.setText(String.valueOf(countThreeSeater));
                    break;
                case "recliner_chair":
                    textView.setText(String.valueOf(countReclinerChair));
                    break;
                case "ottoman":
                    textView.setText(String.valueOf(countOttoman));
                    break;
            }
        }

        public void onNextClick(View view) {
            // Handle the Next button click
            // You can add the logic to proceed to the next screen or perform any other action
        }
    }
