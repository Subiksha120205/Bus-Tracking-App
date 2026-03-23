package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class UserRegister extends AppCompatActivity {

    EditText etsname, etPhoneNum, etaddress,
            etEmailId, etpassword;

    Button btnSubmit;

    String URL =
            "https://aksoftwarecoimbatore.xyz/ambulance_new/user_register.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_register);

        etsname = findViewById(R.id.etsname);
        etPhoneNum = findViewById(R.id.etPhoneNum);
        etaddress = findViewById(R.id.etaddress);
        etEmailId = findViewById(R.id.etEmailId);
        etpassword = findViewById(R.id.etpassword);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> registerUser());
    }

    // 🔹 Register User
    private void registerUser() {

        String name = etsname.getText().toString().trim();
        String phone = etPhoneNum.getText().toString().trim();
        String address = etaddress.getText().toString().trim();
        String username = etEmailId.getText().toString().trim();
        String password = etpassword.getText().toString().trim();

        if(name.isEmpty() || phone.isEmpty()
                || address.isEmpty()
                || username.isEmpty()
                || password.isEmpty()){

            Toast.makeText(this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request =
                new StringRequest(
                        Request.Method.POST,
                        URL,

                        response -> {

                            if(response.equals("success")){

                                Toast.makeText(
                                        this,
                                        "Registration Successful",
                                        Toast.LENGTH_LONG
                                ).show();

                                startActivity(
                                        new Intent(
                                                this,
                                                Login.class
                                        )
                                );
                                finish();

                            } else if(response.equals("exists")){

                                Toast.makeText(
                                        this,
                                        "Username already exists",
                                        Toast.LENGTH_LONG
                                ).show();

                            } else {

                                Toast.makeText(
                                        this,
                                        "Registration Failed",
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        },

                        error -> Toast.makeText(
                                this,
                                "Server Error",
                                Toast.LENGTH_SHORT
                        ).show()
                ){

                    @Override
                    protected Map<String, String> getParams(){

                        Map<String,String> params =
                                new HashMap<>();

                        params.put("name", name);
                        params.put("phone", phone);
                        params.put("address", address);
                        params.put("username", username);
                        params.put("password", password);

                        return params;
                    }
                };

        RequestQueue queue =
                Volley.newRequestQueue(this);
        queue.add(request);
    }

    // 🔹 Back button
    public void goback(View view) {
        onBackPressed();
    }
}