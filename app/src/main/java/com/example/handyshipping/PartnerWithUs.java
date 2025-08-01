package com.example.handyshipping;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PartnerWithUs extends AppCompatActivity {

    EditText nameEditText, companyNameEditText, cityEditText, emailEditText, phoneNumberEditText, websiteEditText;
    RadioGroup shiftingRadioGroup;
    Button submitButton;
    TextView resultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partner_with_us);

        // Initialize views
        nameEditText = findViewById(R.id.EditText_name);
        companyNameEditText = findViewById(R.id.EditText_company_name);
        cityEditText = findViewById(R.id.EditText_city);
        emailEditText = findViewById(R.id.EditText_email);
        phoneNumberEditText = findViewById(R.id.EditText_phone_number);
        websiteEditText = findViewById(R.id.EditText_website);
        shiftingRadioGroup = findViewById(R.id.RadioGroup_shifting);
        submitButton = findViewById(R.id.Button_submit);
        resultTextView = findViewById(R.id.TextView_result);

        // Set click listener for submit button
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve entered data
                String name = nameEditText.getText().toString();
                String companyName = companyNameEditText.getText().toString();
                String city = cityEditText.getText().toString();
                String email = emailEditText.getText().toString();
                String phoneNumber = phoneNumberEditText.getText().toString();
                String website = websiteEditText.getText().toString();

                // Get selected shifting service
                int selectedId = shiftingRadioGroup.getCheckedRadioButtonId();
                RadioButton selectedRadioButton = findViewById(selectedId);
                String shiftingService = selectedRadioButton.getText().toString();

                // Validate data
                if (name.isEmpty() || companyName.isEmpty() || city.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() || website.isEmpty()) {
                    Toast.makeText(PartnerWithUs.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    // Display result
                    String result = "Name: " + name + "\n" +
                            "Company Name: " + companyName + "\n" +
                            "City: " + city + "\n" +
                            "Email: " + email + "\n" +
                            "Phone Number: " + phoneNumber + "\n" +
                            "Website: " + website + "\n" +
                            "Shifting Service: " + shiftingService;
                    resultTextView.setText(result);
                }
            }
        });
    }
}
