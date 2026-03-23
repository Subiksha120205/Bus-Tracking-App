package com.gatewaysolution.ambulance;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;
import java.util.HashMap;

public class DutyAdapter extends BaseAdapter {

    Activity activity;
    ArrayList<HashMap<String,String>> data;

    String UPDATE_URL =
            "https://aksoftwarecoimbatore.xyz/ambulance_new/update_duty_status.php";

    public DutyAdapter(Activity activity, ArrayList<HashMap<String,String>> data){
        this.activity = activity;
        this.data = data;
    }

    @Override
    public int getCount() { return data.size(); }

    @Override
    public Object getItem(int i) { return data.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup parent) {

        if(view == null){
            view = LayoutInflater.from(activity)
                    .inflate(R.layout.duty_item, parent, false);
        }

        TextView tvBus = view.findViewById(R.id.tvBus);
        TextView tvRoute = view.findViewById(R.id.tvRoute);
        TextView tvDate = view.findViewById(R.id.tvDate);
        TextView tvTime = view.findViewById(R.id.tvTime);
        TextView tvStatus = view.findViewById(R.id.tvStatus);

        Button btnAccept = view.findViewById(R.id.btnAccept);
        Button btnReject = view.findViewById(R.id.btnReject);

        HashMap<String,String> map = data.get(i);

        // ✅ Correct keys (must match API response)
        tvBus.setText("Bus: " + map.get("bus_number"));
        tvRoute.setText("Route: " + map.get("route_name"));
        tvDate.setText("Date: " + map.get("duty_date"));
        tvTime.setText(map.get("start_time") + " - " + map.get("end_time"));
        tvStatus.setText("Status: " + map.get("status"));

        String dutyId = map.get("duty_id");
        String currentStatus = map.get("status");

        // Hide buttons if already updated
        if(currentStatus.equalsIgnoreCase("Accepted") ||
                currentStatus.equalsIgnoreCase("Rejected")){
            btnAccept.setVisibility(View.GONE);
            btnReject.setVisibility(View.GONE);
        } else {
            btnAccept.setVisibility(View.VISIBLE);
            btnReject.setVisibility(View.VISIBLE);
        }

        btnAccept.setOnClickListener(v ->
                updateStatus(dutyId, "Accepted", i));

        btnReject.setOnClickListener(v ->
                updateStatus(dutyId, "Rejected", i));

        return view;
    }

    private void updateStatus(String dutyId, String status, int position){

        StringRequest request = new StringRequest(
                Request.Method.POST,
                UPDATE_URL,
                response -> {

                    if(response.trim().equals("success")){

                        // ✅ Update local list
                        data.get(position).put("status", status);
                        notifyDataSetChanged();

                        Toast.makeText(activity,
                                "Duty " + status,
                                Toast.LENGTH_SHORT).show();

                    } else {
                        Toast.makeText(activity,
                                "Update Failed",
                                Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(activity,
                        "Network Error",
                        Toast.LENGTH_SHORT).show()
        ){
            @Override
            protected java.util.Map<String, String> getParams() {
                java.util.Map<String,String> params = new java.util.HashMap<>();

                // ✅ Must match PHP
                params.put("assignment_id", dutyId);
                params.put("status", status);

                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(activity);
        queue.add(request);
    }
}