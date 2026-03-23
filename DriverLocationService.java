package com.gatewaysolution.ambulance;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.*;

import android.content.SharedPreferences;
import android.content.Context;

import java.util.HashMap;
import java.util.Map;

public class DriverLocationService extends Service {

    FusedLocationProviderClient fusedClient;
    LocationCallback locationCallback;

    String SERVER_URL =
            "https://aksoftwarecoimbatore.xyz/ambulance_new/update_location.php";

    @Override
    public void onCreate() {
        super.onCreate();

        fusedClient =
                LocationServices.getFusedLocationProviderClient(this);

        startLocationUpdates();
    }

    @SuppressLint("MissingPermission")
    private void startLocationUpdates() {

        LocationRequest request =
                LocationRequest.create()
                        .setInterval(5000)        // 5 sec
                        .setFastestInterval(3000)
                        .setPriority(
                                Priority.PRIORITY_HIGH_ACCURACY
                        );

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(
                    @NonNull LocationResult result) {

                if (result == null) return;

                double lat =
                        result.getLastLocation().getLatitude();

                double lng =
                        result.getLastLocation().getLongitude();

                sendLocationToServer(lat, lng);
            }
        };

        fusedClient.requestLocationUpdates(
                request,
                locationCallback,
                null
        );
    }

    private void sendLocationToServer(double lat, double lng) {

        SharedPreferences sp =
                getSharedPreferences("DriverSession", MODE_PRIVATE);

        String driverId = sp.getString("driver_id", "driver_id");
        StringRequest request =
                new StringRequest(Request.Method.POST, SERVER_URL,
                        response -> Log.d("GPS", "Location Sent"),
                        error -> Log.e("GPS", "Error sending location")
                ) {

                    protected Map<String, String> getParams() {

                        Map<String, String> params = new HashMap<>();

                        params.put("driver_id",
                                String.valueOf(driverId));
                        params.put("latitude",
                                String.valueOf(lat));
                        params.put("longitude",
                                String.valueOf(lng));

                        return params;
                    }
                };

        RequestQueue queue =
                Volley.newRequestQueue(this);

        queue.add(request);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        fusedClient.removeLocationUpdates(locationCallback);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}