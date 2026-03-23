package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AddStop extends AppCompatActivity {
    Spinner spRoute;
    String ROUTE_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_all_routes.php";
    String ADD_STOP_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/add_bus_stop.php";
    ArrayList<String> routeList = new ArrayList<>();
    ArrayList<String> routeIdList = new ArrayList<>();

    EditText etStartTime, etEndTime,etArrival;
    Button btnAddStop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_stop);
        spRoute = findViewById(R.id.spRoute);
        btnAddStop = findViewById(R.id.btnAddStop);
        etStartTime = findViewById(R.id.etStartTime);
        etEndTime = findViewById(R.id.etEndTime);
        etArrival = findViewById(R.id.etArrival);
        loadRoutes();
        etStartTime.setOnClickListener(v -> showTimePicker(etStartTime));
        etEndTime.setOnClickListener(v -> showTimePicker(etEndTime));
        btnAddStop.setOnClickListener(v -> addStop());

    }

    private void addStop() {
        String stopName = etArrival.getText().toString().trim();
        String arrivalTime = etStartTime.getText().toString().trim();
        String departureTime = etEndTime.getText().toString().trim();

        if(stopName.isEmpty() || arrivalTime.isEmpty() || departureTime.isEmpty()){
            Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
            return;
        }

        String routeId = routeIdList.get(spRoute.getSelectedItemPosition());

        StringRequest request = new StringRequest(
                Request.Method.POST,
                ADD_STOP_URL,
                response -> {
                    try {
                        JSONObject obj = new JSONObject(response);
                        Toast.makeText(this,
                                obj.getString("message"),
                                Toast.LENGTH_SHORT).show();

                        if(obj.getString("status").equals("success")){
                            etArrival.setText("");
                            etStartTime.setText("");
                            etEndTime.setText("");
                        }

                    } catch (Exception e){
                        Toast.makeText(this,"Parsing Error",Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this,"Server Error",Toast.LENGTH_SHORT).show()
        ){

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("route_id", routeId);
                params.put("stop_name", stopName);
                params.put("arrival_time", arrivalTime);
                params.put("departure_time", departureTime);

                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    private void loadRoutes() {

        StringRequest request = new StringRequest(Request.Method.GET, ROUTE_URL,
                response -> {
                    try {
                        JSONArray array = new JSONArray(response);

                        routeList.clear();
                        routeIdList.clear();

                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);

                            routeList.add(obj.getString("route_name"));
                            routeIdList.add(obj.getString("route_id"));
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_dropdown_item,
                                routeList);

                        spRoute.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> {});

        Volley.newRequestQueue(this).add(request);
    }
    private void showTimePicker(EditText editText) {

        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, selectedHour, selectedMinute) -> {

                    // After selecting hour & minute, open seconds dialog
                    showSecondPicker(editText, selectedHour, selectedMinute);

                }, hour, minute, true);

        timePickerDialog.show();
    }
    private void showSecondPicker(EditText editText, int hour, int minute) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Seconds");

        final NumberPicker secondPicker = new NumberPicker(this);
        secondPicker.setMinValue(0);
        secondPicker.setMaxValue(59);
        secondPicker.setWrapSelectorWheel(true);

        builder.setView(secondPicker);

        builder.setPositiveButton("OK", (dialog, which) -> {

            int second = secondPicker.getValue();

            // ✅ 24 hour HH:MM:SS format
            String time = String.format(Locale.getDefault(),
                    "%02d:%02d:%02d",
                    hour, minute, second);

            editText.setText(time);
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    public void goback(View view) {
        onBackPressed();
    }
}