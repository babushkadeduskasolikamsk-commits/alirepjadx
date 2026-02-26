package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.rds.p106v2.face.RDSClient;
import java.lang.Thread;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.h */
/* loaded from: classes4.dex */
public final class C8283h extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25457a = {"t", "data"};

    /* renamed from: b */
    private Map<String, Object> f25458b;

    /* renamed from: c */
    private String f25459c;

    /* renamed from: d */
    private LinkedList<a> f25460d;

    /* renamed from: e */
    private Thread f25461e;

    /* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.h$a */
    public class a {

        /* renamed from: a */
        String f25464a = "";

        /* renamed from: c */
        private Context f25466c;

        public a(Context context) {
            this.f25466c = context;
        }
    }

    public C8283h() {
        this((byte) 0);
    }

    /* renamed from: c */
    public static /* synthetic */ Thread m31166c(C8283h c8283h) {
        c8283h.f25461e = null;
        return null;
    }

    private C8283h(byte b11) {
        this.f25459c = "";
        this.f25460d = new LinkedList<>();
        this.f25458b = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f25458b.put("data", this.f25459c);
        for (String str : f25457a) {
            Object obj = this.f25458b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e11) {
                    C8256b.m31039a("SEC_SDK-rds", e11);
                }
            } else if (obj != null && (obj instanceof AbstractC8277b)) {
                try {
                    jSONObject.put(str, ((AbstractC8277b) obj).mo31140a());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final synchronized void m31167a(Context context) {
        this.f25458b.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25458b.put("data", this.f25459c);
        if (this.f25460d.isEmpty()) {
            this.f25460d.addLast(new a(context));
            if (this.f25461e == null) {
                Thread thread = new Thread(new Runnable() { // from class: com.alipay.alipaysecuritysdk.rds.v2.b.h.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        while (!C8283h.this.f25460d.isEmpty()) {
                            try {
                                a aVar = (a) C8283h.this.f25460d.pollFirst();
                                if (aVar != null) {
                                    C8283h.this.f25459c = aVar.f25464a;
                                    if (RDSClient.isDebug()) {
                                        String unused = C8283h.this.f25459c;
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        C8283h.m31166c(C8283h.this);
                    }
                });
                this.f25461e = thread;
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.alipay.alipaysecuritysdk.rds.v2.b.h.2
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread2, Throwable th2) {
                    }
                });
                this.f25461e.start();
            }
        }
    }
}
