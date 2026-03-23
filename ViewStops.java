package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ViewStops extends AppCompatActivity {
    ListView listView;
    ArrayList<String> stopList = new ArrayList<>();
    Button btnLocation;
    String URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_route_stops.php?route_id=";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_stops);
        listView = findViewById(R.id.listView);
        btnLocation = findViewById(R.id.btnLocation);

        String routeId = getIntent().getStringExtra("route_id");

        loadStops(routeId);
        btnLocation.setOnClickListener(v -> {

            Intent intent = new Intent(ViewStops.this, BusLocation.class);
            intent.putExtra("route_id",routeId);
            startActivity(intent);

        });
    }
    private void loadStops(String routeId){

        StringRequest request = new StringRequest(Request.Method.GET, URL+routeId,
                response -> {
                    try{
                        JSONArray array = new JSONArray(response);
                        stopList.clear();

                        for(int i=0;i<array.length();i++){

                            JSONObject obj = array.getJSONObject(i);

                            stopList.add(
                                    obj.getString("stop_name")
                                            + " - " +
                                            obj.getString("arrival_time")
                            );
                        }

                        ArrayAdapter<String> adapter =
                                new ArrayAdapter<>(this,
                                        android.R.layout.simple_list_item_1,
                                        stopList);

                        listView.setAdapter(adapter);

                    }catch (Exception e){}
                },
                error -> {}
        );

        Volley.newRequestQueue(this).add(request);
    }
    public void goback(View view) {
        onBackPressed();
    }
}