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
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class source_destination extends AppCompatActivity {

        private TextView sourceFloor, destinationFloor;
        private EditText sourceLocality, destinationLocality;
        private CheckBox sourceNormalLift, sourceServiceLift, destinationNormalLift, destinationServiceLift;
        private Button decrementSourceFloor, incrementSourceFloor, decrementDestinationFloor, incrementDestinationFloor, nextButton;

        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            // Initialize Views
            sourceLocality = findViewById(R.id.sourceLocality);
            destinationLocality = findViewById(R.id.destinationLocality);

            sourceNormalLift = findViewById(R.id.sourceNormalLift);
            sourceServiceLift = findViewById(R.id.sourceServiceLift);
            destinationNormalLift = findViewById(R.id.destinationNormalLift);
            destinationServiceLift = findViewById(R.id.destinationServiceLift);

            sourceFloor = findViewById(R.id.sourceFloor);
            destinationFloor = findViewById(R.id.destinationFloor);

            decrementSourceFloor = findViewById(R.id.decrementSourceFloor);
            incrementSourceFloor = findViewById(R.id.incrementSourceFloor);
            decrementDestinationFloor = findViewById(R.id.decrementDestinationFloor);
            incrementDestinationFloor = findViewById(R.id.incrementDestinationFloor);
            nextButton = findViewById(R.id.nextButton);

            // Set click listeners for floor buttons
            decrementSourceFloor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    decrementFloor(sourceFloor);
                }
            });

            incrementSourceFloor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    incrementFloor(sourceFloor);
                }
            });

            decrementDestinationFloor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    decrementFloor(destinationFloor);
                }
            });

            incrementDestinationFloor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    incrementFloor(destinationFloor);
                }
            });

            // Set click listener for next button
            nextButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Handle the next button click
                    // You can start a new activity or perform any desired action here
                }
            });
        }

        private void decrementFloor(TextView floorView) {
            int count = Integer.parseInt(floorView.getText().toString());
            if (count > 0) {
                floorView.setText(String.valueOf(count - 1));
            }
        }

        private void incrementFloor(TextView floorView) {
            int count = Integer.parseInt(floorView.getText().toString());
            floorView.setText(String.valueOf(count + 1));
        }
    }
