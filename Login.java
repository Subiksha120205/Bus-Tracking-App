package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Login extends AppCompatActivity {
    String Roll,types;
    EditText email, pwd;
    Button loginBtn;
    TextView utyepe,sign_up;
    sessionManager sessionManager;
    Bundle extras;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        email = findViewById(R.id.login_email);
        pwd = findViewById(R.id.login_password);
        sign_up = findViewById(R.id.sign_up);
        utyepe = findViewById(R.id.utyepe);
        sessionManager=new sessionManager(getApplicationContext());
        loginBtn = findViewById(R.id.login_btnlogin);
        extras = getIntent().getExtras();
        if (extras != null) {
            Roll=extras.getString("user");
            if(Roll.equalsIgnoreCase("USER")){
                utyepe.setText("User  Login");
                sign_up.setVisibility(View.VISIBLE);
            }
            else if(Roll.equalsIgnoreCase("admin")){
                utyepe.setText("Admin Login");
                sign_up.setVisibility(View.GONE);

            }
            else if(Roll.equalsIgnoreCase("driver")){
                utyepe.setText("Driver Login");
                sign_up.setVisibility(View.GONE);

            }
        }
        sign_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), UserRegister.class);
                startActivity(intent);

            }
        });
        loginBtn.setOnClickListener(view -> {
            String emailInput = email.getText().toString();
            String pwdInput = pwd.getText().toString();
            if(Roll.equalsIgnoreCase("admin")){
                utyepe.setText("Admin Login");
                if(emailInput.equals("admin") && pwdInput.equals("admin")) {


                    Toast.makeText(getApplicationContext(), "Admin Login success",Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Login.this, AdminHome.class);
                     startActivity(intent);
                    finish();

                }
                else {
                    email.setText("");
                    pwd.setText("");
                    Toast.makeText(getApplicationContext(), "Username or Password is Incorrect",Toast.LENGTH_SHORT).show();

                }

            }
            else  if(Roll.equalsIgnoreCase("driver")) {

                String url = "https://aksoftwarecoimbatore.xyz/ambulance_new/driver_login.php";
                StringRequest request = new StringRequest(
                        Request.Method.POST,
                        url,
                        response -> {

                            try {

                                JSONObject obj = new JSONObject(response);

                                if(obj.getString("status").equals("success")){

                                    String driverId = obj.getString("driver_id");
                                    String name = obj.getString("name");

                                    Toast.makeText(this,"Welcome "+name,Toast.LENGTH_SHORT).show();

                                    // Save session
                                    SharedPreferences sp = getSharedPreferences("DriverSession", MODE_PRIVATE);
                                    SharedPreferences.Editor editor = sp.edit();
                                    editor.putString("driver_id", driverId);
                                    editor.putString("name", name);
                                    editor.apply();

                                    // Go to Dashboard
                                    startActivity(new Intent(this, DriverHome.class));
                                    finish();

                                }else{
                                    Toast.makeText(this,"Invalid Login",Toast.LENGTH_SHORT).show();
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        },
                        error -> Toast.makeText(this,error.toString(),Toast.LENGTH_LONG).show()
                ){

                    @Override
                    protected Map<String, String> getParams(){

                        Map<String,String> params = new HashMap<>();
                        params.put("phone", emailInput);
                        params.put("password", pwdInput);
                        return params;
                    }
                };

                Volley.newRequestQueue(this).add(request);

            }
            else  if(Roll.equalsIgnoreCase("user")) {
                String URL =  "https://aksoftwarecoimbatore.xyz/ambulance_new/user_login2.php";
                String username = email.getText().toString().trim();
                String password = pwd.getText().toString().trim();
                StringRequest request = new StringRequest(
                        Request.Method.POST,
                        URL,

                        response -> {
                            try {
                                JSONObject obj = new JSONObject(response);

                                if(obj.getString("status").equals("success")){

                                    int userId = obj.getInt("user_id");
                                    String name = obj.getString("name");

                                    // Save session
                                    SharedPreferences sp =
                                            getSharedPreferences("UserSession",
                                                    MODE_PRIVATE);

                                    SharedPreferences.Editor editor = sp.edit();
                                    editor.putInt("user_id", userId);
                                    editor.putString("name", name);
                                    editor.apply();

                                    Toast.makeText(this,
                                            "Login Successful",
                                            Toast.LENGTH_SHORT).show();

                                    startActivity(new Intent(
                                            this,
                                            UserHome.class
                                    ));

                                    finish();

                                }else{
                                    Toast.makeText(this,
                                            "Invalid Login",
                                            Toast.LENGTH_SHORT).show();
                                }

                            } catch (Exception e){
                                e.printStackTrace();
                            }
                        },

                        error -> Toast.makeText(this,
                                "Server Error",
                                Toast.LENGTH_SHORT).show()
                ){
                    @Override
                    protected Map<String,String> getParams(){
                        Map<String,String> map = new HashMap<>();
                        map.put("username", username);
                        map.put("password", password);
                        return map;
                    }
                };

                RequestQueue queue = Volley.newRequestQueue(this);
                queue.add(request);
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(Login.this, SelectUser.class);
        startActivity(intent);
        finish();
    }
}