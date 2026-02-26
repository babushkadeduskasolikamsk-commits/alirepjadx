package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.apdid.p094d.C8230a;
import com.alipay.alipaysecuritysdk.apdid.p096f.C8238b;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class DeviceTokenClient {
    private static DeviceTokenClient mInstance;
    private Context mContext;
    private boolean mInited = false;

    public interface InitResultListener {
        void onResult(String str, int i11);
    }

    private DeviceTokenClient(Context context) {
        this.mContext = null;
        if (context == null) {
            throw new IllegalArgumentException("DeviceTokenClient initialization error: mContext is null.");
        }
        this.mContext = context;
    }

    private void baseInitToken(final String str, String str2, final boolean z11, final InitResultListener initResultListener) {
        C8256b.m31037a("SEC_SDK-apdid", "start init sec token -> DeviceTokenClient");
        C8222a.m30938b();
        if (C8267e.m31132c(str)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 2);
                return;
            }
            return;
        }
        if (C8267e.m31132c(str2)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 3);
                return;
            }
            return;
        }
        this.mInited = true;
        String strM30970a = C8238b.m30970a(this.mContext);
        final HashMap map = new HashMap(8);
        map.put("utdid", strM30970a);
        map.put("tid", "");
        map.put("userId", "");
        map.put("appName", str);
        map.put("appKeyClient", str2);
        map.put("appchannel", "openapi");
        map.put("rpcVersion", "");
        C8268f.m31135a().m31136a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.DeviceTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int iM30954a = new C8230a(DeviceTokenClient.this.mContext).m30954a(map, z11);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (iM30954a == 0) {
                        initResultListener.onResult(C8230a.m30953a(DeviceTokenClient.this.mContext, str), 0);
                    } else {
                        initResultListener2.onResult("", iM30954a);
                    }
                }
                C8256b.m31037a("SEC_SDK-apdid", "callback finished, return code:" + iM30954a);
            }
        });
    }

    public static DeviceTokenClient getInstance(Context context) {
        if (mInstance == null) {
            synchronized (DeviceTokenClient.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new DeviceTokenClient(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public String getApdidToken(String str, String str2) {
        String strM30953a = C8230a.m30953a(this.mContext, str);
        if (!C8267e.m31132c(strM30953a) && this.mInited) {
            return strM30953a;
        }
        C8256b.m31037a("SEC_SDK-apdid", "token in cache is null, recall init");
        try {
            initToken(str, str2, null);
            return strM30953a;
        } catch (Exception e11) {
            C8256b.m31038a("SEC_SDK-apdid", "recall init error", e11);
            return strM30953a;
        }
    }

    public void initToken(String str, String str2, InitResultListener initResultListener) {
        baseInitToken(str, str2, false, initResultListener);
    }

    public void setConfiguration(Configuration configuration) {
        C8256b.m31037a("SEC_SDK-apdid", "set local: " + configuration.locale + ", env:" + configuration.envMode);
        C8222a.m30937a(configuration);
    }

    public void updateToken(String str, String str2, InitResultListener initResultListener) {
        baseInitToken(str, str2, true, initResultListener);
    }

    public void setConfiguration(Configuration.Locale locale, int i11) {
        C8256b.m31037a("SEC_SDK-apdid", "set local: " + locale + ", env:" + i11);
        C8222a.m30937a(Configuration.getConfiguration(locale, i11));
    }
}
