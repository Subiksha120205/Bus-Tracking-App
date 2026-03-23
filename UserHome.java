package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserHome extends AppCompatActivity {

RelativeLayout btnViewRoutes,tvView_Complaints;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);
        btnViewRoutes=findViewById(R.id.btnViewRoutes);
        tvView_Complaints=findViewById(R.id.tvView_Complaints);
        btnViewRoutes.setOnClickListener(v ->
                startActivity(new Intent(this, ViewBus.class)));
        tvView_Complaints.setOnClickListener(v ->
                startActivity(new Intent(this, RaiseComplaint.class)));

    }


    public void goback(View view) {
        Intent intent = new Intent(UserHome.this, SelectUser.class);
        startActivity(intent);
        finish();
    }
}