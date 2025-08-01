package com.example.handyshipping;

import androidx.appcompat.app.AppCompatActivity;

public class InventoryActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_inventory);
//
//        // Set click listeners for expandable category buttons
//        Button homeButton = findViewById(R.id.home_button);
//        homeButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // Expand Home sub-buttons (example using a dialog)
//                AlertDialog.Builder builder = new AlertDialog.Builder(InventoryActivity.this);
//                builder.setTitle("Home Items");
//
//                // Create ListView for sub-buttons (adapt based on your data source)
//                List<String> homeItems = Arrays.asList("LED TV", "Sofa", "Air Conditioner"); // Add more items
//                ListView subButtonList = new ListView(InventoryActivity.this);
//                subButtonList.setAdapter(new ArrayAdapter<>(InventoryActivity.this, android.R.layout.simple_list_item_1, homeItems));

                // Handle sub-button clicks within the dialog
//                subButtonList.setOnItemClickListener(new AdapterView<>().OnItemClickListener() {
//                    @Override
//                    public void onItemClick(AdapterView<?> getParent(), View view, int position, long id) {
//                        String selectedHomeItem = homeItems.get(position);
//                        // Add selected item to inventory list
//                    }
//                });

//                builder.setView(subButtonList);
//                builder.create().show();
            }
//        });

        // Similarly, handle Office button clicks and sub-buttons
//        Button officeButton = findViewById(R.id.office_button);
        // ...

        // Set click listener for Next button
//        Button nextButton = findViewById(R.id.next_button);
//        nextButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // Navigate to the next screen, passing the selected inventory
//            }
//        });
//    }