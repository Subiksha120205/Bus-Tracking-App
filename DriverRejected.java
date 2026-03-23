package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class DriverRejected extends AppCompatActivity {

    LinearLayout container;
    ProgressDialog dialog;

    String URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_rejected_duties.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_rejected);

        container = findViewById(R.id.one);

        dialog = new ProgressDialog(this);
        dialog.setMessage("Loading...");
        dialog.setCancelable(false);

        loadRejectedDuties();
    }

    private void loadRejectedDuties() {

        dialog.show();

        StringRequest request = new StringRequest(Request.Method.GET, URL,
                response -> {
                    dialog.dismiss();
                    try {

                        JSONArray array = new JSONArray(response);

                        container.removeAllViews();

                        if (array.length() == 0) {
                            TextView tv = new TextView(this);
                            tv.setText("No Rejected Duties Found");
                            tv.setTextSize(16);
                            tv.setTextColor(Color.BLACK);
                            container.addView(tv);
                            return;
                        }

                        for (int i = 0; i < array.length(); i++) {

                            JSONObject obj = array.getJSONObject(i);

                            String driver = obj.getString("driver_name");
                            String route = obj.getString("route_name");
                            String date = obj.getString("duty_date");
                            String start = obj.getString("start_time");
                            String end = obj.getString("end_time");

                            addDutyCard(driver, route, date, start, end);
                        }

                    } catch (Exception e) {
                        Toast.makeText(this, "Parsing Error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Server Error", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }

    private void addDutyCard(String driver, String route, String date, String start, String end) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(30, 30, 30, 30);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 30);
        card.setLayoutParams(params);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setCornerRadius(25);
        card.setBackground(bg);

        TextView tvDriver = new TextView(this);
        tvDriver.setText("Driver : " + driver);
        tvDriver.setTextSize(16);
        tvDriver.setTextColor(Color.BLACK);

        TextView tvRoute = new TextView(this);
        tvRoute.setText("Route : " + route);
        tvRoute.setTextSize(15);

        TextView tvDate = new TextView(this);
        tvDate.setText("Date : " + date);

        TextView tvTime = new TextView(this);
        tvTime.setText("Time : " + start + " - " + end);

        TextView tvStatus = new TextView(this);
        tvStatus.setText("Status : Rejected");
        tvStatus.setTextColor(Color.RED);
        tvStatus.setTextSize(14);

        card.addView(tvDriver);
        card.addView(tvRoute);
        card.addView(tvDate);
        card.addView(tvTime);
        card.addView(tvStatus);

        container.addView(card);
    }

    public void goback(View v) {
        finish();
    }
}