package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class ViewDutyActivity extends AppCompatActivity {

    ListView listView;

    ArrayList<HashMap<String,String>> dutyList = new ArrayList<>();

    String URL =
            "https://aksoftwarecoimbatore.xyz/ambulance_new/get_driver_duties.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_duty);

        listView = findViewById(R.id.listView);

        loadDuties();
    }

    // 🔹 Load duties from server
    private void loadDuties() {

        SharedPreferences sp =
                getSharedPreferences("DriverSession", MODE_PRIVATE);

        String driverId = sp.getString("driver_id", "0");

        if(driverId.equals("0")){
            Toast.makeText(this,"Driver not logged in",Toast.LENGTH_SHORT).show();
            return;
        }

        String finalURL = URL + "?driver_id=" + driverId;

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                finalURL,
                null,
                response -> {
                    dutyList.clear();

                    try {
                        for(int i = 0; i < response.length(); i++){

                            JSONObject obj = response.getJSONObject(i);

                            HashMap<String,String> map = new HashMap<>();

                            map.put("duty_id", obj.getString("duty_id"));
                            map.put("bus_number", obj.getString("bus_number"));
                            map.put("route_name", obj.getString("route_name"));
                            map.put("duty_date", obj.getString("duty_date"));
                            map.put("start_time", obj.getString("start_time"));
                            map.put("end_time", obj.getString("end_time"));
                            map.put("status", obj.getString("status"));

                            dutyList.add(map);
                        }

                        DutyAdapter adapter =
                                new DutyAdapter(ViewDutyActivity.this, dutyList);

                        listView.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(
                        this,
                        "Error loading duties",
                        Toast.LENGTH_SHORT
                ).show()
        );

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
    // 🔹 Back button
    public void goback(View view) {
        onBackPressed();
    }
}