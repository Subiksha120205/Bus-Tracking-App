package com.gatewaysolution.ambulance;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class AddBus extends AppCompatActivity {

    EditText etscode, etdesg;
    Switch switch1;
    Button btnSubmit;

    String URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/add_bus.php";
  ImageView imgViewFilter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_bus);

        etscode = findViewById(R.id.etscode);
        etdesg = findViewById(R.id.etdesg);
        switch1 = findViewById(R.id.switch1);
        btnSubmit = findViewById(R.id.btnSubmit);
        imgViewFilter = findViewById(R.id.imgViewFilter);
        imgViewFilter.setOnClickListener(v -> onBackPressed());
        btnSubmit.setOnClickListener(v -> addBus());

    }

    private void addBus() {

        String busNumber = etscode.getText().toString().trim();
        String zone = etdesg.getText().toString().trim();
        String status = switch1.isChecked() ? "active" : "inactive";

        if(busNumber.isEmpty() || zone.isEmpty()) {
            Toast.makeText(this, "Enter all details", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(
                Request.Method.POST,
                URL,
                response -> {

                    Toast.makeText(AddBus.this,
                            "Bus Added Successfully",
                            Toast.LENGTH_SHORT).show();

                    etscode.setText("");
                    etdesg.setText("");
                    switch1.setChecked(false);

                },
                error -> Toast.makeText(AddBus.this,
                        "Error: " + error.getMessage(),
                        Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("bus_number", busNumber);
                params.put("zone", zone);
                params.put("status", status);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}