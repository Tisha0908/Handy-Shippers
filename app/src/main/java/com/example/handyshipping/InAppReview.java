package com.example.handyshipping;

import android.app.Activity;

import androidx.constraintlayout.core.motion.utils.Utils;

import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.android.play.core.tasks.Task;

public class InAppReview {
    public void askUserForReview(Activity activity){
        ReviewManager reviewManager= ReviewManagerFactory.create(activity);
        Task<ReviewInfo> request= reviewManager.requestReviewFlow();
        request.addOnCompleteListener(task -> {

            try {
                if(task.isSuccessful()){
                    ReviewInfo reviewInfo=task.getResult();
                    Task<Void> reviewflow=reviewManager.launchReviewFlow(activity,reviewInfo);
                    reviewflow.addOnCompleteListener(task1 -> {
                        Utils.log("TEST","Successful");

                    }).addOnFailureListener(error1 -> Utils.log("TEST","Failure"+error1.getMessage()));
                }
                else {
                    String reviewError=((ReviewException)task.getException()).getMessage();
                    Utils.log("TEST","Failure"+reviewError);

                }
            }
            catch (Exception e){
                Utils.log("TEST","Failure"+e.getMessage());

            }

        }).addOnFailureListener(error -> Utils.log("TEST","Failure"+error.getMessage()));
    }
}
