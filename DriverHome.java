package com.gatewaysolution.ambulance;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.gson.Gson;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DriverHome extends AppCompatActivity {
    TextView tvWelcome;
    RelativeLayout btnViewDuty, btnStartDuty, btnStopDuty, btnLogout;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_home);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnViewDuty = findViewById(R.id.btnViewDuty);
        btnStartDuty = findViewById(R.id.btnStartDuty);
        btnStopDuty = findViewById(R.id.btnStopDuty);
        SharedPreferences sp = getSharedPreferences("DriverSession", MODE_PRIVATE);
        String name = sp.getString("name", "Driver");
        String driverId = sp.getString("driver_id", "driver_id");
        tvWelcome.setText("Welcome " + name+"("+driverId+")");

Log.e("driverId",""+driverId);
        btnViewDuty.setOnClickListener(v -> {
            startActivity(new Intent(this, ViewDutyActivity.class));
        });

        // Start Duty
        btnStartDuty.setOnClickListener(v -> {

            startService(new Intent(
                    this,
                    DriverLocationService.class
            ));

            Toast.makeText(this,
                    "Duty Started — GPS Sharing ON",
                    Toast.LENGTH_SHORT).show();
        });
        // Stop Duty
        btnStopDuty.setOnClickListener(v -> {

            stopService(new Intent(
                    this,
                    DriverLocationService.class
            ));

            Toast.makeText(this,
                    "Duty Completed — GPS OFF",
                    Toast.LENGTH_SHORT).show();
        });
    }




    public void goback(View view) {
        SharedPreferences.Editor editor = sp.edit();
        editor.clear();
        editor.apply();

        startActivity(new Intent(this, SelectUser.class));
        finish();
    }
}
