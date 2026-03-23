package com.gatewaysolution.ambulance;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;


public class ApiClient {

public static final String SERVER_URL = "https://aksoftwarecoimbatore.xyz/ambulance_new/";
    private static Retrofit retrofit = null;
    public static Retrofit getClient() {
        OkHttpClient httpClient = new OkHttpClient.Builder()
                .protocols(Util.immutableList(Protocol.HTTP_1_1))
                .build();
        Gson gson = new GsonBuilder()
                .setLenient()
                .create();
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(SERVER_URL)
                    .client(httpClient)

                    .addConverterFactory(GsonConverterFactory.create(gson))
                    .addCallAdapterFactory(RxJava2CallAdapterFactory.create())

                    .build();
        }
        return retrofit;
    }
}