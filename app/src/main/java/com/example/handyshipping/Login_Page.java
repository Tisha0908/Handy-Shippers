package com.example.handyshipping;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.handyshipping.databinding.ActivityLoginPageBinding;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

public class Login_Page extends AppCompatActivity {

    ActivityLoginPageBinding binding;
    FirebaseAuth firebaseAuth;
    ProgressDialog progressDialog;
    GoogleSignInClient googleSignInClient;
    private int counter = 3;
    public static String PREFS_NAME="MyPrefsFile";

//    -------------------------Google Sign Button --------------------------------

    private final ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult result) {
            if (result.getResultCode() == RESULT_OK){
                Task<GoogleSignInAccount> accountTask = GoogleSignIn.getSignedInAccountFromIntent(result.getData());
                try {
                    GoogleSignInAccount signInAccount = accountTask.getResult(ApiException.class);
                    AuthCredential authCredential = GoogleAuthProvider.getCredential(signInAccount.getIdToken(), null);
                    firebaseAuth.signInWithCredential(authCredential).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()){
                                firebaseAuth = FirebaseAuth.getInstance();
                                Toast.makeText(Login_Page.this, "Signed in Successfully", Toast.LENGTH_SHORT).show();

                                SharedPreferences sharedPreferences = getSharedPreferences(Login_Page.PREFS_NAME, 0);
                                SharedPreferences.Editor editor = sharedPreferences.edit();

                                editor.putBoolean("hasLoggedIn", true);
                                editor.commit();

                                Intent intent = new Intent(Login_Page.this, Home_Page.class);
                                startActivity(intent);
                                finish();
//                                startActivity(new Intent(Login_Page.this, Home_Page.class));
//                                finish();
                            } else  {
                                Toast.makeText(Login_Page.this, "Failed to Sign" + task.getException(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                } catch (ApiException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityLoginPageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        firebaseAuth=FirebaseAuth.getInstance();
        progressDialog=new ProgressDialog(this);

        //---------------Login with emailid and password-----------

        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=binding.LoginEmailid.getText().toString().trim();
                String password=binding.Loginpassword.getText().toString().trim();
                progressDialog.show();
                firebaseAuth.signInWithEmailAndPassword(email,password)
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                progressDialog.cancel();
                                // Email Id Verification link send code
                                firebaseAuth.getCurrentUser().sendEmailVerification().addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        if (task.isSuccessful()){
//                                            Toast.makeText(Login_Page.this, "User Registered Successfully", Toast.LENGTH_SHORT).show();
                                            if (firebaseAuth.getCurrentUser().isEmailVerified()){
                                                SharedPreferences sharedPreferences = getSharedPreferences(Login_Page.PREFS_NAME, 0);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putBoolean("hasLoggedIn", true);
                                                editor.commit();

                                                Intent intent = new Intent(Login_Page.this, Home_Page.class);
                                                startActivity(intent);
                                                finish();

                                                Toast.makeText(Login_Page.this, "Login Successful" , Toast.LENGTH_SHORT).show();
                                            } else {
                                                Toast.makeText(Login_Page.this, "Please Verify you Mail Id.", Toast.LENGTH_SHORT).show();
                                            }

                                        }  else {
                                            Toast.makeText(Login_Page.this, task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
//                                Toast.makeText(Login_Page.this, "Login Successful" , Toast.LENGTH_SHORT).show();
//                                SharedPreferences sharedPreferences = getSharedPreferences(Login_Page.PREFS_NAME, 0);
//                                SharedPreferences.Editor editor = sharedPreferences.edit();
//
//                                editor.putBoolean("hasLoggedIn", true);
//                                editor.commit();
//
//                                Intent intent = new Intent(Login_Page.this, Home_Page.class);
//                                startActivity(intent);
//                                finish();
//                                startActivity(new Intent(Login_Page.this, Home_Page.class));
//                                finish();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                progressDialog.cancel();
//                                Toast.makeText(Login_Page.this, e.getMessage(),Toast.LENGTH_SHORT).show();
//                                Toast.makeText(Login_Page.this, "The Password is Incorrect",Toast.LENGTH_SHORT).show();

                                // Login Attempt validation
                                counter--;
                                Toast.makeText(Login_Page.this, "Password is Incorrect Attempts Left " + counter, Toast.LENGTH_SHORT).show();

                                if (counter <=0){
                                    binding.loginButton.setEnabled(false);
                                    Toast.makeText(Login_Page.this, "Attempts Exhausted", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });

//        ---------------------reset password button----------------------------------
        binding.resetpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=binding.LoginEmailid.getText().toString();
                progressDialog.setTitle("Sending Email");
                progressDialog.show();
                firebaseAuth.sendPasswordResetEmail(email)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                progressDialog.cancel();
                                Toast.makeText(Login_Page.this, "Email Sent" , Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                progressDialog.cancel();
//                                Toast.makeText(Login_Page.this, e.getMessage(),Toast.LENGTH_SHORT).show();
                                Toast.makeText(Login_Page.this, "The Email-id is Incorrect",Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });
//        ----------------------------new create new register page----------------------

        binding.signupText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Login_Page.this, Registration_Page.class);
                startActivity(intent);
                finish();
            }
        });
//---------------------------google sign button ------------------------
        FirebaseApp.initializeApp(this);
//        imageView = findViewById(R.id.googlebutton);

        GoogleSignInOptions options = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.clint_id)) //clint_id get in values-->string.xml file
                .requestEmail()
                .build();

        googleSignInClient = GoogleSignIn.getClient(Login_Page.this, options);

        firebaseAuth = FirebaseAuth.getInstance();

        binding.googlesigin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = googleSignInClient.getSignInIntent();
                activityResultLauncher.launch(intent);
            }
        });
    }
}