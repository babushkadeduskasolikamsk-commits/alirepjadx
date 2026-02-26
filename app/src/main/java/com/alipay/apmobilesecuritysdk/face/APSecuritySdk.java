package com.alipay.apmobilesecuritysdk.face;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.apdid.p094d.C8230a;
import com.alipay.alipaysecuritysdk.apdid.p096f.C8238b;
import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {
    public static final String KEY_ENCODE_UMID = "encodeUmid";
    public static final String KEY_TID = "tid";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_UTDID = "utdid";

    @SuppressLint({"StaticFieldLeak"})
    private static APSecuritySdk mInstance;
    private Context mContext;
    private boolean mInited = false;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("APSecuritySdk initialization error: mContext is null.");
        }
        this.mContext = context;
    }

    private void baseInitToken(Map<String, String> map, final boolean z11, final InitResultListener initResultListener) {
        C8256b.m31037a("SEC_SDK-apdid", "start init sec token -> APSecuritySdk");
        C8222a.m30938b();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mInited = true;
        String strM31124a = C8265c.m31124a(map, "tid");
        String strM31124a2 = C8265c.m31124a(map, "utdid");
        String strM31124a3 = C8265c.m31124a(map, "userId");
        String strM31124a4 = C8265c.m31124a(map, KEY_ENCODE_UMID);
        if (C8267e.m31132c(strM31124a2)) {
            strM31124a2 = C8238b.m30970a(this.mContext);
        }
        final HashMap map2 = new HashMap(8);
        map2.put("utdid", strM31124a2);
        map2.put("tid", strM31124a);
        map2.put("userId", strM31124a3);
        map2.put("appName", "");
        map2.put("appKeyClient", "");
        map2.put("appchannel", "");
        map2.put("rpcVersion", "");
        map2.put(KEY_ENCODE_UMID, strM31124a4);
        C8268f.m31135a().m31136a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                int iM30954a = new C8230a(APSecuritySdk.this.mContext).m30954a(map2, z11);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
                C8256b.m31037a("SEC_SDK-apdid", "callback finished, return code:" + iM30954a);
                C8255a.m31033a("client_init", "callback_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
        C8256b.m31037a("SEC_SDK-apdid", "initToken finished, waiting for callback.");
        C8255a.m31033a("client_init", "ent_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static APSecuritySdk getInstance(Context context) {
        if (mInstance == null) {
            synchronized (APSecuritySdk.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new APSecuritySdk(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public String getApdidToken() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM30953a = C8230a.m30953a(this.mContext, "");
        if (C8267e.m31132c(strM30953a) || !this.mInited) {
            C8256b.m31037a("SEC_SDK-apdid", "token in cache is null, recall init");
            try {
                initToken(null, null);
            } catch (Exception e11) {
                C8256b.m31038a("SEC_SDK-apdid", "recall init error", e11);
            }
        }
        C8256b.m31037a("SEC_SDK-apdid", "apdidToken:  " + strM30953a);
        C8255a.m31033a("client_token", "string_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return strM30953a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:4:0x000a, B:6:0x002a, B:8:0x0032, B:19:0x0051, B:21:0x0059, B:22:0x0061, B:24:0x0069, B:13:0x003d, B:15:0x0045, B:18:0x004a), top: B:35:0x000a, outer: #2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:4:0x000a, B:6:0x002a, B:8:0x0032, B:19:0x0051, B:21:0x0059, B:22:0x0061, B:24:0x0069, B:13:0x003d, B:15:0x0045, B:18:0x004a), top: B:35:0x000a, outer: #2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:27:0x0077, B:26:0x0072, B:4:0x000a, B:6:0x002a, B:8:0x0032, B:19:0x0051, B:21:0x0059, B:22:0x0061, B:24:0x0069, B:13:0x003d, B:15:0x0045, B:18:0x004a), top: B:37:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.alipay.apmobilesecuritysdk.face.APSecuritySdk.TokenResult getTokenResult() {
        /*
            r7 = this;
            monitor-enter(r7)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ldd
            com.alipay.apmobilesecuritysdk.face.APSecuritySdk$TokenResult r2 = new com.alipay.apmobilesecuritysdk.face.APSecuritySdk$TokenResult     // Catch: java.lang.Throwable -> Ldd
            r2.<init>()     // Catch: java.lang.Throwable -> Ldd
            android.content.Context r3 = r7.mContext     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = ""
            java.lang.String r3 = com.alipay.alipaysecuritysdk.apdid.p094d.C8230a.m30953a(r3, r4)     // Catch: java.lang.Throwable -> L3b
            r2.apdidToken = r3     // Catch: java.lang.Throwable -> L3b
            android.content.Context r3 = r7.mContext     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = com.alipay.alipaysecuritysdk.apdid.p093c.C8228b.m30950a(r3)     // Catch: java.lang.Throwable -> L3b
            r2.clientKey = r3     // Catch: java.lang.Throwable -> L3b
            android.content.Context r3 = r7.mContext     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = com.alipay.alipaysecuritysdk.apdid.p094d.C8230a.m30952a(r3)     // Catch: java.lang.Throwable -> L3b
            r2.apdid = r3     // Catch: java.lang.Throwable -> L3b
            boolean r3 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r3)     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L3d
            java.lang.String r3 = r2.apdidToken     // Catch: java.lang.Throwable -> L3b
            boolean r3 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r3)     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L3d
            java.lang.String r3 = r2.clientKey     // Catch: java.lang.Throwable -> L3b
            boolean r3 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r3)     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L51
            goto L3d
        L3b:
            r3 = move-exception
            goto L72
        L3d:
            java.lang.String r3 = "SEC_SDK-apdid"
            java.lang.String r4 = "token in cache is null, recall init"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31037a(r3, r4)     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            r7.initToken(r3, r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L49
            goto L51
        L49:
            r3 = move-exception
            java.lang.String r4 = "SEC_SDK-apdid"
            java.lang.String r5 = "recall init error"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31038a(r4, r5, r3)     // Catch: java.lang.Throwable -> L3b
        L51:
            java.lang.String r3 = r2.apdid     // Catch: java.lang.Throwable -> L3b
            boolean r3 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r3)     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L61
            android.content.Context r3 = r7.mContext     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = com.alipay.alipaysecuritysdk.apdid.p097g.C8244d.m30995f(r3)     // Catch: java.lang.Throwable -> L3b
            r2.apdid = r3     // Catch: java.lang.Throwable -> L3b
        L61:
            com.alipay.apmobilesecuritysdk.face.Configuration r3 = com.alipay.alipaysecuritysdk.apdid.p091a.C8222a.m30936a()     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r3.needUmid     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L77
            android.content.Context r3 = r7.mContext     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = com.alipay.alipaysecuritysdk.apdid.p096f.C8237a.m30966a(r3)     // Catch: java.lang.Throwable -> L3b
            r2.umidToken = r3     // Catch: java.lang.Throwable -> L3b
            goto L77
        L72:
            java.lang.String r4 = "SEC_SDK-apdid"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r4, r3)     // Catch: java.lang.Throwable -> Ldd
        L77:
            java.lang.String r3 = "SEC_SDK-apdid"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = "apdidToken:  "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = r2.apdidToken     // Catch: java.lang.Throwable -> Ldd
            r4.append(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Ldd
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31037a(r3, r4)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r3 = "SEC_SDK-apdid"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = "apdid:       "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = r2.apdid     // Catch: java.lang.Throwable -> Ldd
            r4.append(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Ldd
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31037a(r3, r4)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r3 = "SEC_SDK-apdid"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = "clientKey:   "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = r2.clientKey     // Catch: java.lang.Throwable -> Ldd
            r4.append(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Ldd
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31037a(r3, r4)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r3 = "SEC_SDK-apdid"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = "umidToken:   "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r5 = r2.umidToken     // Catch: java.lang.Throwable -> Ldd
            r4.append(r5)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Ldd
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31037a(r3, r4)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r3 = "client_token"
            java.lang.String r4 = "object_time"
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ldd
            long r5 = r5 - r0
            java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> Ldd
            com.alipay.alipaysecuritysdk.common.p103c.C8255a.m31033a(r3, r4, r0)     // Catch: java.lang.Throwable -> Ldd
            monitor-exit(r7)
            return r2
        Ldd:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Ldd
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.getTokenResult():com.alipay.apmobilesecuritysdk.face.APSecuritySdk$TokenResult");
    }

    public void initToken(Map<String, String> map, InitResultListener initResultListener) {
        baseInitToken(map, false, initResultListener);
    }

    public void setConfiguration(Configuration configuration) {
        C8256b.m31037a("SEC_SDK-apdid", "set local: " + configuration.locale + ", gateway:" + configuration.gateway + ", env:" + configuration.envMode);
        C8222a.m30937a(configuration);
    }

    public void updateToken(Map<String, String> map, InitResultListener initResultListener) {
        baseInitToken(map, true, initResultListener);
    }

    public void setConfiguration(Configuration.Locale locale, int i11) {
        C8256b.m31037a("SEC_SDK-apdid", "set local: " + locale + ", env:" + i11);
        C8222a.m30937a(Configuration.getConfiguration(locale, i11));
    }
}
