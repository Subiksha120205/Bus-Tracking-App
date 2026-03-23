package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class DriverRegister extends AppCompatActivity {

    private static final String TAG = "DriverRegister";

    ProgressDialog dialog;
    EditText etName, etPhone, etPassword;
    Switch switchStatus;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_register);

        etName = findViewById(R.id.etsname);
        etPhone = findViewById(R.id.etPhoneNum);
        etPassword = findViewById(R.id.etpassword);
        switchStatus = findViewById(R.id.switchStatus);
        btnSubmit = findViewById(R.id.btnSubmit);

        dialog = new ProgressDialog(this);
        dialog.setMessage("Please wait...");
        dialog.setCancelable(false);

        btnSubmit.setOnClickListener(v -> registerDriver());
    }

    private void registerDriver() {

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        String status = switchStatus.isChecked()
                ? "available"
                : "not_available";

        if(name.isEmpty() || phone.isEmpty() || password.isEmpty()){
            Toast.makeText(this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        dialog.show();

        String url =
                "https://aksoftwarecoimbatore.xyz/ambulance_new/add_driver.php";

        StringRequest request = new StringRequest(
                Request.Method.POST,
                url,

                response -> {
                    dialog.dismiss();

                    Log.d(TAG, "Server Response: " + response);

                    Toast.makeText(this,
                            response,
                            Toast.LENGTH_LONG).show();
                },

                error -> {
                    dialog.dismiss();

                    Log.e(TAG, "Volley Error: ", error);

                    Toast.makeText(this,
                            "Error: " + error.toString(),
                            Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("phone", phone);
                params.put("password", password);
                params.put("status", status);

                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    public void goback(View view) {
        onBackPressed();
    }
}