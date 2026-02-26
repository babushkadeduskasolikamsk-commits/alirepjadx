package com.taobao.accs.p119ut.statistics;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class ReceiveMsgStat implements UTInterface {
    private static final String TAG = "ReceiveMessage";
    public String dataId;
    public String dataLen;
    public String deviceId;
    public String messageType;
    public String receiveDate;
    public String serviceId;
    public String toBzDate;
    public String userId;
    private final String PAGE_NAME = "receiveMessage";
    public boolean repeat = false;
    private boolean isCommitted = false;

    @Override // com.taobao.accs.p119ut.statistics.UTInterface
    public void commitUT() {
        String strValueOf;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        String str = null;
        try {
            String str2 = this.deviceId;
            try {
                strValueOf = String.valueOf(Constants.SDK_VERSION_CODE);
            } catch (Throwable th2) {
                th = th2;
                strValueOf = null;
            }
            try {
                map.put("device_id", this.deviceId);
                map.put("data_id", this.dataId);
                map.put("receive_date", this.receiveDate);
                map.put("to_bz_date", this.toBzDate);
                map.put("service_id", this.serviceId);
                map.put("data_length", this.dataLen);
                map.put("msg_type", this.messageType);
                map.put("repeat", this.repeat ? "y" : "n");
                map.put(InsAccessToken.USER_ID, this.userId);
                UTMini.getInstance().commitEvent(66001, "receiveMessage", str2, (Object) null, strValueOf, map);
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                ALog.m46593d(TAG, UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
            }
        } catch (Throwable th4) {
            th = th4;
            strValueOf = null;
        }
    }
}
