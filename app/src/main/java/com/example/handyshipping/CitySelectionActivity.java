package com.example.handyshipping;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class CitySelectionActivity extends AppCompatActivity {


    CardView BookingPackage, CustomizePackage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_city_selection);

        BookingPackage = findViewById(R.id.shiftMyHome);
        CustomizePackage = findViewById(R.id.shiftMyOffice);

    }
}


















//    private Spinner sourceCitySpinner, destinationCitySpinner;
//    private TextView selectedTimeTextView1, selectedTimeTextView2;
//    private Button nextButton;
//    private int selectedHour1, selectedMinute1, selectedHour2, selectedMinute2;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_city_selection);
//
//        sourceCitySpinner = findViewById(R.id.sourceCitySpinner);
//        destinationCitySpinner = findViewById(R.id.destinationCitySpinner);
//        selectedTimeTextView1 = findViewById(R.id.selectedTimeTextView1);
//        selectedTimeTextView2 = findViewById(R.id.selectedTimeTextView2);
//        nextButton = findViewById(R.id.nextButton);
//
//        sourceCitySpinner.setOnItemSelectedListener(this);
//
//        ArrayAdapter<String> sourceAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, getResources().getStringArray(R.array.gujarat_cities));
//        sourceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        sourceCitySpinner.setAdapter(sourceAdapter);
//
//        ArrayAdapter<String> destinationAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, getResources().getStringArray(R.array.gujarat_cities));
//        destinationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        destinationCitySpinner.setAdapter(destinationAdapter);
//
//        // Set click listeners for both time TextViews
//        selectedTimeTextView1.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showTimePickerDialog(1);
//            }
//        });
//
//        selectedTimeTextView2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showTimePickerDialog(2);
//            }
//        });
//
//        // Set a click listener on the Next button
//        nextButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // Handle the next button click
//                // Add your logic here
//            }
//        });
//    }
//
//    private void showTimePickerDialog(final int timeNumber) {
//        // Get the current time
//        final Calendar calendar = Calendar.getInstance();
//        int hour = calendar.get(Calendar.HOUR_OF_DAY);
//        int minute = calendar.get(Calendar.MINUTE);
//
//        // Create a new TimePickerDialog
//        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
//                new TimePickerDialog.OnTimeSetListener() {
//                    @Override
//                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
//                        // Handle the time selection
//                        if (timeNumber == 1) {
//                            selectedHour1 = hourOfDay;
//                            selectedMinute1 = minute;
//                            String selectedTime = String.format("%02d:%02d", selectedHour1, selectedMinute1);
//                            selectedTimeTextView1.setText(selectedTime);
//                        } else if (timeNumber == 2) {
//                            selectedHour2 = hourOfDay;
//                            selectedMinute2 = minute;
//                            String selectedTime = String.format("%02d:%02d", selectedHour2, selectedMinute2);
//                            selectedTimeTextView2.setText(selectedTime);
//                        }
//                    }
//                }, hour, minute, false);
//
//        // Show the time picker dialog
//        timePickerDialog.show();
//    }
//
//    @Override
//    public void onItemSelected(AdapterView<?> arg0, View arg1, int position, long id) {
//        // Handle item selection if needed
//    }
//
//    @Override
//    public void onNothingSelected(AdapterView<?> arg0) {
//        // Handle case when nothing is selected
//    }
//
//    @Override
//    public void onBackPressed() {
//        super.onBackPressed();
//    }
//}
