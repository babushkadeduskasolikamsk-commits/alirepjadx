package com.taobao.accs.utl;

import android.content.SharedPreferences;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;

/* loaded from: classes5.dex */
public class LoadSoFailUtil {
    public static final int MAX_FAIL_TIMES = 3;
    private static final String TAG = "LoadSoFailUtil";

    public static boolean enableSoFailCheck() {
        return true;
    }

    public static int getSoFailTimes() {
        int i11;
        try {
            if (!enableSoFailCheck()) {
                return 0;
            }
            i11 = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0).getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0);
            try {
                ALog.m46596i(TAG, "getSoFailTimes", "times", Integer.valueOf(i11));
                return i11;
            } catch (Throwable th2) {
                th = th2;
                ALog.m46594e(TAG, "getSoFailTimes", th, new Object[0]);
                return i11;
            }
        } catch (Throwable th3) {
            th = th3;
            i11 = 0;
        }
    }

    public static void loadSoFail() {
        try {
            SharedPreferences sharedPreferences = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0);
            int i11 = sharedPreferences.getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0) + 1;
            if (i11 > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(Constants.SP_KEY_LOAD_SO_TIMES, i11);
                editorEdit.commit();
            }
            ALog.m46595e(TAG, "loadSoFail", "times", Integer.valueOf(i11));
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "loadSoFail", th2, new Object[0]);
        }
    }

    public static void loadSoSuccess() {
        try {
            int soFailTimes = getSoFailTimes();
            if (soFailTimes > 0) {
                SharedPreferences.Editor editorEdit = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
                ALog.m46596i(TAG, "loadSoSuccess", "fail times", Integer.valueOf(soFailTimes));
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "loadSoSuccess", th2, new Object[0]);
        }
    }
}
