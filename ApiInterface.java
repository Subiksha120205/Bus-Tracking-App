package com.gatewaysolution.ambulance;



import java.util.List;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiInterface {

    @GET("anon_list.php")
    Call<List<alist>> getanonmecement( );
    @GET("dlogin.php")
    Call<login_model> login_driver(@Query("uname") String uname ,@Query("pass") String pass);

    @GET("insert_driver.php")
    Call<StatusifInserted> insert_driver(@Query("sname") String sname, @Query("source") String source, @Query("cno") String cno, @Query("busno") String busno, @Query("des") String des, @Query("email") String email, @Query("pass") String pas);

    @GET("update_loction.php")
    Call<StatusifInserted> update_loction(@Query("name") String name, @Query("plat") String plat, @Query("plang") String plang );

}
