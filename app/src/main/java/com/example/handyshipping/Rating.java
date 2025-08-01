package com.example.handyshipping;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Rating extends AppCompatActivity {
    //ReviewManager manager;
    //ReviewInfo reviewInfo;
   /* private RatingBar ratingBar;
    private EditText contentEditText;
    private Button submitButton, cancelButton;
    private CardView cardView;*/
    //InAppReview inAppReview;

    private RatingBar ratingBar;
    private EditText contentEditText;
    private Button submitButton, cancelButton;
    private DatabaseReference feedbackRef;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);
        /*inAppReview=new InAppReview();
            inAppReview.askUserForReview(Rating.this);*/
       /* manager= ReviewManagerFactory.create(Rating.this);
        Task<ReviewInfo> request=manager.requestReviewFlow();
        request.addOnCompleteListener(new OnCompleteListener<ReviewInfo>() {
            @Override
            public void onComplete(@NonNull Task<ReviewInfo> task) {
                if(task.isSuccessful()){
                    reviewInfo=task.getResult();
                    Task<Void> flow=manager.launchReviewFlow(Rating.this,reviewInfo);
                    flow.addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void result) {

                        }
                    });
                }
                else {
                    Toast.makeText(Rating.this, "Error", Toast.LENGTH_SHORT).show();
                }
            }
        });*/

        /*ratingBar = findViewById(R.id.ratingBar);
        contentEditText = findViewById(R.id.contentEditText);
        submitButton = findViewById(R.id.submitButton);
        cancelButton = findViewById(R.id.cancelButton);
        //cardView = findViewById(R.id.cardView);

        // Submit button click listener
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve rating and feedback text
                float rating = ratingBar.getRating();
                String feedback = contentEditText.getText().toString();

                // Display a toast with the rating and feedback
                Toast.makeText(Rating.this,
                        "Rating: " + rating + ", Feedback: " + feedback,
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Cancel button click listener
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Close the activity
                finish();
            }
        });*/

        feedbackRef = FirebaseDatabase.getInstance().getReference().child("feedback");

        ratingBar = findViewById(R.id.ratingBar);
        contentEditText = findViewById(R.id.contentEditText);
        submitButton = findViewById(R.id.submitButton);
        cancelButton = findViewById(R.id.cancelButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float rating = ratingBar.getRating();
                String feedback = contentEditText.getText().toString();
                FeedbackData feedbackData = new FeedbackData(rating, feedback);
                feedbackRef.push().setValue(feedbackData);
                Toast.makeText(Rating.this, "Feedback submitted successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}

class FeedbackData {
    private float rating;
    private String feedback;

    public FeedbackData() {}

    public FeedbackData(float rating, String feedback) {
        this.rating = rating;
        this.feedback = feedback;
    }

    public float getRating() {
        return rating;
    }

    public String getFeedback() {
        return feedback;
    }
}