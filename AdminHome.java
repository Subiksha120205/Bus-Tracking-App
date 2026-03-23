package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

public class AdminHome extends AppCompatActivity {
    RelativeLayout tvStaff_enrolments,tvAdd_Stop,tvAdd_Bus,tvAdd_Route,tvAssign_Duty,tvTrack_Buses,tvView_Complaints,tvRejected;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);
        tvStaff_enrolments= findViewById(R.id.tvStaff_enrolments);
        tvAdd_Bus= findViewById(R.id.tvAdd_Bus);
        tvAdd_Route= findViewById(R.id.tvAdd_Route);
        tvAssign_Duty= findViewById(R.id.tvAssign_Duty);
        tvRejected= findViewById(R.id.tvRejected);
        tvAdd_Stop= findViewById(R.id.tvAdd_Stop);
        tvTrack_Buses= findViewById(R.id.tvTrack_Buses);
        tvView_Complaints= findViewById(R.id.tvView_Complaints);
        tvStaff_enrolments.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), DriverRegister.class);
            startActivity(intent);

        }); tvAdd_Route.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AddRoute.class);
            startActivity(intent);

        }); tvAdd_Stop.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AddStop.class);
            startActivity(intent);

        }); tvAdd_Bus.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AddBus.class);
            startActivity(intent);

        });tvAssign_Duty.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AssignDuty.class);
            startActivity(intent);

        });tvRejected.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), DriverRejected.class);
            startActivity(intent);

        });tvView_Complaints.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AdminViewComplaints.class);
            startActivity(intent);

        });
    }

    public void goback(View view) {
        Intent intent = new Intent(AdminHome.this, SelectUser.class);
         startActivity(intent);
         finish();
    }
}