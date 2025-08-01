package com.example.handyshipping;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class profile extends AppCompatActivity {
    private TextView mobileNumberTextView;
    private TextView emailTextView;
    private TextView countryTextView;
    private TextView stateTextView;
    private Button deleteAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        mobileNumberTextView = findViewById(R.id.mobile_number);
        emailTextView = findViewById(R.id.email);
        countryTextView = findViewById(R.id.country);
        stateTextView = findViewById(R.id.state);
        deleteAccountButton = findViewById(R.id.delete_account_button);

        // Set the user's details
        setUserData();

        deleteAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle the delete account action
                deleteAccount();
            }
        });
    }

    private void setUserData() {
        // Here you would fetch the user's data from a database or API
        // For now, we'll set the text views with static data
        mobileNumberTextView.setText("9427890041");
        emailTextView.setText("k@gmail.com");
        countryTextView.setText("India");
        stateTextView.setText("Gujarat");
    }

    private void deleteAccount() {
        // Here you would implement the actual account deletion logic
        // For now, we'll just show a toast message
        Toast.makeText(this, "Account deleted", Toast.LENGTH_SHORT).show();
    }
}
