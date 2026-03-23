package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

public class RaiseComplaint extends AppCompatActivity {

    ImageView imageView;
    Bitmap bitmap;

    EditText comp;
    Button btnCapture, btnSave;

    String user_id ; // get from login session

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_raise_complaint);

        imageView = findViewById(R.id.imageView);
        comp = findViewById(R.id.comp);

        btnCapture = findViewById(R.id.btnCapture);
        btnSave = findViewById(R.id.btnSave);
        SharedPreferences sp = getSharedPreferences("DriverSession", MODE_PRIVATE);
        user_id=sp.getString("user_id", "user");
        checkCameraPermission();

        btnCapture.setOnClickListener(v -> {

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, 1);

        });

        btnSave.setOnClickListener(v -> {

            uploadComplaint();

        });

    }

    // Camera permission
    private void checkCameraPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, 100);
        }

    }

    // Capture result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {

            bitmap = (Bitmap) data.getExtras().get("data");
            imageView.setImageBitmap(bitmap);

        }
    }

    // Convert image to Base64
    private String imageToString(Bitmap bitmap) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);

        byte[] imageBytes = baos.toByteArray();

        return Base64.encodeToString(imageBytes, Base64.DEFAULT);
    }

    // Upload complaint
    private void uploadComplaint() {

        String url = "https://aksoftwarecoimbatore.xyz/ambulance_new/add_complaint.php";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {

                    Toast.makeText(this, "Complaint Submitted", Toast.LENGTH_SHORT).show();

                },
                error -> {

                    Toast.makeText(this, "Error : " + error.toString(), Toast.LENGTH_SHORT).show();

                }) {

            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("user_id", user_id);
                params.put("message", comp.getText().toString());
                params.put("image", imageToString(bitmap));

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