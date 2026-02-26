package com.taobao.agoo.control;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.client.ClientManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.concurrent.ConcurrentMap;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class AgooBindCache {
    private static final int BINDED = 2;
    private static final int BINDING = 1;
    public static final String SP_AGOO_BIND_FILE_NAME = "AGOO_BIND";
    private static final String SP_BIND_KEY = "bind_status";
    private static final String TAG = "AgooBindCache";
    private static final int UNBINDED = 4;
    private static final int UNBINDING = 3;
    private long agooLastFlushTime;
    private ConcurrentMap<String, Integer> mAgooBindStatus = new ConcurrentHashMap();
    private String mAgooBindedAlias;
    private Context mContext;

    public AgooBindCache(Context context) {
        if (context == null) {
            throw new RuntimeException("Context is null!!");
        }
        this.mContext = context.getApplicationContext();
    }

    private void restoreAgooClients() throws JSONException {
        try {
            String string = this.mContext.getSharedPreferences("AGOO_BIND", 0).getString(SP_BIND_KEY, null);
            if (TextUtils.isEmpty(string)) {
                ALog.m46599w(TAG, "restoreAgooClients packs null return", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.agooLastFlushTime = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.agooLastFlushTime;
            if (jCurrentTimeMillis >= 86400000 + j11) {
                ALog.m46596i(TAG, "restoreAgooClients expired", "agooLastFlushTime", Long.valueOf(j11));
                this.agooLastFlushTime = 0L;
                return;
            }
            for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                this.mAgooBindStatus.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
            }
            ALog.m46596i(TAG, "restoreAgooClients", "mAgooBindStatus", this.mAgooBindStatus);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public boolean isAgooAliasBinded(String str) {
        String str2 = this.mAgooBindedAlias;
        return str2 != null && str2.equals(str);
    }

    public boolean isAgooRegistered(String str) throws JSONException {
        if (this.mAgooBindStatus.isEmpty()) {
            restoreAgooClients();
        }
        Integer num = this.mAgooBindStatus.get(str);
        ALog.m46596i(TAG, "isAgooRegistered", Constants.KEY_PACKAGE_NAME, str, "appStatus", num, "agooBindStatus", this.mAgooBindStatus);
        return (UtilityImpl.utdidChanged(Config.PREFERENCES, this.mContext) || num == null || num.intValue() != 2) ? false : true;
    }

    public void onAgooAliasBind(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAgooBindedAlias = str;
    }

    public void onAgooAliasUnBind() {
        this.mAgooBindedAlias = null;
    }

    public void onAgooRegister(String str) throws JSONException {
        Integer num = this.mAgooBindStatus.get(str);
        if (num == null || num.intValue() != 2) {
            this.mAgooBindStatus.put(str, 2);
            ClientManager.saveClients(this.mContext, "AGOO_BIND", this.agooLastFlushTime, this.mAgooBindStatus);
        }
    }
}
