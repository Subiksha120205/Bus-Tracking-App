package com.gatewaysolution.ambulance;

import android.content.Context;
import android.content.SharedPreferences;

public class sessionManager {
    private SharedPreferences preferences;
    private SharedPreferences.Editor editor;

    private static final String KEY_ISLOGIN = "ISLOGIN";
    private static final String KEY_id = "id";
    private static final String KEY_code = "code";//dept
    private static final String KEY_suname = "suname";//name
    private static final String KEY_roll = "roll";
 

    public sessionManager(Context context) {
        preferences = context.getSharedPreferences("AmbShardPref", Context.MODE_PRIVATE);
        editor = preferences.edit();
        editor.apply();
    }

    public boolean getKeyLogin() {
        return preferences.getBoolean(KEY_ISLOGIN, false);
    }

    public void setUserSession(String id, String code, String suname, String roll ) {

        editor.putBoolean(KEY_ISLOGIN, true);
        editor.putString(KEY_id, id);
        editor.putString(KEY_code, code);
        editor.putString(KEY_suname, suname);
        editor.putString(KEY_roll, roll);
      
        editor.commit();

    }

    public String getKEY_id() {

        return preferences.getString(KEY_id, "");
    }

    public String getKEY_code() {

        return preferences.getString(KEY_code, "");
    }

    public String getKEY_suname() {

        return preferences.getString(KEY_suname, "");
    } public String getKEY_roll() {

        return preferences.getString(KEY_roll, "");
    }

    public void setUserSessionLogout() {
        editor.putBoolean(KEY_ISLOGIN, false);
        editor.putString(KEY_id, "");
        editor.putString(KEY_code, "");
        editor.putString(KEY_suname, "");
        editor.putString(KEY_roll, "");

        editor.commit();
    }

}
