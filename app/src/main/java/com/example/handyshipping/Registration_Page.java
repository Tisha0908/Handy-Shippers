/*package com.example.handyshipping;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.handyshipping.databinding.ActivityRegistrationPageBinding;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class Registration_Page extends AppCompatActivity {

    ActivityRegistrationPageBinding binding;

    ProgressDialog progressDialog;
    FirebaseAuth firebaseAuth;
    FirebaseFirestore firebaseFirestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistrationPageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        firebaseAuth = FirebaseAuth.getInstance();
        firebaseFirestore = FirebaseFirestore.getInstance();

        progressDialog = new ProgressDialog(this);


        binding.SignupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = binding.Name.getText().toString();
                String number = binding.MobileNo.getText().toString();
                String email = binding.EmaiId.getText().toString().trim();
                String password = binding.Password.getText().toString();

                if (TextUtils.isEmpty(name)) {
                    binding.Name.setError("Enter your name");
                    return;
                }
                if (!name.matches("^[a-zA-Z]+\\s[a-zA-Z]+$")) {
                    binding.Name.setError("Enter a valid name with at least one space");
                    return;
                }

                if (email.isEmpty()) {
                    binding.EmaiId.setError("Enter your email");
                    return;
                }

                if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    binding.EmaiId.setError("Enter a valid email address");
                    return;
                }

                if (password.isEmpty()) {
                    binding.Password.setError("Enter your password");
                    return;
                }

                if (password.isEmpty() || password.length() < 6) {
                    binding.Password.setError("Enter a password with at least 6 characters");
                    return;
                }

                String mobileNumberRegex = "^[0-9]{10}$";
                if (!number.matches(mobileNumberRegex)) {
                    Toast.makeText(Registration_Page.this, "Invalid mobile number format", Toast.LENGTH_SHORT).show();
                    return;
                }

                progressDialog.setMessage("Registering user...");
                progressDialog.show();

                firebaseAuth.createUserWithEmailAndPassword(email, password)
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                startActivity(new Intent(Registration_Page.this, Login_Page.class));
                                progressDialog.cancel();

                                firebaseFirestore.collection("User")
                                        .document(FirebaseAuth.getInstance().getUid())
                                        .set(new UserModel(name, number, email));
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(Registration_Page.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                progressDialog.cancel();
                            }
                        });
            }
        });

        binding.Logintext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Registration_Page.this, Login_Page.class));
            }
        });
    }
//    private boolean isValidPassword(String password) {
//        // Password must be 8 characters long, include at least 1 special character, 1 capital letter, and 1 small letter
//        String passwordRegex = "^(?=.[0-9])(?=.[a-z])(?=.[A-Z])(?=.[@#$%^&+=!]).{8,}$";
//
//        try {
//            Pattern pattern = Pattern.compile(passwordRegex);
//            Matcher matcher = pattern.matcher(password);
//            return matcher.matches();
//        } catch (PatternSyntaxException e) {
//            // Handle the exception (e.g., log it or display an error message)
//            e.printStackTrace();
//            return false;
//        }
        }*/
package com.example.handyshipping;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.handyshipping.databinding.ActivityRegistrationPageBinding;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Registration_Page extends AppCompatActivity {

    ActivityRegistrationPageBinding binding;

    ProgressDialog progressDialog;
    FirebaseAuth firebaseAuth;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistrationPageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        firebaseAuth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("User");

        progressDialog = new ProgressDialog(this);

        binding.SignupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = binding.Name.getText().toString();
                String number = binding.MobileNo.getText().toString();
                String email = binding.EmaiId.getText().toString().trim();
                String password = binding.Password.getText().toString();

                if (TextUtils.isEmpty(name)) {
                    binding.Name.setError("Enter your name");
                    return;
                }
                if (!name.matches("^[a-zA-Z]+\\s[a-zA-Z]+$")) {
                    binding.Name.setError("Enter a valid name with at least one space");
                    return;
                }

                if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    binding.EmaiId.setError("Enter a valid email address");
                    return;
                }

                if (TextUtils.isEmpty(password) || password.length() < 6) {
                    binding.Password.setError("Enter a password with at least 6 characters");
                    return;
                }

                String mobileNumberRegex = "^[0-9]{10}$";
                if (!number.matches(mobileNumberRegex)) {
                    Toast.makeText(Registration_Page.this, "Invalid mobile number format", Toast.LENGTH_SHORT).show();
                    return;
                }

                progressDialog.setMessage("Registering user...");
                progressDialog.show();

                firebaseAuth.createUserWithEmailAndPassword(email, password)
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                // Get the unique user ID
                                String userId = firebaseAuth.getCurrentUser().getUid();

                                // Create a user model instance
                                UserModel userModel = new UserModel(name, number, email);

                                // Save user data to Realtime Database
                                databaseReference.child(userId).setValue(userModel)
                                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                                            @Override
                                            public void onSuccess(Void aVoid) {
                                                Toast.makeText(Registration_Page.this, "Registration successful", Toast.LENGTH_SHORT).show();
                                                startActivity(new Intent(Registration_Page.this, Login_Page.class));
                                                progressDialog.cancel();
                                            }
                                        })
                                        .addOnFailureListener(new OnFailureListener() {
                                            @Override
                                            public void onFailure(@NonNull Exception e) {
                                                Toast.makeText(Registration_Page.this, "Failed to save user data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                                progressDialog.cancel();
                                            }
                                        });
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(Registration_Page.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                progressDialog.cancel();
                            }
                        });
            }
        });

        binding.Logintext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Registration_Page.this, Login_Page.class));
            }
        });
    }
}


