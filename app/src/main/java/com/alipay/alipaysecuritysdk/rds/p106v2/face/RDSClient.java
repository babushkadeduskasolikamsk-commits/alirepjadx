package com.alipay.alipaysecuritysdk.rds.p106v2.face;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.alipaysecuritysdk.rds.p106v2.p107a.C8269a;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8278c;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8279d;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8280e;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8282g;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8283h;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8285j;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.C8286k;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8275e;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8276f;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RDSClient {
    private static final String RDS_VERSION = "1";
    private static final String RDS_ZIP_VERSION = "2";
    private static Context context = null;
    private static boolean debug = false;
    private C8269a manager;

    public static synchronized void enableLog() {
        debug = true;
    }

    public static Context getContext() {
        return context;
    }

    public static void init(final Context context2) {
        if (context2 == null) {
            return;
        }
        isDebug();
        C8268f.m31135a().m31137b(new Runnable() { // from class: com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JNIBridge.getNativeProp(context2, "AD104", "");
                    JNIBridge.getNativeProp(context2, "AD107", "");
                } catch (Throwable th2) {
                    C8256b.m31039a("SEC_SDK-rds", th2);
                }
            }
        });
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setContext(Context context2) {
        context = context2;
    }

    public synchronized void onControlClick(String str, String str2) {
        C8269a c8269a = this.manager;
        if (c8269a != null) {
            c8269a.f25418f.m31171a(str, str2);
        } else {
            C8256b.m31040b("SEC_SDK-rds", "onControlClick manager is null");
        }
    }

    public synchronized void onGetFocus(String str, String str2) {
        C8269a c8269a = this.manager;
        if (c8269a != null) {
            c8269a.m31138a(str, str2, true);
        } else {
            C8256b.m31040b("SEC_SDK-rds", "onGetFocus manager is null");
        }
    }

    public synchronized void onKeyDown(String str, String str2, String str3) {
        C8269a c8269a = this.manager;
        if (c8269a != null) {
            c8269a.f25418f.m31172a(str, str2, str3);
        } else {
            C8256b.m31040b("SEC_SDK-rds", "onKeyDown manager is null");
        }
    }

    public synchronized void onLostFocus(String str, String str2) {
        C8269a c8269a = this.manager;
        if (c8269a != null) {
            c8269a.m31138a(str, str2, false);
        } else {
            C8256b.m31040b("SEC_SDK-rds", "onLostFocus manager is null");
        }
    }

    public synchronized boolean onPage(Context context2, Map<String, String> map, boolean z11) {
        APSecuritySdk.TokenResult tokenResult;
        if (context2 == null) {
            return false;
        }
        setContext(context2);
        String str = "";
        String str2 = "";
        try {
            tokenResult = APSecuritySdk.getInstance(context2).getTokenResult();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-rds", th2);
        }
        if (tokenResult == null) {
            String str3 = str;
            String str4 = str2;
            String str5 = map.get(DictionaryKeys.V2_UMID);
            String str6 = map.get("utdid");
            String str7 = map.get("tid");
            String str8 = map.get(DictionaryKeys.V2_APPVER);
            String str9 = map.get(DictionaryKeys.V2_USER);
            String str10 = map.get(DictionaryKeys.V2_APPNAME);
            String str11 = map.get("appkey");
            String str12 = map.get(DictionaryKeys.V2_PACKAGENAME);
            String str13 = map.get(DictionaryKeys.V2_PAGENAME);
            String str14 = map.get(DictionaryKeys.V2_REFPAGENAME);
            C8269a c8269a = new C8269a(context2, str3, str5, str6, str7, str4, str8, str9, str10, str11, str12, z11);
            this.manager = c8269a;
            C8285j c8285j = c8269a.f25418f;
            c8285j.f25471c.incrementAndGet();
            C8275e c8275e = new C8275e(str13, "1", c8285j.f25472d.incrementAndGet());
            c8275e.m31153a(str14);
            c8285j.f25473e.m31150a(c8275e);
            c8285j.f25474f = c8275e;
            return true;
        }
        str = tokenResult.apdid;
        str2 = tokenResult.apdidToken;
        String str32 = str;
        String str42 = str2;
        String str52 = map.get(DictionaryKeys.V2_UMID);
        String str62 = map.get("utdid");
        String str72 = map.get("tid");
        String str82 = map.get(DictionaryKeys.V2_APPVER);
        String str92 = map.get(DictionaryKeys.V2_USER);
        String str102 = map.get(DictionaryKeys.V2_APPNAME);
        String str112 = map.get("appkey");
        String str122 = map.get(DictionaryKeys.V2_PACKAGENAME);
        String str132 = map.get(DictionaryKeys.V2_PAGENAME);
        String str142 = map.get(DictionaryKeys.V2_REFPAGENAME);
        C8269a c8269a2 = new C8269a(context2, str32, str52, str62, str72, str42, str82, str92, str102, str112, str122, z11);
        this.manager = c8269a2;
        C8285j c8285j2 = c8269a2.f25418f;
        c8285j2.f25471c.incrementAndGet();
        C8275e c8275e2 = new C8275e(str132, "1", c8285j2.f25472d.incrementAndGet());
        c8275e2.m31153a(str142);
        c8285j2.f25473e.m31150a(c8275e2);
        c8285j2.f25474f = c8275e2;
        return true;
    }

    public synchronized String onPageEnd(Context context2, String str) {
        return onPageEndAndZip(context2, str, false);
    }

    public synchronized String onPageEndAndZip(Context context2, String str) {
        return onPageEndAndZip(context2, str, true);
    }

    public synchronized void onTouchScreen(String str, String str2, double d11, double d12) {
        C8269a c8269a = this.manager;
        if (c8269a == null) {
            C8256b.m31040b("SEC_SDK-rds", "onTouchScreen manager is null");
            return;
        }
        C8285j c8285j = c8269a.f25418f;
        String strM31169b = C8285j.m31169b(str, str2);
        c8285j.f25471c.incrementAndGet();
        AbstractC8277b abstractC8277b = c8285j.f25474f;
        if (abstractC8277b != null) {
            if (abstractC8277b instanceof C8276f) {
                c8285j.f25473e.m31151a("", false, d11);
                return;
            }
            C8276f c8276f = new C8276f(str, str2, strM31169b, c8285j.f25472d.incrementAndGet());
            c8276f.m31156b(d11);
            c8285j.f25473e.m31150a(c8276f);
            c8285j.f25474f = c8276f;
        }
    }

    private String onPageEndAndZip(Context context2, String str, boolean z11) throws JSONException {
        String str2;
        C8269a c8269a = this.manager;
        if (c8269a == null) {
            C8256b.m31040b("SEC_SDK-rds", "onPageEndAndZip manager is null");
            return null;
        }
        c8269a.f25419g.f25477b.put(DictionaryKeys.V2_USER, str);
        C8285j c8285j = this.manager.f25418f;
        Integer numValueOf = Integer.valueOf(c8285j.f25471c.get());
        if (c8285j.f25474f != null) {
            c8285j.f25470b.put("num", String.valueOf(numValueOf));
            c8285j.f25474f = null;
        }
        if (getContext() == null) {
            return null;
        }
        C8269a c8269a2 = this.manager;
        C8278c c8278c = c8269a2.f25413a;
        C8280e c8280e = c8269a2.f25415c;
        C8279d c8279d = c8269a2.f25414b;
        C8286k c8286k = c8269a2.f25419g;
        C8283h c8283h = c8269a2.f25417e;
        C8285j c8285j2 = c8269a2.f25418f;
        C8282g c8282g = c8269a2.f25416d;
        c8278c.f25443b = c8283h;
        c8278c.f25444c.put("sensor", c8283h);
        c8286k.f25478c = c8285j2;
        c8286k.f25477b.put("ua", c8285j2);
        c8282g.f25453c = c8278c;
        c8282g.f25454d = c8280e;
        c8282g.f25455e = c8279d;
        c8282g.f25456f = c8286k;
        c8282g.f25452b.put("dev", c8278c);
        c8282g.f25452b.put("loc", c8282g.f25454d);
        c8282g.f25452b.put("env", c8282g.f25455e);
        c8282g.f25452b.put("usr", c8282g.f25456f);
        String string = c8282g.mo31140a().toString();
        String str3 = z11 ? "2" : "1";
        try {
            str2 = new String(JNIBridge.zipAndEncryptData(getContext(), string), Constants.ENCODING);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-rds", th2);
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", str3);
            jSONObject.put("data", str2);
            jSONObject.toString();
            return jSONObject.toString();
        } catch (JSONException e11) {
            C8256b.m31039a("SEC_SDK-rds", e11);
            return "";
        }
    }

    public synchronized void onLostFocus(String str, String str2, boolean z11) {
        C8269a c8269a = this.manager;
        if (c8269a != null) {
            c8269a.m31138a(str, str2, z11);
        } else {
            C8256b.m31040b("SEC_SDK-rds", "onLostFocus manager is null");
        }
    }
}
