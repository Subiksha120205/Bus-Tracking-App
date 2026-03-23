package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import com.google.firebase.FirebaseException;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        // 🔥 Get FCM Token
        try{
            FirebaseMessaging.getInstance().getToken()
                    .addOnCompleteListener(task -> {
                        if (!task.isSuccessful()) {
                            Log.d("FCM_TOKEN", "Token Failed");
                            Toast.makeText(getApplicationContext(), "Token Failed",Toast.LENGTH_SHORT).show();

                            return;
                        }
                        String token = task.getResult();
                        Log.d("FCM_TOKEN", token);
                        Toast.makeText(getApplicationContext(), token,Toast.LENGTH_SHORT).show();

                    });

        }catch (Exception fb){
            Log.e("FCM",fb.getMessage().toString());

        }

        // Splash delay 4 seconds
        new Handler(Looper.getMainLooper()).postDelayed(this::checkPermissions, 4000);
    }

    private void checkPermissions() {

        List<String> permissionList = new ArrayList<>();

        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            permissionList.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            permissionList.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        }

        if (Build.VERSION.SDK_INT >= 33 &&
                ContextCompat.checkSelfPermission(this,
                        Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            permissionList.add(Manifest.permission.POST_NOTIFICATIONS);
        }

        if (!permissionList.isEmpty()) {
            ActivityCompat.requestPermissions(this,
                    permissionList.toArray(new String[0]),
                    PERMISSION_REQUEST_CODE);
        } else {
            goToNextPage();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        goToNextPage();
    }

    private void goToNextPage() {
        startActivity(new Intent(MainActivity.this, SelectUser.class));
        finish();
    }
}