package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.text.Charsets;

/* renamed from: io.appmetrica.analytics.impl.wn */
/* loaded from: classes6.dex */
public final class C16691wn {

    /* renamed from: a */
    public final C16766zn f48834a;

    public C16691wn(C16657ve c16657ve, C16006V9 c16006v9) {
        this.f48834a = new C16766zn(c16657ve, c16006v9, C16666vn.f48796a);
    }

    /* renamed from: a */
    public final synchronized void m55554a(String str) {
        C16766zn c16766zn = this.f48834a;
        c16766zn.m55624a(c16766zn.m55623a().put("device_id", str));
    }

    /* renamed from: b */
    public final synchronized void m55556b(String str) {
        C16766zn c16766zn = this.f48834a;
        c16766zn.m55624a(c16766zn.m55623a().put("device_id_hash", str));
    }

    /* renamed from: c */
    public final synchronized boolean m55557c() {
        return this.f48834a.m55623a().optBoolean("referrer_checked", false);
    }

    /* renamed from: d */
    public final synchronized void m55558d() {
        C16766zn c16766zn = this.f48834a;
        c16766zn.m55624a(c16766zn.m55623a().put("referrer_checked", true));
    }

    /* renamed from: a */
    public final synchronized String m55552a() {
        return JsonUtils.optStringOrNull(this.f48834a.m55623a(), "device_id_hash");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized io.appmetrica.analytics.impl.C15797Mf m55555b() {
        /*
            r2 = this;
            monitor-enter(r2)
            io.appmetrica.analytics.impl.zn r0 = r2.f48834a     // Catch: java.lang.Throwable -> L29
            org.json.JSONObject r0 = r0.m55623a()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = "referrer"
            java.lang.String r0 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r0, r1)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L26
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L26
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Throwable -> L26
            r1 = 0
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L26
            int r1 = r0.length     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L20
            goto L26
        L20:
            io.appmetrica.analytics.impl.Mf r1 = new io.appmetrica.analytics.impl.Mf     // Catch: java.lang.Throwable -> L26
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L26
            goto L27
        L26:
            r1 = 0
        L27:
            monitor-exit(r2)
            return r1
        L29:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16691wn.m55555b():io.appmetrica.analytics.impl.Mf");
    }

    /* renamed from: a */
    public final synchronized void m55553a(C15797Mf c15797Mf) {
        try {
            C16766zn c16766zn = this.f48834a;
            c16766zn.m55624a(c16766zn.m55623a().put(Constants.REFERRER, c15797Mf != null ? new String(Base64.encode(c15797Mf.m54019a(), 0), Charsets.UTF_8) : null));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
