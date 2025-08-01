/*package com.example.handyshipping;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class fetch_sub_categories extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fetch_sub_categories);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}*/
/*package com.example.handyshipping;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class fetch_sub_categories extends AppCompatActivity {

    private ListView listViewSubCategories;
    private DatabaseReference subCategoryRef;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> subCategoryDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetch_sub_categories);

        listViewSubCategories = findViewById(R.id.listViewSubCategories);
        subCategoryDetails = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, subCategoryDetails);
        listViewSubCategories.setAdapter(adapter);

        String mainCategoryKey = getIntent().getStringExtra("MAIN_CATEGORY_KEY");

        if (mainCategoryKey != null) {
            subCategoryRef = FirebaseDatabase.getInstance().getReference()
                    .child("mainCategory")
                    .child(mainCategoryKey)
                    .child("subcategories");
            fetchSubCategories();
        } else {
            Toast.makeText(this, "Invalid category key", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchSubCategories() {
        subCategoryRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                subCategoryDetails.clear();

                for (DataSnapshot subCategorySnapshot : snapshot.getChildren()) {
                    String subCategoryName = subCategorySnapshot.child("subcategory_name").getValue(String.class);
                    String subCategoryPrice = subCategorySnapshot.child("subcategory_price").getValue(String.class);
                    if (subCategoryName != null && subCategoryPrice != null) {
                        subCategoryDetails.add(subCategoryName + " : " + subCategoryPrice);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(fetch_sub_categories.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}*/
package com.example.handyshipping;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class fetch_sub_categories extends AppCompatActivity {

    private ListView listViewSubCategories;
    private DatabaseReference subCategoryRef;
    private SubCategoryAdapter adapter;
    private ArrayList<SubCategory> subCategories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetch_sub_categories);

        listViewSubCategories = findViewById(R.id.listViewSubCategories);
        subCategories = new ArrayList<>();
        adapter = new SubCategoryAdapter(this, subCategories);
        listViewSubCategories.setAdapter(adapter);

        String mainCategoryKey = getIntent().getStringExtra("MAIN_CATEGORY_KEY");

        if (mainCategoryKey != null) {
            subCategoryRef = FirebaseDatabase.getInstance().getReference()
                    .child("mainCategory")
                    .child(mainCategoryKey)
                    .child("subcategories");
            fetchSubCategories();
        } else {
            Toast.makeText(this, "Invalid category key", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchSubCategories() {
        subCategoryRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                subCategories.clear();

                for (DataSnapshot subCategorySnapshot : snapshot.getChildren()) {
                    String name = subCategorySnapshot.child("subcategory_name").getValue(String.class);
                    String price = subCategorySnapshot.child("subcategory_price").getValue(String.class);
                    if (name != null && price != null) {
                        subCategories.add(new SubCategory(name, price, 1));
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(fetch_sub_categories.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}





