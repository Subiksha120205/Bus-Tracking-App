package com.gatewaysolution.ambulance;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class ComplaintAdapter extends BaseAdapter {

    Activity context;

    ArrayList<String> message,image,status,reply;

    public ComplaintAdapter(Activity context,ArrayList<String> message,ArrayList<String> image,ArrayList<String> status,ArrayList<String> reply){

        this.context=context;
        this.message=message;
        this.image=image;
        this.status=status;
        this.reply=reply;
    }

    public int getCount(){
        return message.size();
    }

    public Object getItem(int i){
        return i;
    }

    public long getItemId(int i){
        return i;
    }

    public View getView(int i, View view, ViewGroup viewGroup){

        LayoutInflater inflater=context.getLayoutInflater();
        View row=inflater.inflate(R.layout.complaint_item,null);

        TextView txtMessage=row.findViewById(R.id.txtMessage);
        ImageView img=row.findViewById(R.id.imgComplaint);
        TextView txtStatus=row.findViewById(R.id.txtStatus);
        TextView txtReply=row.findViewById(R.id.txtReply);

        txtMessage.setText("Complaint: "+message.get(i));
        txtStatus.setText("Status: "+status.get(i));
        txtReply.setText("Reply: "+reply.get(i));

        String imgUrl="https://aksoftwarecoimbatore.xyz/ambulance_new/uploads/"+image.get(i);

        Picasso.get().load(imgUrl).into(img);

        return row;
    }
}