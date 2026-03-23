package com.gatewaysolution.ambulance;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class alist {
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("sname")
    @Expose
    private String sname;
    @SerializedName("source")
    @Expose
    private String source;
    @SerializedName("busno")
    @Expose
    private String busno;
    @SerializedName("cno")
    @Expose
    private String cno;
    @SerializedName("des")
    @Expose
    private String des;
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("pass")
    @Expose
    private String pass;
    @SerializedName("blat")
    @Expose
    private String blat;
    @SerializedName("blong")
    @Expose
    private String blong;
    @SerializedName("insert_date")
    @Expose
    private String insertDate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getBusno() {
        return busno;
    }

    public void setBusno(String busno) {
        this.busno = busno;
    }

    public String getCno() {
        return cno;
    }

    public void setCno(String cno) {
        this.cno = cno;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getBlat() {
        return blat;
    }

    public void setBlat(String blat) {
        this.blat = blat;
    }

    public String getBlong() {
        return blong;
    }

    public void setBlong(String blong) {
        this.blong = blong;
    }

    public String getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(String insertDate) {
        this.insertDate = insertDate;
    }
}
