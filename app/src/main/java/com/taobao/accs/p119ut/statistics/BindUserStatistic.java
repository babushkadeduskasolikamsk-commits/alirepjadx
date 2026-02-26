package com.taobao.accs.p119ut.statistics;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class BindUserStatistic implements UTInterface {
    private static final String TAG = "accs.BindUserStatistic";
    public String deviceId;
    public String failReason;
    public boolean ret;
    public String time;
    public String userId;
    private final String PAGE_NAME = "BindUser";
    private boolean isCommitted = false;

    private void commit(String str) {
        Throwable th2;
        String strValueOf;
        String str2;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        String str3 = null;
        try {
            str2 = this.deviceId;
            try {
                strValueOf = String.valueOf(Constants.SDK_VERSION_CODE);
            } catch (Throwable th3) {
                th2 = th3;
                strValueOf = null;
            }
        } catch (Throwable th4) {
            th2 = th4;
            strValueOf = null;
        }
        try {
            map.put("device_id", this.deviceId);
            map.put("bind_date", this.time);
            map.put(ANetBridge.RESULT_KEY, this.ret ? "y" : "n");
            map.put("fail_reasons", this.failReason);
            map.put(InsAccessToken.USER_ID, this.userId);
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(TAG, UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map), new Object[0]);
            }
            UTMini.getInstance().commitEvent(66001, str, str2, (Object) null, strValueOf, map);
        } catch (Throwable th5) {
            th2 = th5;
            str3 = str2;
            ALog.m46593d(TAG, UTMini.getCommitInfo(66001, str3, (String) null, strValueOf, map) + " " + th2.toString(), new Object[0]);
        }
    }

    @Override // com.taobao.accs.p119ut.statistics.UTInterface
    public void commitUT() {
        commit("BindUser");
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFailReason(int i11) {
        if (i11 == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i11 == -3) {
            setFailReason("service not available");
            return;
        }
        if (i11 == -2) {
            setFailReason("param error");
            return;
        }
        if (i11 == -1) {
            setFailReason("network fail");
        } else if (i11 != 200) {
            if (i11 != 300) {
                setFailReason(String.valueOf(i11));
            } else {
                setFailReason("app not bind");
            }
        }
    }
}
