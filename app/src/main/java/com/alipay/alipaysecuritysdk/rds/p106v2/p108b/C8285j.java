package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.rds.p106v2.face.RDSClient;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8271a;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8272b;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8273c;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a.C8274d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.j */
/* loaded from: classes4.dex */
public final class C8285j extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25469a = {"t", "num", "action"};

    /* renamed from: b */
    public Map<String, Object> f25470b;

    /* renamed from: c */
    public AtomicInteger f25471c;

    /* renamed from: d */
    public AtomicInteger f25472d;

    /* renamed from: e */
    public C8274d f25473e;

    /* renamed from: f */
    public AbstractC8277b f25474f;

    /* renamed from: g */
    private long f25475g;

    public C8285j() {
        this((byte) 0);
        this.f25473e = new C8274d();
        this.f25470b.put("t", String.valueOf(this.f25475g));
        this.f25470b.put("num", String.valueOf(this.f25471c));
        this.f25470b.put("action", this.f25473e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25469a) {
            Object obj = this.f25470b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e11) {
                    if (RDSClient.isDebug()) {
                        e11.toString();
                    }
                }
            } else if (obj != null && (obj instanceof AbstractC8277b)) {
                try {
                    jSONObject.put(str, ((AbstractC8277b) obj).mo31140a());
                } catch (JSONException e12) {
                    if (RDSClient.isDebug()) {
                        C8256b.m31039a("SEC_SDK-rds", e12);
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final synchronized void m31171a(String str, String str2) {
        String strM31169b = m31169b(str, str2);
        this.f25471c.incrementAndGet();
        AbstractC8277b abstractC8277b = this.f25474f;
        if (abstractC8277b == null) {
            return;
        }
        if (abstractC8277b != null && (abstractC8277b instanceof C8271a)) {
            this.f25473e.m31151a("", false, 0.0d);
            return;
        }
        C8271a c8271a = new C8271a(str, str2, strM31169b, this.f25472d.incrementAndGet());
        c8271a.m31143c();
        this.f25473e.m31150a(c8271a);
        this.f25474f = c8271a;
    }

    private C8285j(byte b11) {
        this.f25470b = new HashMap();
        this.f25475g = System.currentTimeMillis();
        this.f25471c = new AtomicInteger(0);
        this.f25472d = new AtomicInteger(0);
        this.f25474f = null;
    }

    /* renamed from: b */
    public static String m31169b(String str, String str2) {
        if (C8267e.m31132c(str)) {
            return "2";
        }
        if (C8267e.m31132c(str2)) {
            return "1";
        }
        return "0";
    }

    /* renamed from: a */
    public final synchronized void m31172a(String str, String str2, String str3) {
        String strM31169b = m31169b(str, str2);
        this.f25471c.incrementAndGet();
        AbstractC8277b abstractC8277b = this.f25474f;
        if (abstractC8277b == null) {
            return;
        }
        if (abstractC8277b instanceof C8272b) {
            this.f25473e.m31151a(str3, false, 0.0d);
            return;
        }
        C8272b c8272b = new C8272b(str, str2, strM31169b, this.f25472d.incrementAndGet());
        c8272b.m31146b(str3);
        this.f25473e.m31150a(c8272b);
        this.f25474f = c8272b;
    }

    /* renamed from: a */
    public final synchronized void m31173a(String str, String str2, boolean z11) {
        String strM31169b = m31169b(str, str2);
        this.f25471c.incrementAndGet();
        AbstractC8277b abstractC8277b = this.f25474f;
        if (abstractC8277b == null) {
            return;
        }
        if (abstractC8277b instanceof C8273c) {
            this.f25473e.m31151a("", z11, 0.0d);
            return;
        }
        C8273c c8273c = new C8273c(str, str2, strM31169b, this.f25472d.incrementAndGet());
        c8273c.m31148a(z11);
        this.f25473e.m31150a(c8273c);
        this.f25474f = c8273c;
    }
}
