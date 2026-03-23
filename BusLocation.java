package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class BusLocation extends AppCompatActivity {
    WebView webView;
    TextView txtDriver;

    String route_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_location);
        webView = findViewById(R.id.webViewMap);


        route_id = getIntent().getStringExtra("route_id");

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());

        loadBusLocation();
    }

    private void loadBusLocation(){

        String url = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_driver_location_by_route.php?route_id="+route_id;

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {

                    try {

                        JSONObject obj = new JSONObject(response);

                        if(obj.getString("status").equals("success")){

                            String lat = obj.getString("latitude");
                            String lng = obj.getString("longitude");
                            String name = obj.getString("driver_name");



                            String mapUrl = "https://maps.google.com/?q="+lat+","+lng;

                            webView.loadUrl(mapUrl);

                        }

                    }catch (Exception e){
                        e.printStackTrace();
                    }

                },
                error -> {

                });

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);

    }

    public void goback(View view) {
        onBackPressed();
    }
}