package com.example.handyshipping;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

public class PaymentPage extends AppCompatActivity implements PaymentResultListener {

    private TextView txtPaymentStatus, editAmount;
    private Button btnPay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_page);

        txtPaymentStatus = findViewById(R.id.paystat);
        editAmount = findViewById(R.id.amt);
        btnPay = findViewById(R.id.register_button);

        // Pre-load the Checkout for better performance
        Checkout.preload(getApplicationContext());

        // Get the amount from the intent
        int amount = getIntent().getIntExtra("amount", 1000);
        editAmount.setText(String.valueOf(amount)); // Set the default amount to 50 Rs

        // Set the button click listener to start the payment process
        btnPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Convert the input amount to an integer and start the payment process
                String amountStr = editAmount.getText().toString();
                if (!amountStr.isEmpty()) {
                    int amount = Integer.parseInt(amountStr);
                    startPayment(amount);
                } else {
                    Toast.makeText(PaymentPage.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Method to start the payment process
    private void startPayment(int amount) {
        // Create an instance of the Checkout class
        Checkout checkout = new Checkout();

        // Set the Key ID (replace with your own Key ID)
        checkout.setKeyID("rzp_test_97Q16gy04EqB2H");

        try {
            // Create a JSONObject for the payment options
            JSONObject paymentOptions = new JSONObject();
            paymentOptions.put("name", "Handy Shipping");
            paymentOptions.put("description", "Payment Description");
            paymentOptions.put("currency", "INR");
            paymentOptions.put("amount", amount * 100); // Amount in paise (1 INR = 100 paise)
            paymentOptions.put("theme.color", "#3399cc"); // Customize theme color (optional)

            // Enable retry mechanism (optional)
            JSONObject retryObj = new JSONObject();
            retryObj.put("enabled", true);
            retryObj.put("max_count", 4);
            paymentOptions.put("retry", retryObj);

            // Open the payment interface
            checkout.open(PaymentPage.this, paymentOptions);
        } catch (Exception e) {
            Toast.makeText(PaymentPage.this, "Something went wrong: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    // PaymentResultListener methods
    @Override
    public void onPaymentSuccess(String paymentId) {
        // Payment successful: Display the payment ID
        txtPaymentStatus.setText("Payment successful: " + paymentId);
        Toast.makeText(this, "Payment successful!", Toast.LENGTH_SHORT).show();
    }


    @Override
    public void onPaymentError(int code, String message) {
        // Payment failed: Display the error message
        txtPaymentStatus.setText("Error: " + message);
        Toast.makeText(this, "Payment failed: " + message, Toast.LENGTH_SHORT).show();
    }
}
