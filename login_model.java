package com.gatewaysolution.ambulance;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class login_model {
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("stf_id")
    @Expose
    private String stfId;
    @SerializedName("suname")
    @Expose
    private String suname;
    @SerializedName("scode")
    @Expose
    private String scode;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStfId() {
        return stfId;
    }

    public void setStfId(String stfId) {
        this.stfId = stfId;
    }

    public String getSuname() {
        return suname;
    }

    public void setSuname(String suname) {
        this.suname = suname;
    }

    public String getScode() {
        return scode;
    }

    public void setScode(String scode) {
        this.scode = scode;
    }
}
