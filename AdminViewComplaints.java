package com.gatewaysolution.ambulance;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;

public class AdminViewComplaints extends AppCompatActivity {
    ListView listComplaints;

    ArrayList<String> messageList = new ArrayList<>();
    ArrayList<String> imageList = new ArrayList<>();
    ArrayList<String> statusList = new ArrayList<>();
    ArrayList<String> replyList = new ArrayList<>();

    String url="https://aksoftwarecoimbatore.xyz/ambulance_new/get_complaints.php";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_view_complaints);
        listComplaints=findViewById(R.id.listView);

        loadComplaints();
    }

    private void loadComplaints() {
        JsonArrayRequest request=new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {

                    try {

                        for(int i=0;i<response.length();i++){

                            messageList.add(response.getJSONObject(i).getString("message"));
                            imageList.add(response.getJSONObject(i).getString("image"));
                            statusList.add(response.getJSONObject(i).getString("status"));
                            replyList.add(response.getJSONObject(i).getString("admin_reply"));

                        }

                        ComplaintAdapter adapter=new ComplaintAdapter(this,messageList,imageList,statusList,replyList);
                        listComplaints.setAdapter(adapter);

                    }catch(Exception e){
                        e.printStackTrace();
                    }

                },
                error -> {

                });

        RequestQueue queue= Volley.newRequestQueue(this);
        queue.add(request);
    }

    public void goback(View view) {
        finish();
    }
}