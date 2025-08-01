package com.example.handyshipping;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class details_page extends AppCompatActivity {

    private Button btnSelectDate;
    private TextView txtSelectedDate;
    private Spinner spinnerSelectTime;
    private Button btn1Bhk;
    private Button btn2Bhk;
    private Button btn3Bhk;
    private Button btn4Bhk;
    private Button btn1Rk;
    private Button btnStudioApt;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.details_page);

        // Initialize views
        btnSelectDate = findViewById(R.id.btn_select_date);
        txtSelectedDate = findViewById(R.id.txt_selected_date);
        spinnerSelectTime = findViewById(R.id.spinner_select_time);
        btn1Bhk = findViewById(R.id.btn_1_bhk);
        btn2Bhk = findViewById(R.id.btn_2_bhk);
        btn3Bhk = findViewById(R.id.btn_3_bhk);
        btn4Bhk = findViewById(R.id.btn_4_bhk);
        btn1Rk = findViewById(R.id.btn_1_rk);
        btnStudioApt = findViewById(R.id.btn_studio_apt);
        btnNext = findViewById(R.id.btn_next);

        // Set up date picker dialog
        btnSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(details_page.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                                txtSelectedDate.setText(selectedDate);
                            }
                        }, year, month, day);
                datePickerDialog.show();
            }
        });

        // Set up spinner
        spinnerSelectTime.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Handle the selection of time
                String selectedTime = parent.getItemAtPosition(position).toString();
                Toast.makeText(details_page.this, "Selected time: " + selectedTime, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        // Set up button click listeners
        View.OnClickListener onCircleClick = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                String houseType = button.getText().toString();
                Toast.makeText(details_page.this, "Selected house type: " + houseType, Toast.LENGTH_SHORT).show();
            }
        };

        btn1Bhk.setOnClickListener(onCircleClick);
        btn2Bhk.setOnClickListener(onCircleClick);
        btn3Bhk.setOnClickListener(onCircleClick);
        btn4Bhk.setOnClickListener(onCircleClick);
        btn1Rk.setOnClickListener(onCircleClick);
        btnStudioApt.setOnClickListener(onCircleClick);

        // Set up next button click listener
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(details_page.this, fetch_main_categories.class);
                startActivity(intent);
            }
        });
    }
}
