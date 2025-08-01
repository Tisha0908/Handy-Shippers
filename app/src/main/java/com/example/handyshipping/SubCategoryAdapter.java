package com.example.handyshipping;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

/*import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class SubCategoryAdapter extends ArrayAdapter<SubCategory> {

    public SubCategoryAdapter(@NonNull Context context, @NonNull ArrayList<SubCategory> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_subcategory, parent, false);
        }

        SubCategory subCategory = getItem(position);

        TextView tvName = convertView.findViewById(R.id.tvSubcategoryName);
        TextView tvPrice = convertView.findViewById(R.id.tvSubcategoryPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvQuantity);
        Button btnDecrement = convertView.findViewById(R.id.btnDecrement);
        Button btnIncrement = convertView.findViewById(R.id.btnIncrement);

        tvName.setText(subCategory.getName());
        tvPrice.setText(subCategory.getPrice() + " ");
        tvQuantity.setText(String.valueOf(subCategory.getQuantity()));

        btnDecrement.setOnClickListener(v -> {
            if (subCategory.getQuantity() > 1) {
                subCategory.setQuantity(subCategory.getQuantity() - 1);
                notifyDataSetChanged();
            }
        });

        btnIncrement.setOnClickListener(v -> {
            subCategory.setQuantity(subCategory.getQuantity() + 1);
            notifyDataSetChanged();
        });

        return convertView;
    }
}*/
/*import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class SubCategoryAdapter extends ArrayAdapter<SubCategory> {

    public SubCategoryAdapter(@NonNull Context context, @NonNull ArrayList<SubCategory> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_subcategory, parent, false);
        }

        SubCategory subCategory = getItem(position);

        // View references
        TextView tvName = convertView.findViewById(R.id.tvSubcategoryName);
        TextView tvPrice = convertView.findViewById(R.id.tvSubcategoryPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvQuantity);
        TextView tvTotal = convertView.findViewById(R.id.tvTotal);
        Button btnDecrement = convertView.findViewById(R.id.btnDecrement);
        Button btnIncrement = convertView.findViewById(R.id.btnIncrement);

        // Set initial values
        tvName.setText(subCategory.getName());
        tvPrice.setText(subCategory.getPrice());
        tvQuantity.setText(String.valueOf(subCategory.getQuantity()));
        updateTotal(tvTotal, subCategory);

        // Decrement button logic
        btnDecrement.setOnClickListener(v -> {
            if (subCategory.getQuantity() > 1) { // Prevent decrementing below 1
                subCategory.setQuantity(subCategory.getQuantity() - 1);
                tvQuantity.setText(String.valueOf(subCategory.getQuantity())); // Update quantity text
                updateTotal(tvTotal, subCategory); // Update total
            }
        });

        // Increment button logic
        btnIncrement.setOnClickListener(v -> {
            subCategory.setQuantity(subCategory.getQuantity() + 1);
            tvQuantity.setText(String.valueOf(subCategory.getQuantity())); // Update quantity text
            updateTotal(tvTotal, subCategory); // Update total
        });

        return convertView;
    }

    private void updateTotal(TextView tvTotal, SubCategory subCategory) {
        int price = Integer.parseInt(subCategory.getPrice()); // Convert price from String to Integer
        int total = price * subCategory.getQuantity();
        tvTotal.setText("" + total );
    }
}*/
public class SubCategoryAdapter extends ArrayAdapter<SubCategory> {
    private final ArrayList<SubCategory> subCategoryList;

    public SubCategoryAdapter(Context context, ArrayList<SubCategory> subCategories) {
        super(context, 0, subCategories);
        this.subCategoryList = subCategories;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_subcategory, parent, false);
        }

        SubCategory subCategory = getItem(position);

        // View references
        TextView tvName = convertView.findViewById(R.id.tvSubcategoryName);
        TextView tvPrice = convertView.findViewById(R.id.tvSubcategoryPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvQuantity);
        TextView tvTotal = convertView.findViewById(R.id.tvTotal);
        Button btnDecrement = convertView.findViewById(R.id.btnDecrement);
        Button btnIncrement = convertView.findViewById(R.id.btnIncrement);

        // Set initial values
        tvName.setText(subCategory.getName());
        tvPrice.setText(subCategory.getPrice());
        tvQuantity.setText(String.valueOf(subCategory.getQuantity()));
        updateTotal(tvTotal, subCategory);

        // Decrement button logic
        btnDecrement.setOnClickListener(v -> {
            if (subCategory.getQuantity() > 1) {
                subCategory.setQuantity(subCategory.getQuantity() - 1);
                tvQuantity.setText(String.valueOf(subCategory.getQuantity()));
                updateTotal(tvTotal, subCategory);
            }
        });

        // Increment button logic
        btnIncrement.setOnClickListener(v -> {
            subCategory.setQuantity(subCategory.getQuantity() + 1);
            tvQuantity.setText(String.valueOf(subCategory.getQuantity()));
            updateTotal(tvTotal, subCategory);
        });

        return convertView;
    }

    private void updateTotal(TextView tvTotal, SubCategory subCategory) {
        int price = Integer.parseInt(subCategory.getPrice());
        int total = price * subCategory.getQuantity();
        tvTotal.setText("" + total );
    }

}
