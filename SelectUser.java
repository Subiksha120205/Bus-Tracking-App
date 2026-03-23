package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class SelectUser extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_user);
    }

    public void gotoadmin(View view) {
        Intent intent = new Intent(getApplicationContext(), Login.class);
        intent.putExtra("user","admin");
        startActivity(intent);
        finish();
    }

    public void gotoDriver(View view) {
        Intent intent = new Intent(getApplicationContext(), Login.class);
        intent.putExtra("user","driver");
        startActivity(intent);
        finish();
    }

    public void gotoUser(View view) {
        Intent intent = new Intent(getApplicationContext(), Login.class);
        intent.putExtra("user","user");
        startActivity(intent);
        finish();
    }
}