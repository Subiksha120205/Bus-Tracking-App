package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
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

public class AssignDuty extends AppCompatActivity {
    Spinner spBus, spDriver, spRoute;
    EditText etStartTime, etEndTime;
    Button btnAssign;

    ProgressDialog dialog;
    String BUS_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_all_buses.php";
    String DRIVER_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_all_drivers.php";
    String ROUTE_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/get_all_routes.php";
    String ASSIGN_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/assign_duty.php";

    ArrayList<String> busList = new ArrayList<>();
    ArrayList<String> busIdList = new ArrayList<>();

    ArrayList<String> driverList = new ArrayList<>();
    ArrayList<String> driverIdList = new ArrayList<>();

    ArrayList<String> routeList = new ArrayList<>();
    ArrayList<String> routeIdList = new ArrayList<>();
    EditText etDate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assign_duty);
        spBus = findViewById(R.id.spBus);
        spDriver = findViewById(R.id.spDriver);
        spRoute = findViewById(R.id.spRoute);
        etStartTime = findViewById(R.id.etStartTime);
        etEndTime = findViewById(R.id.etEndTime);
        btnAssign = findViewById(R.id.btnAssign);
        etDate = findViewById(R.id.etDate);
        dialog = new ProgressDialog(this);
        dialog.setMessage("Loading...");
        etDate.setOnClickListener(v -> showDatePicker());
        loadBuses();
        loadDrivers();
        loadRoutes();
        etStartTime.setOnClickListener(v -> showTimePicker(etStartTime));
        etEndTime.setOnClickListener(v -> showTimePicker(etEndTime));
        btnAssign.setOnClickListener(v -> assignDuty());
    }
    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, day) -> {

                    month = month + 1;
                    String date = year + "-" +
                            String.format("%02d", month) + "-" +
                            String.format("%02d", day);

                    etDate.setText(date);

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }
    private void loadBuses() {

        dialog.show();

        StringRequest request = new StringRequest(Request.Method.GET, BUS_URL,
                response -> {
                    dialog.dismiss();

                    try {
                        JSONArray array = new JSONArray(response);

                        busList.clear();
                        busIdList.clear();

                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);

                            busList.add(obj.getString("bus_number"));
                            busIdList.add(obj.getString("bus_id"));
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_dropdown_item,
                                busList);

                        spBus.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> dialog.dismiss());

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
    // ================= LOAD DRIVERS =================
    private void loadDrivers() {

        StringRequest request = new StringRequest(Request.Method.GET, DRIVER_URL,
                response -> {
                    try {
                        JSONArray array = new JSONArray(response);

                        driverList.clear();
                        driverIdList.clear();

                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);

                            driverList.add(obj.getString("name"));
                            driverIdList.add(obj.getString("driver_id"));
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_dropdown_item,
                                driverList);

                        spDriver.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> {});

        Volley.newRequestQueue(this).add(request);
    }

    // ================= LOAD ROUTES =================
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

    // ================= ASSIGN DUTY =================
    private void assignDuty() {

        String startTime = etStartTime.getText().toString().trim();
        String endTime = etEndTime.getText().toString().trim();

        if(startTime.isEmpty() || endTime.isEmpty()) {
            Toast.makeText(this, "Enter time", Toast.LENGTH_SHORT).show();
            return;
        }
        String dutyDate = etDate.getText().toString().trim();

        if(dutyDate.isEmpty()){
            Toast.makeText(this,"Select Date",Toast.LENGTH_SHORT).show();
            return;
        }

        String busId = busIdList.get(spBus.getSelectedItemPosition());
        String driverId = driverIdList.get(spDriver.getSelectedItemPosition());
        String routeId = routeIdList.get(spRoute.getSelectedItemPosition());

        dialog.setMessage("Assigning...");
        dialog.show();

        StringRequest request = new StringRequest(
                Request.Method.POST,
                ASSIGN_URL,
                response -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Duty Assigned", Toast.LENGTH_LONG).show();
                    finish();
                },
                error -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Error", Toast.LENGTH_LONG).show();
                }) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("bus_id", busId);
                params.put("driver_id", driverId);
                params.put("route_id", routeId);
                params.put("duty_date", dutyDate); // You can add Date Picker
                params.put("start_time", startTime);
                params.put("end_time", endTime);

                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    // Back Button
    public void goback(View v) {
        finish();
    }
}
