package com.taobao.agoo;

import android.content.Intent;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.BaseNotifyClickActivity;

/* loaded from: classes5.dex */
public class DefaultXiaomiMsgParseImpl implements BaseNotifyClickActivity.INotifyListener {
    private static final String TAG = "DefaultXiaomiMsgParseImpl";

    @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
    public String getMsgSource() {
        return "xiaomi";
    }

    @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
    public String parseMsgFromIntent(Intent intent) {
        try {
            String str = (String) Class.forName("com.xiaomi.mipush.sdk.PushMessageHelper").getField("KEY_MESSAGE").get(null);
            if (intent.getSerializableExtra(str) == null) {
                return null;
            }
            Class<?> cls = Class.forName("com.xiaomi.mipush.sdk.MiPushMessage");
            return (String) cls.getMethod("getContent", null).invoke(cls.cast(intent.getSerializableExtra(str)), null);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "parseMsgFromIntent", th2, new Object[0]);
            return null;
        }
    }
}
