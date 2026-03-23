package com.gatewaysolution.ambulance;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class StatusifInserted implements Serializable
{

    @SerializedName("result")
    @Expose
   Result result;


    /**
     * No args constructor for use in serialization
     *
     */
    public StatusifInserted() {
    }

    /**
     *
     * @param result
     */
    public StatusifInserted(Result result) {
        super();
        this.result = result;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

}

