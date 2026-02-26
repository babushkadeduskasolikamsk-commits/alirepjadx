package com.taobao.accs.client;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ClientManager {
    private static final int BINDED = 2;
    private static final int BINDING = 1;
    private static final String PRE_NAME = "ACCS_BIND";
    private static final String SP_BIND_KEY = "bind_status";
    private static final int UNBINDED = 4;
    private static final int UNBINDING = 3;
    private String SP_BIND_FILE_NAME;
    private long lastFlushTime;
    private Context mContext;
    private ConcurrentMap<String, Integer> mBindStatus = new ConcurrentHashMap();
    private ConcurrentMap<String, Set<String>> mUserBindStatus = new ConcurrentHashMap();
    private String TAG = "ClientManager_";

    public ClientManager(Context context, String str) throws JSONException {
        this.SP_BIND_FILE_NAME = PRE_NAME;
        if (context == null) {
            throw new RuntimeException("Context is null!!");
        }
        this.TAG += str;
        this.mContext = context.getApplicationContext();
        this.SP_BIND_FILE_NAME = PRE_NAME + str;
        restoreClients();
    }

    private void restoreClients() throws JSONException {
        try {
            String string = this.mContext.getSharedPreferences(this.SP_BIND_FILE_NAME, 0).getString(SP_BIND_KEY, null);
            if (TextUtils.isEmpty(string)) {
                ALog.m46599w(this.TAG, "restoreClients break as packages null", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.lastFlushTime = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.lastFlushTime;
            if (jCurrentTimeMillis >= 86400000 + j11) {
                ALog.m46596i(this.TAG, "restoreClients expired", "lastFlushTime", Long.valueOf(j11));
                this.lastFlushTime = 0L;
                return;
            }
            for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                this.mBindStatus.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
            }
            ALog.m46596i(this.TAG, "restoreClients success", "mBindStatus", this.mBindStatus);
        } catch (Exception e11) {
            ALog.m46598w(this.TAG, "restoreClients", e11, new Object[0]);
        }
    }

    public static void saveClients(Context context, String str, long j11, Map<String, Integer> map) throws JSONException {
        try {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            JSONArray jSONArray = new JSONArray();
            if (j11 <= 0 || j11 >= System.currentTimeMillis()) {
                jSONArray.put(System.currentTimeMillis() - (Math.random() * 8.64E7d));
            } else {
                jSONArray.put(j11);
            }
            for (String str2 : strArr) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("p", str2);
                jSONObject.put("s", map.get(str2).intValue());
                jSONArray.put(jSONObject);
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString(SP_BIND_KEY, jSONArray.toString());
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void clearClients() {
        try {
            SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(this.SP_BIND_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public boolean isAppBinded(String str) throws JSONException {
        if (this.mBindStatus.isEmpty()) {
            restoreClients();
        }
        Integer num = this.mBindStatus.get(str);
        ALog.m46596i(this.TAG, "isAppBinded", "appStatus", num, "mBindStatus", this.mBindStatus);
        return num != null && num.intValue() == 2;
    }

    public boolean isAppBinding(String str) {
        Integer num = this.mBindStatus.get(str);
        return num != null && num.intValue() == 1;
    }

    public boolean isAppUnbinded(String str) {
        Integer num = this.mBindStatus.get(str);
        return num != null && num.intValue() == 4;
    }

    public boolean isAppUnbinding(String str) {
        Integer num = this.mBindStatus.get(str);
        return num != null && num.intValue() == 3;
    }

    public boolean isUserBinded(String str, String str2) {
        Set<String> set;
        try {
            if (!TextUtils.isEmpty(str) && (set = this.mUserBindStatus.get(str)) != null) {
                if (set.contains(str2)) {
                    return true;
                }
            }
        } catch (Exception e11) {
            ALog.m46595e(this.TAG, this.TAG + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
        return false;
    }

    public void onAppBind(String str) throws JSONException {
        Integer num = this.mBindStatus.get(str);
        if (num == null || num.intValue() != 2) {
            this.mBindStatus.put(str, 2);
            saveClients(this.mContext, this.SP_BIND_FILE_NAME, this.lastFlushTime, this.mBindStatus);
        }
    }

    public void onAppBinding(String str) throws JSONException {
        Integer num = this.mBindStatus.get(str);
        if (num == null || num.intValue() != 1) {
            this.mBindStatus.put(str, 1);
            saveClients(this.mContext, this.SP_BIND_FILE_NAME, this.lastFlushTime, this.mBindStatus);
        }
    }

    public void onAppUnbind(String str) throws JSONException {
        Integer num = this.mBindStatus.get(str);
        if (num == null || num.intValue() != 4) {
            this.mBindStatus.put(str, 4);
            saveClients(this.mContext, this.SP_BIND_FILE_NAME, this.lastFlushTime, this.mBindStatus);
        }
    }

    public void onAppUnbinding(String str) throws JSONException {
        Integer num = this.mBindStatus.get(str);
        if (num == null || num.intValue() != 3) {
            this.mBindStatus.put(str, 3);
            saveClients(this.mContext, this.SP_BIND_FILE_NAME, this.lastFlushTime, this.mBindStatus);
        }
    }

    public void onUserBind(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Set<String> hashSet = this.mUserBindStatus.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
                hashSet.add(str2);
                this.mUserBindStatus.put(str, hashSet);
            }
        } catch (Exception e11) {
            ALog.m46595e(this.TAG, this.TAG + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
    }

    public void onUserUnBind(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mUserBindStatus.remove(str);
        } catch (Exception e11) {
            ALog.m46595e(this.TAG, this.TAG + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
    }
}
