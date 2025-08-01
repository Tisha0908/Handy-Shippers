/*package com.example.handyshipping;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class fetch_main_categories extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fetch_main_categories);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}*/
/*package com.example.handyshipping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.handyshipping.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class fetch_main_categories extends AppCompatActivity {

    private ListView listViewMainCategories;
    private DatabaseReference mainCategoryRef;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> mainCategoryNames;
    private ArrayList<String> mainCategoryKeys;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetch_main_categories);

        listViewMainCategories = findViewById(R.id.listViewMainCategories);
        mainCategoryNames = new ArrayList<>();
        mainCategoryKeys = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, mainCategoryNames);
        listViewMainCategories.setAdapter(adapter);

        mainCategoryRef = FirebaseDatabase.getInstance().getReference().child("mainCategory");
        fetchMainCategories();

        listViewMainCategories.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCategoryKey = mainCategoryKeys.get(position);
            Intent intent = new Intent(fetch_main_categories.this, fetch_sub_categories.class);
            intent.putExtra("MAIN_CATEGORY_KEY", selectedCategoryKey);
            startActivity(intent);
        });
    }


    private void fetchMainCategories() {
        mainCategoryRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                mainCategoryNames.clear();
                mainCategoryKeys.clear();

                for (DataSnapshot categorySnapshot : snapshot.getChildren()) {
                    String categoryName = categorySnapshot.child("category_name").getValue(String.class);
                    String categoryKey = categorySnapshot.getKey();

                    if (categoryName != null && categoryKey != null) {
                        mainCategoryNames.add(categoryName);
                        mainCategoryKeys.add(categoryKey);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(fetch_main_categories.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}*/

package com.example.handyshipping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class fetch_main_categories extends AppCompatActivity {

    private ListView listViewMainCategories;
    private TextView tvTotalPrice;
    private DatabaseReference mainCategoryRef;
    private DatabaseReference subCategoryRef;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> mainCategoryNames;
    private ArrayList<String> mainCategoryKeys;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetch_main_categories);

        listViewMainCategories = findViewById(R.id.listViewMainCategories);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        mainCategoryNames = new ArrayList<>();
        mainCategoryKeys = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, mainCategoryNames);
        listViewMainCategories.setAdapter(adapter);

        mainCategoryRef = FirebaseDatabase.getInstance().getReference().child("mainCategory");
        subCategoryRef = FirebaseDatabase.getInstance().getReference().child("subCategory");

        fetchMainCategories();
        calculateTotalSubcategoryPrice();

        listViewMainCategories.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCategoryKey = mainCategoryKeys.get(position);
            Intent intent = new Intent(fetch_main_categories.this, fetch_sub_categories.class);
            intent.putExtra("MAIN_CATEGORY_KEY", selectedCategoryKey);
            startActivity(intent);
        });
    }

    private void fetchMainCategories() {
        mainCategoryRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                mainCategoryNames.clear();
                mainCategoryKeys.clear();

                for (DataSnapshot categorySnapshot : snapshot.getChildren()) {
                    String categoryName = categorySnapshot.child("category_name").getValue(String.class);
                    String categoryKey = categorySnapshot.getKey();

                    if (categoryName != null && categoryKey != null) {
                        mainCategoryNames.add(categoryName);
                        mainCategoryKeys.add(categoryKey);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(fetch_main_categories.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void calculateTotalSubcategoryPrice() {
        subCategoryRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                int totalPrice = 0;

                for (DataSnapshot subCategorySnapshot : snapshot.getChildren()) {
                    Integer price = subCategorySnapshot.child("price").getValue(Integer.class);
                    Integer quantity = subCategorySnapshot.child("quantity").getValue(Integer.class);

                    if (price != null && quantity != null) {
                        totalPrice += price * quantity;
                    }
                }

                tvTotalPrice.setText("Total Price: " + totalPrice);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(fetch_main_categories.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}


