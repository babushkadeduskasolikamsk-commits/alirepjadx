package com.alipay.alipaysecuritysdk.apdid.p094d;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.apdid.p093c.C8227a;
import com.alipay.alipaysecuritysdk.apdid.p093c.C8229c;
import com.alipay.alipaysecuritysdk.apdid.p095e.C8236e;
import com.alipay.alipaysecuritysdk.apdid.p096f.C8237a;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8239a;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8243c;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8244d;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8245e;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8240a;
import com.alipay.alipaysecuritysdk.apdid.rpc.C8248b;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a.C8250b;
import com.alipay.alipaysecuritysdk.common.collector.C8258b;
import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.d.a */
/* loaded from: classes.dex */
public final class C8230a {

    /* renamed from: a */
    private Context f25343a;

    public C8230a(Context context) {
        this.f25343a = context;
    }

    /* renamed from: a */
    public static String m30953a(Context context, String str) {
        try {
            String strM30998a = C8245e.m30998a(str);
            if (!C8267e.m31132c(strM30998a)) {
                return strM30998a;
            }
            String strM30977a = C8243c.m30977a(context, str);
            if (C8267e.m31132c(strM30977a)) {
                return "";
            }
            C8245e.m31001a(str, strM30977a);
            return strM30977a;
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-apdid", th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m30952a(Context context) {
        try {
            String strM31003b = C8245e.m31003b();
            if (!C8267e.m31132c(strM31003b)) {
                return strM31003b;
            }
            C8240a c8240aM30975c = C8239a.m30975c(context);
            if (c8240aM30975c != null) {
                C8245e.m31000a(c8240aM30975c);
                String str = c8240aM30975c.f25349a;
                return C8267e.m31133d(str) ? str : "";
            }
            return "";
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-apdid", th2);
            return "";
        }
    }

    /* renamed from: a */
    public final synchronized int m30954a(Map<String, String> map, boolean z11) {
        boolean z12;
        int i11;
        try {
            try {
                String strM30987b = C8244d.m30987b(this.f25343a);
                String str = C8222a.m30936a().gateway;
                if (C8267e.m31133d(strM30987b) && !C8267e.m31130a(strM30987b, str)) {
                    C8239a.m30972a(this.f25343a);
                    C8243c.m30978a(this.f25343a);
                    C8245e.m31013g();
                    C8256b.m31037a("SEC_SDK-apdid", "env change clear cache finished !!!");
                }
                if (!C8267e.m31130a(strM30987b, str)) {
                    C8244d.m30990c(this.f25343a, str);
                }
                if (map != null) {
                    map.put("forceReport", z11 ? "1" : "0");
                }
                final String strM31124a = C8265c.m31124a(map, "appName");
                m30952a(this.f25343a);
                C8245e.m30999a();
                C8231b c8231b = new C8231b(this.f25343a);
                boolean zM30955a = C8231b.m30955a();
                Context context = c8231b.f25344a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(C8244d.m30993e(context));
                boolean zM30951a = C8229c.m30951a(arrayList);
                int i12 = 0;
                boolean z13 = zM30951a || C8229c.m30951a(new ArrayList<String>() { // from class: com.alipay.alipaysecuritysdk.apdid.c.c.1
                });
                if (!zM30955a && !z13) {
                    C8236e.m30963a();
                    if (C8267e.m31130a(C8236e.m30964b(c8231b.f25344a, map), C8245e.m31005c())) {
                        String strM31124a2 = C8265c.m31124a(map, "tid");
                        String strM31124a3 = C8265c.m31124a(map, "utdid");
                        if ((C8267e.m31133d(strM31124a2) && !C8267e.m31130a(strM31124a2, C8245e.m31007d())) || ((C8267e.m31133d(strM31124a3) && !C8267e.m31130a(strM31124a3, C8245e.m31009e())) || !C8245e.m31002a(c8231b.f25344a, strM31124a) || C8267e.m31132c(m30953a(c8231b.f25344a, strM31124a)) || C8267e.m31132c(m30952a(c8231b.f25344a)))) {
                        }
                    }
                } else {
                    z12 = C8267e.m31132c(m30953a(c8231b.f25344a, strM31124a)) || C8267e.m31132c(m30952a(c8231b.f25344a));
                }
                C8256b.m31037a("SEC_SDK-apdid", "check is update data info, detect:" + z12 + ", force:" + z11);
                C8244d.m30988b(this.f25343a, String.valueOf(C8258b.m31088u()));
                if (!z12 && !z11) {
                    return 0;
                }
                if (C8222a.m30936a().needUmid) {
                    C8237a.m30969b(this.f25343a);
                }
                C8256b.m31037a("SEC_SDK-apdid", "prepare to collect data and send data to server");
                C8250b c8250bM31016a = C8248b.m31016a(this.f25343a, 0, map);
                if (c8250bM31016a == null) {
                    C8256b.m31040b("SEC_SDK-apdid", "rpc send data failed, response is null");
                    i11 = 4;
                } else {
                    if (c8250bM31016a.m31017a() == 3) {
                        C8256b.m31040b("SEC_SDK-apdid", "rpc send data failed, illegal appname or appkey");
                        i11 = 1;
                    } else {
                        i11 = 4;
                    }
                    if (c8250bM31016a.m31017a() == 2) {
                        C8256b.m31040b("SEC_SDK-apdid", "rpc send data failed, network failed");
                        i11 = 4;
                    }
                    if (c8250bM31016a.m31017a() == 1) {
                        C8256b.m31037a("SEC_SDK-apdid", "rpc send data success !!!");
                        c8250bM31016a.m31021e();
                        c8250bM31016a.m31020d();
                        c8250bM31016a.m31019c();
                        c8250bM31016a.m31018b();
                        C8244d.m30986a(this.f25343a, c8250bM31016a.m31021e());
                        C8244d.m30992d(this.f25343a, c8250bM31016a.f25388h);
                        C8244d.m30982a(this.f25343a, c8250bM31016a.m31020d());
                        C8244d.m30994e(this.f25343a, c8250bM31016a.m31019c());
                        C8244d.m30996f(this.f25343a, c8250bM31016a.m31018b());
                        C8244d.m30983a(this.f25343a, strM31124a, System.currentTimeMillis());
                        C8244d.m30985a(this.f25343a, c8250bM31016a.f25389i);
                        C8245e.m31006c(C8236e.m30964b(this.f25343a, map));
                        C8245e.m31001a(strM31124a, c8250bM31016a.f25384d);
                        C8245e.m31004b(c8250bM31016a.f25383c);
                        C8245e.m31008d(c8250bM31016a.f25385e);
                        String strM31124a4 = C8265c.m31124a(map, "tid");
                        if (C8267e.m31133d(strM31124a4) && !C8267e.m31130a(strM31124a4, C8245e.m31007d())) {
                            C8245e.m31010e(strM31124a4);
                        } else {
                            strM31124a4 = C8245e.m31007d();
                        }
                        C8245e.m31010e(strM31124a4);
                        String strM31124a5 = C8265c.m31124a(map, "utdid");
                        if (C8267e.m31133d(strM31124a5) && !C8267e.m31130a(strM31124a5, C8245e.m31009e())) {
                            C8245e.m31012f(strM31124a5);
                        } else {
                            strM31124a5 = C8245e.m31009e();
                        }
                        C8245e.m31012f(strM31124a5);
                        C8245e.m30999a();
                        C8239a.m30973a(this.f25343a, C8245e.m31011f());
                        C8239a.m30974b(this.f25343a);
                        C8243c.m30979a(this.f25343a, strM31124a, C8245e.m30998a(strM31124a));
                        C8243c.m30980b(this.f25343a);
                        i11 = 0;
                    }
                }
                C8255a.m31033a("rpc_request", "state", String.valueOf(i11));
                if (!C8267e.m31133d(m30953a(this.f25343a, strM31124a))) {
                    i12 = i11;
                }
                Context context2 = this.f25343a;
                C8227a.m30946a(context2, m30953a(context2, strM31124a), C8244d.m30995f(this.f25343a));
                final Context context3 = this.f25343a;
                final String string = C8265c.m31125a(c8250bM31016a.f25389i).toString();
                C8268f.m31135a().m31137b(new Runnable() { // from class: com.alipay.alipaysecuritysdk.apdid.b.b.1

                    /* renamed from: a */
                    final /* synthetic */ Context f25335a;

                    /* renamed from: b */
                    final /* synthetic */ String f25336b;

                    /* renamed from: c */
                    final /* synthetic */ String f25337c;

                    public AnonymousClass1(final Context context32, final String strM31124a6, final String string2) {
                        context = context32;
                        str = strM31124a6;
                        str = string2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (int i13 = SecExceptionCode.SEC_ERROR_ORANGE; i13 > 0; i13 -= 50) {
                            try {
                                Thread.sleep(50L);
                            } catch (Throwable th2) {
                                C8256b.m31039a("SEC_SDK-apdid", th2);
                                return;
                            }
                        }
                        Context context4 = context;
                        String str2 = str;
                        String string2 = str;
                        while (true) {
                            JSONObject jSONObject = new JSONObject(string2);
                            C8256b.m31037a("SEC_SDK-apdid", "dynamicJson:" + jSONObject.toString());
                            C8225a c8225a = new C8225a(jSONObject);
                            c8225a.toString();
                            int iM30943b = c8225a.m30943b();
                            c8225a.m30942a();
                            if (!c8225a.m30942a()) {
                                return;
                            }
                            for (int iM30944c = c8225a.m30944c(); iM30944c > 0; iM30944c -= 50) {
                                Thread.sleep(50L);
                            }
                            String nativeProp = JNIBridge.getNativeProp(context4, "dynData", String.valueOf(iM30943b));
                            c8225a.f25331c = nativeProp;
                            HashMap map2 = new HashMap();
                            map2.put("appName", str2);
                            map2.put("dynamicTrace", c8225a.f25329a);
                            map2.put("dynamicNum", c8225a.f25330b);
                            map2.put("dynamicData", nativeProp);
                            C8250b c8250bM31016a2 = C8248b.m31016a(context4, 1, map2);
                            if (c8250bM31016a2 == null) {
                                return;
                            } else {
                                string2 = C8265c.m31125a(c8250bM31016a2.f25389i).toString();
                            }
                        }
                    }
                });
                return i12;
            } catch (Exception e11) {
                C8256b.m31038a("SEC_SDK-apdid", "apdid main process error", e11);
                return 4;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
