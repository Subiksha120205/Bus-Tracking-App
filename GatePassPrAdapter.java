package com.gatewaysolution.ambulance;

import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class GatePassPrAdapter extends RecyclerView.Adapter<GatePassPrAdapter.MyViewHolder>{
    private Context context;
    private List<alist> gatePassList;

    public GatePassPrAdapter(Context context, List<alist> gatePassList) {
        this.context = context;
        this.gatePassList = gatePassList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.alist, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        alist gatePass = gatePassList.get(position);

        holder.sname.setText("Name: " + gatePass.getSname());
        holder.regno.setText( "Ambulance No: " + gatePass.getSource());
        holder.dept.setText( "Vehicle No: " + gatePass.getBusno());
        holder.phone.setText("Mobile No: " + gatePass.getCno());

        String latStr=gatePass.getBlat();
        String lonStr=gatePass.getBlong();
        if (latStr != null && lonStr != null && !latStr.isEmpty() && !lonStr.isEmpty()) {
            try {
                double lat = Double.parseDouble(latStr);
                double lon = Double.parseDouble(lonStr);

                Geocoder geocoder = new Geocoder(holder.itemView.getContext(), Locale.getDefault());
                List<Address> addresses = geocoder.getFromLocation(lat, lon, 1);

                if (addresses != null && !addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    String fullAddress = address.getAddressLine(0);
                    holder.address.setText("Address: " + fullAddress);
                } else {
                    holder.address.setText("Address: Not Found");
                }
            } catch (Exception e) {
                e.printStackTrace();
                holder.address.setText("Address: Error");
            }
        } else {
            holder.address.setText("Address: N/A");
        }
        holder.calluser.setOnClickListener(view -> {
            String phoneNumber = gatePass.getCno();
            if (phoneNumber != null && !phoneNumber.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + phoneNumber));
                view.getContext().startActivity(intent);
            } else {
                Toast.makeText(view.getContext(), "No mobile number", Toast.LENGTH_SHORT).show();
            }

        });
        holder.Mapview.setOnClickListener(view -> {


            if (latStr != null && lonStr != null && !latStr.isEmpty() && !lonStr.isEmpty()) {
                String geoUri = "geo:" + latStr + "," + lonStr + "?q=" + latStr + "," + lonStr + "(Ambulance Location)";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(geoUri));
                intent.setPackage("com.google.android.apps.maps"); // Open with Google Maps
                view.getContext().startActivity(intent);
            } else {
                Toast.makeText(view.getContext(), "Location not available", Toast.LENGTH_SHORT).show();
            }
        });
    }
    @Override
    public int getItemCount() {
        return gatePassList.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView sname, regno,dept, address, phone ;
        CardView materialCard,materialCard2,materialCard3,materialCard4,materialCard5;
        Button calluser,Mapview;
        ImageView qrCodeImage;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            sname = itemView.findViewById(R.id.name);

            regno = itemView.findViewById(R.id.regno);
            dept = itemView.findViewById(R.id.dept);

            phone = itemView.findViewById(R.id.phone);
            address = itemView.findViewById(R.id.desc);

            calluser = itemView.findViewById(R.id.btndelete);
            Mapview = itemView.findViewById(R.id.btnUpdate);
            materialCard = itemView.findViewById(R.id.materialCard);
            materialCard2 = itemView.findViewById(R.id.materialCard2);
            materialCard5= itemView.findViewById(R.id.materialCard5);

        }
    }
}
