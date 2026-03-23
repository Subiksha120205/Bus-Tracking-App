package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ViewBus extends AppCompatActivity {
    ListView listView;
    ArrayList<String> routeList = new ArrayList<>();
    ArrayList<String> routeIdList = new ArrayList<>();

    String URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_available_routes.php";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_bus);
        listView = findViewById(R.id.listView);

        loadRoutes();


        listView.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(this, ViewStops.class);
            intent.putExtra("route_id", routeIdList.get(position));
            startActivity(intent);
        });
    }

    private void loadRoutes(){

        StringRequest request = new StringRequest(Request.Method.GET, URL,
                response -> {
                    try{
                        JSONArray array = new JSONArray(response);

                        routeList.clear();
                        routeIdList.clear();

                        for(int i=0;i<array.length();i++){

                            JSONObject obj = array.getJSONObject(i);

                            routeList.add(
                                    obj.getString("route_name")
                                            + "\nFrom: " + obj.getString("source")
                                            + " To: " + obj.getString("destination")
                            );

                            routeIdList.add(obj.getString("route_id"));
                        }

                        ArrayAdapter<String> adapter =
                                new ArrayAdapter<>(this,
                                        android.R.layout.simple_list_item_1,
                                        routeList);

                        listView.setAdapter(adapter);

                    }catch (Exception e){
                        e.printStackTrace();
                    }
                },
                error -> {}
        );

        Volley.newRequestQueue(this).add(request);
    }
    public void goback(View view) {
        onBackPressed();
    }
}