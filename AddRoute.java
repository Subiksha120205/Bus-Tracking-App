package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import java.util.HashMap;
import java.util.Map;

public class AddRoute extends AppCompatActivity {
    EditText etRouteName, etSource, etDestination;
    Button btnSubmit;
    ImageView imgViewFilter;
    String URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/add_route.php";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_route);
        etRouteName = findViewById(R.id.etRouteName);
        etSource = findViewById(R.id.etSource);
        etDestination = findViewById(R.id.etDestination);
        btnSubmit = findViewById(R.id.btnSubmit);
        imgViewFilter = findViewById(R.id.imgViewFilter);
        imgViewFilter.setOnClickListener(v -> onBackPressed());
        btnSubmit.setOnClickListener(v -> addRoute());
    }
    private void addRoute() {

        String routeName = etRouteName.getText().toString().trim();
        String source = etSource.getText().toString().trim();
        String destination = etDestination.getText().toString().trim();

        if(routeName.isEmpty() || source.isEmpty() || destination.isEmpty()) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(
                Request.Method.POST,
                URL,
                response -> {

                    Toast.makeText(AddRoute.this,
                            "Route Added Successfully",
                            Toast.LENGTH_SHORT).show();

                    etRouteName.setText("");
                    etSource.setText("");
                    etDestination.setText("");
                },
                error -> Toast.makeText(AddRoute.this,
                        "Error: " + error.getMessage(),
                        Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("route_name", routeName);
                params.put("source", source);
                params.put("destination", destination);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
    public void goback(View view) {
        onBackPressed();
    }
}